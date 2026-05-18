package com.gramavasathi.ui.screens

import androidx.compose.animation.core.*
import androidx.compose.foundation.*
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.outlined.Check
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.StrokeCap
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.graphics.drawscope.rotate
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.gramavasathi.data.model.ChecklistCategory
import com.gramavasathi.data.model.ChecklistItem
import com.gramavasathi.ui.components.*
import com.gramavasathi.ui.theme.GramaColors
import com.gramavasathi.viewmodel.FarmViewModel

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun HostTrainingScreen(viewModel: FarmViewModel) {
    val state by viewModel.hostUiState.collectAsState()

    Scaffold(
        topBar = { GramaTopBar("Grama Vasathi", "ಗ್ರಾಮ ವಾಸತಿ · Host Training") }
    ) { padding ->
        LazyColumn(
            modifier = Modifier.fillMaxSize().padding(padding),
            contentPadding = PaddingValues(bottom = 24.dp)
        ) {
            item {
                HeroBanner(
                    tag = "🏅 Hospitality School",
                    title = "Host Readiness\nTraining",
                    subtitle = "Complete all items to become a certified Grama Vasathi host."
                )
            }

            // Score Ring Card
            item {
                ScoreCard(score = state.score, level = state.scoreLevel)
            }

            // Grouped checklist
            val grouped = state.checklist.groupBy { it.category }

            grouped.forEach { (category, items) ->
                item {
                    Column(modifier = Modifier.padding(horizontal = 16.dp, vertical = 8.dp)) {
                        SectionTitle(category.name.lowercase().replaceFirstChar { it.uppercase() })
                    }
                }
                items(items) { item ->
                    ChecklistCard(
                        item = item,
                        onToggle = { viewModel.toggleChecklistItem(item.id) }
                    )
                }
            }
        }
    }
}

// ─── Score Ring Card ──────────────────────────────────────────────────────────
@Composable
fun ScoreCard(score: Int, level: String) {
    val animatedProgress by animateFloatAsState(
        targetValue = score / 100f,
        animationSpec = tween(durationMillis = 800, easing = EaseOutCubic),
        label = "score"
    )

    Card(
        modifier = Modifier
            .fillMaxWidth()
            .padding(16.dp),
        colors = CardDefaults.cardColors(containerColor = GramaColors.WarmWhite),
        border = BorderStroke(1.dp, GramaColors.Border),
        shape = RoundedCornerShape(14.dp)
    ) {
        Row(
            modifier = Modifier.padding(18.dp),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.spacedBy(20.dp)
        ) {
            // Circular progress
            Box(contentAlignment = Alignment.Center) {
                Canvas(modifier = Modifier.size(72.dp)) {
                    val stroke = Stroke(width = 8.dp.toPx(), cap = StrokeCap.Round)
                    // Background arc
                    drawArc(color = Color(0xFFE8D5C0), startAngle = -90f, sweepAngle = 360f,
                        useCenter = false, style = stroke)
                    // Progress arc
                    drawArc(color = GramaColors.Earth, startAngle = -90f,
                        sweepAngle = 360f * animatedProgress,
                        useCenter = false, style = stroke)
                }
                Text("$score%", fontSize = 16.sp, fontWeight = FontWeight.Bold, color = GramaColors.Earth)
            }

            Column(modifier = Modifier.weight(1f)) {
                Text("Host Readiness Score", fontSize = 15.sp,
                    fontWeight = FontWeight.Medium, color = GramaColors.Earth)
                Spacer(Modifier.height(4.dp))
                Text(
                    when {
                        score < 30 -> "Complete more items to unlock your hosting potential."
                        score < 60 -> "Good progress! A few more items and you're almost there."
                        score < 90 -> "You are nearly ready to host city guests!"
                        else       -> "Congratulations! You are a verified Grama Vasathi host."
                    },
                    fontSize = 12.sp, color = GramaColors.Muted, lineHeight = 16.sp
                )
            }

            Surface(
                color = Color(0xFFFEF3E2),
                border = BorderStroke(1.dp, Color(0xFFF0C070)),
                shape = RoundedCornerShape(20.dp)
            ) {
                Text(level, modifier = Modifier.padding(horizontal = 12.dp, vertical = 5.dp),
                    fontSize = 11.sp, fontWeight = FontWeight.Medium, color = Color(0xFF855010))
            }
        }
    }
}

// ─── Checklist Item Card ──────────────────────────────────────────────────────
@Composable
fun ChecklistCard(item: ChecklistItem, onToggle: () -> Unit) {
    val (tagBg, tagText, tagLabel) = when (item.category) {
        ChecklistCategory.HYGIENE -> Triple(GramaColors.HygieneGreen, GramaColors.HygieneText, "Hygiene")
        ChecklistCategory.COMFORT -> Triple(GramaColors.ComfortBlue,  GramaColors.ComfortText, "Comfort")
        ChecklistCategory.SAFETY  -> Triple(GramaColors.SafetyOrange, GramaColors.SafetyText,  "Safety")
        ChecklistCategory.FOOD    -> Triple(GramaColors.FoodPink,     GramaColors.FoodText,    "Food")
    }

    Card(
        modifier = Modifier
            .fillMaxWidth()
            .padding(horizontal = 16.dp, vertical = 5.dp)
            .clickable { onToggle() },
        colors = CardDefaults.cardColors(containerColor = GramaColors.WarmWhite),
        border = BorderStroke(1.dp, if (item.isChecked) GramaColors.Leaf.copy(alpha = 0.4f) else GramaColors.Border),
        shape = RoundedCornerShape(12.dp)
    ) {
        Row(
            modifier = Modifier.padding(14.dp),
            verticalAlignment = Alignment.Top,
            horizontalArrangement = Arrangement.spacedBy(14.dp)
        ) {
            // Checkbox
            Box(
                modifier = Modifier
                    .size(22.dp)
                    .clip(RoundedCornerShape(6.dp))
                    .background(if (item.isChecked) GramaColors.Leaf else Color.Transparent)
                    .border(2.dp, if (item.isChecked) GramaColors.Leaf else Color(0xFFC8A880), RoundedCornerShape(6.dp)),
                contentAlignment = Alignment.Center
            ) {
                if (item.isChecked) {
                    Icon(Icons.Outlined.Check, contentDescription = null,
                        tint = Color.White, modifier = Modifier.size(14.dp))
                }
            }

            // Content
            Column(modifier = Modifier.weight(1f)) {
                Text(item.title, fontSize = 14.sp, fontWeight = FontWeight.Medium, color = GramaColors.Earth)
                Spacer(Modifier.height(3.dp))
                Text(item.description, fontSize = 12.sp, color = GramaColors.Muted, lineHeight = 16.sp)
            }

            // Category tag
            Surface(color = tagBg, shape = RoundedCornerShape(10.dp)) {
                Text(tagLabel, modifier = Modifier.padding(horizontal = 8.dp, vertical = 3.dp),
                    fontSize = 10.sp, fontWeight = FontWeight.Medium, color = tagText)
            }
        }
    }
}
