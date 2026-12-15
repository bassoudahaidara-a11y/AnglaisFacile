package com.bassouda.anglais

import android.content.Context
import android.content.Intent
import android.net.Uri
import android.os.Build
import android.provider.Settings
import androidx.core.content.FileProvider
import org.json.JSONObject
import java.io.File
import java.net.HttpURLConnection
import java.net.URL
import java.text.SimpleDateFormat
import java.util.Locale
import java.util.TimeZone

// Mise à niveau de l'application depuis une « release » GitHub (même clé de signature : les données sont gardées).
object Updater {
    data class Info(val apkUrl: String, val name: String, val stamp: Long, val size: Long, val tag: String)

    private fun get(url: String): String {
        val c = URL(url).openConnection() as HttpURLConnection
        c.connectTimeout = 15000
        c.readTimeout = 30000
        c.instanceFollowRedirects = true
        c.setRequestProperty("Accept", "application/vnd.github+json")
        if (c.responseCode !in 200..299) throw RuntimeException("erreur " + c.responseCode)
        return c.inputStream.bufferedReader().use { it.readText() }
    }

    private fun parseIso(s: String): Long = try {
        val f = SimpleDateFormat("yyyy-MM-dd'T'HH:mm:ss'Z'", Locale.US)
        f.timeZone = TimeZone.getTimeZone("UTC")
        f.parse(s)?.time ?: 0L
    } catch (e: Exception) { 0L }

    // repo = « propriétaire/dépôt »
    fun latest(repo: String): Info? = try {
        val o = JSONObject(get("https://api.github.com/repos/" + repo.trim() + "/releases/latest"))
        val assets = o.getJSONArray("assets")
        var res: Info? = null
        for (i in 0 until assets.length()) {
            val a = assets.getJSONObject(i)
            if (a.getString("name").endsWith(".apk")) {
                res = Info(a.getString("browser_download_url"), a.getString("name"), parseIso(a.optString("updated_at")), a.optLong("size"), o.optString("tag_name"))
                break
            }
        }
        res
    } catch (e: Exception) {
        null
    }

    fun installedTime(ctx: Context): Long = try {
        ctx.packageManager.getPackageInfo(ctx.packageName, 0).lastUpdateTime
    } catch (e: Exception) { 0L }

    fun download(ctx: Context, url: String, onProgress: (Int) -> Unit): File? {
        return try {
            val dir = File(ctx.cacheDir, "updates")
            dir.mkdirs()
            val out = File(dir, "update.apk")
            val c = URL(url).openConnection() as HttpURLConnection
            c.connectTimeout = 15000
            c.readTimeout = 60000
            c.instanceFollowRedirects = true
            c.connect()
            if (c.responseCode !in 200..299) return null
            val total = c.contentLengthLong
            c.inputStream.use { input ->
                out.outputStream().use { o ->
                    val buf = ByteArray(64 * 1024)
                    var done = 0L
                    var last = -1
                    while (true) {
                        val n = input.read(buf)
                        if (n < 0) break
                        o.write(buf, 0, n)
                        done += n
                        if (total > 0) {
                            val p = (done * 100 / total).toInt()
                            if (p != last) { last = p; onProgress(p) }
                        }
                    }
                }
            }
            out
        } catch (e: Exception) {
            null
        }
    }

    // Ouvre l'installateur Android. Retourne un message si une autorisation est nécessaire.
    fun install(ctx: Context, f: File): String? {
        if (Build.VERSION.SDK_INT >= 26 && !ctx.packageManager.canRequestPackageInstalls()) {
            ctx.startActivity(Intent(Settings.ACTION_MANAGE_UNKNOWN_APP_SOURCES, Uri.parse("package:" + ctx.packageName)).addFlags(Intent.FLAG_ACTIVITY_NEW_TASK))
            return "Autorise « Installer des applications inconnues » pour Langues Facile, puis reviens et appuie encore sur Installer."
        }
        val uri = FileProvider.getUriForFile(ctx, ctx.packageName + ".files", f)
        val i = Intent(Intent.ACTION_VIEW)
            .setDataAndType(uri, "application/vnd.android.package-archive")
            .addFlags(Intent.FLAG_GRANT_READ_URI_PERMISSION or Intent.FLAG_ACTIVITY_NEW_TASK)
        ctx.startActivity(i)
        return null
    }
}
