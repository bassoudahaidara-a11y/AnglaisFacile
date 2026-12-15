package com.bassouda.anglais

import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp

@Composable
fun NotebookScreen(sp: Speaker, onBack: () -> Unit, go: (String) -> Unit) {
    val course = LocalCourse.current
    val st = LocalStore.current
    val bm = LocalLang.current == "bm"
    var tick by remember { mutableStateOf(0) }
    var detail by remember { mutableStateOf<Word?>(null) }
    val words = remember(course, tick) { st.starredWords(course) }
    Page(T("⭐ Mon carnet de mots", "⭐ N ka kuma kunnafoni"), onBack) {
        Text(
            T("Touche ☆ à côté d'un mot, dans un chapitre, pour l'ajouter ici. Tu peux ensuite le réviser avec les cartes de mots.",
                "☆ digi kuma kɛrɛ fɛ, a bɛ na yan. I bɛ se ka a kalan kokura."),
            color = SubText, modifier = Modifier.padding(bottom = 8.dp)
        )
        if (words.isEmpty()) {
            Text(T("Ton carnet est vide pour l'instant.", "I ka kunnafoni gafe lankolon don."), modifier = Modifier.padding(vertical = 10.dp))
        } else {
            Big("🃏  " + T("Réviser ces ${words.size} mots", "Nin kuma ${words.size} kalan kokura")) { go("flashStar") }
            words.forEach { w -> WordCard(w, bm, sp, { tick++ }) { x -> detail = x } }
        }
        Spacer(Modifier.height(20.dp))
        detail?.let { d -> WordDialog(d, emptyList(), bm, sp) { detail = null } }
    }
}
