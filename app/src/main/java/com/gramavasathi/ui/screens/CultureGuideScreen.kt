package com.gramavasathi.ui.screens

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.gramavasathi.data.model.*
import com.gramavasathi.ui.components.*
import com.gramavasathi.ui.theme.GramaColors

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun CultureGuideScreen() {
    val phrases = defaultPhrases()
    val cards   = defaultCultureCards()

    Scaffold(
        topBar = { GramaTopBar("Grama Vasathi", "ಗ್ರಾಮ ವಾಸತಿ · Culture Guide") }
    ) { padding ->
        LazyColumn(
            modifier = Modifier.fillMaxSize().padding(padding),
            contentPadding = PaddingValues(bottom = 24.dp)
        ) {
            item {
                HeroBanner(
                    tag = "🙏 Cultural Guide",
                    title = "Your Village\nEtiquette Guide",
                    subtitle = "Blend in, connect, and create memories that last a lifetime."
                )
            }

            // Culture cards
            item {
                Column(modifier = Modifier.padding(horizontal = 16.dp, vertical = 12.dp)) {
                    SectionTitle("Greetings & Conduct")
                }
            }
            items(cards) { card ->
                CultureCardItem(card)
            }

            // Kannada phrase grid
            item {
                Column(modifier = Modifier.padding(horizontal = 16.dp, vertical = 12.dp)) {
                    SectionTitle("Useful Kannada Phrases")
                }
            }

            // Two-column phrase grid (rendered as pairs)
            val phrasePairs = phrases.chunked(2)
            items(phrasePairs) { pair ->
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(horizontal = 16.dp, vertical = 4.dp),
                    horizontalArrangement = Arrangement.spacedBy(10.dp)
                ) {
                    pair.forEach { phrase ->
                        PhraseCard(phrase = phrase, modifier = Modifier.weight(1f))
                    }
                    // If odd phrase, fill the other half
                    if (pair.size == 1) Spacer(Modifier.weight(1f))
                }
            }

            // Village tips
            item {
                Column(modifier = Modifier.padding(horizontal = 16.dp, vertical = 12.dp)) {
                    SectionTitle("Quick Tips for City Guests")
                    QuickTipItem("🌅", "Rise early", "Village life starts at 5:30 AM — don't miss the sunrise over the fields.")
                    QuickTipItem("📱", "Go offline", "Download offline maps of the area before you travel.")
                    QuickTipItem("🔦", "Bring a torch", "Village paths can be completely dark after sunset.")
                    QuickTipItem("💊", "Carry basics", "Bring your own OTC medicines — the nearest pharmacy may be far.")
                    QuickTipItem("🐄", "Respect the farm", "Close gates, don't startle animals, and always ask before touching.")
                }
            }
        }
    }
}

// ─── Culture Card ─────────────────────────────────────────────────────────────
@Composable
fun CultureCardItem(card: CultureCard) {
    Card(
        modifier = Modifier
            .fillMaxWidth()
            .padding(horizontal = 16.dp, vertical = 6.dp),
        colors = CardDefaults.cardColors(containerColor = GramaColors.WarmWhite),
        border = BorderStroke(1.dp, GramaColors.Border),
        shape = RoundedCornerShape(14.dp)
    ) {
        Row(
            modifier = Modifier.padding(16.dp),
            horizontalArrangement = Arrangement.spacedBy(16.dp)
        ) {
            Surface(
                color = GramaColors.ClayLight.copy(alpha = 0.2f),
                shape = RoundedCornerShape(12.dp)
            ) {
                Text(card.emoji, modifier = Modifier.padding(10.dp), fontSize = 22.sp)
            }
            Column {
                Text(card.title, fontSize = 15.sp, fontWeight = FontWeight.Bold,
                    color = GramaColors.Earth, fontFamily = FontFamily.Serif)
                Spacer(Modifier.height(5.dp))
                Text(card.body, fontSize = 12.sp, color = GramaColors.Muted, lineHeight = 17.sp)
                Spacer(Modifier.height(8.dp))
                Surface(
                    color = Color(0xFFFEF9F0),
                    border = BorderStroke(1.dp, Color(0xFFE8C090)),
                    shape = RoundedCornerShape(8.dp)
                ) {
                    Text("\"${card.tip}\"",
                        modifier = Modifier.padding(horizontal = 12.dp, vertical = 8.dp),
                        fontSize = 12.sp, color = GramaColors.Clay,
                        fontStyle = FontStyle.Italic, lineHeight = 16.sp)
                }
            }
        }
    }
}

// ─── Phrase Card ──────────────────────────────────────────────────────────────
@Composable
fun PhraseCard(phrase: KannadaPhrase, modifier: Modifier = Modifier) {
    Card(
        modifier = modifier,
        colors = CardDefaults.cardColors(containerColor = GramaColors.WarmWhite),
        border = BorderStroke(1.dp, GramaColors.Border),
        shape = RoundedCornerShape(12.dp)
    ) {
        Column(modifier = Modifier.padding(14.dp)) {
            Text(phrase.kannada, fontSize = 17.sp, fontWeight = FontWeight.SemiBold,
                color = GramaColors.Earth)
            Spacer(Modifier.height(3.dp))
            Text(phrase.transliteration, fontSize = 12.sp, color = GramaColors.Muted)
            Text(phrase.english, fontSize = 11.sp, color = GramaColors.Clay,
                fontStyle = FontStyle.Italic)
        }
    }
}

// ─── Quick Tip Row ────────────────────────────────────────────────────────────
@Composable
fun QuickTipItem(emoji: String, title: String, body: String) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .padding(vertical = 6.dp),
        horizontalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        Text(emoji, fontSize = 18.sp)
        Column {
            Text(title, fontSize = 13.sp, fontWeight = FontWeight.Medium, color = GramaColors.Earth)
            Text(body, fontSize = 12.sp, color = GramaColors.Muted, lineHeight = 16.sp)
        }
    }
}
