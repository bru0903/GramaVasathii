package com.gramavasathi.ui.components

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.gramavasathi.ui.theme.GramaColors

// ─── Top App Bar ──────────────────────────────────────────────────────────────
@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun GramaTopBar(title: String, subtitle: String) {
    TopAppBar(
        title = {
            Row(verticalAlignment = Alignment.CenterVertically, horizontalArrangement = Arrangement.spacedBy(10.dp)) {
                Box(
                    modifier = Modifier
                        .size(36.dp)
                        .clip(RoundedCornerShape(8.dp))
                        .background(GramaColors.ClayLight),
                    contentAlignment = Alignment.Center
                ) {
                    Text("🌾", fontSize = 18.sp)
                }
                Column {
                    Text(title, color = GramaColors.Cream, fontWeight = FontWeight.Bold, fontSize = 16.sp)
                    Text(subtitle, color = GramaColors.ClayLight, fontSize = 10.sp, letterSpacing = 1.sp)
                }
            }
        },
        colors = TopAppBarDefaults.topAppBarColors(containerColor = GramaColors.Earth)
    )
}

// ─── Hero Banner ──────────────────────────────────────────────────────────────
@Composable
fun HeroBanner(tag: String, title: String, subtitle: String) {
    Box(
        modifier = Modifier
            .fillMaxWidth()
            .background(
                Brush.linearGradient(listOf(GramaColors.Earth, GramaColors.EarthLight, GramaColors.Clay))
            )
            .padding(horizontal = 20.dp, vertical = 24.dp)
    ) {
        Column {
            Surface(
                color = Color.White.copy(alpha = 0.15f),
                shape = RoundedCornerShape(20.dp)
            ) {
                Text(tag, color = GramaColors.ClayLight,
                    modifier = Modifier.padding(horizontal = 12.dp, vertical = 4.dp),
                    fontSize = 10.sp, letterSpacing = 1.5.sp, fontWeight = FontWeight.Medium)
            }
            Spacer(Modifier.height(10.dp))
            Text(title, color = GramaColors.Cream, fontSize = 22.sp,
                fontWeight = FontWeight.Bold, lineHeight = 28.sp)
            Spacer(Modifier.height(4.dp))
            Text(subtitle, color = GramaColors.Cream.copy(alpha = 0.8f),
                fontSize = 12.sp, lineHeight = 18.sp)
        }
    }
}

// ─── Section Title ────────────────────────────────────────────────────────────
@Composable
fun SectionTitle(title: String) {
    Row(
        verticalAlignment = Alignment.CenterVertically,
        modifier = Modifier.padding(bottom = 12.dp)
    ) {
        Text(title.uppercase(), color = GramaColors.Muted,
            fontSize = 11.sp, fontWeight = FontWeight.Medium, letterSpacing = 1.5.sp)
        Spacer(Modifier.width(8.dp))
        Divider(modifier = Modifier.weight(1f), color = GramaColors.Border, thickness = 1.dp)
    }
}

// ─── Activity Filter Chip ─────────────────────────────────────────────────────
@Composable
fun ActivityChip(label: String, selected: Boolean, onClick: () -> Unit) {
    Surface(
        onClick = onClick,
        shape = RoundedCornerShape(20.dp),
        color = if (selected) GramaColors.Earth else GramaColors.WarmWhite,
        border = ButtonDefaults.outlinedButtonBorder
    ) {
        Text(
            text = label,
            modifier = Modifier.padding(horizontal = 14.dp, vertical = 7.dp),
            fontSize = 12.sp,
            fontWeight = FontWeight.Medium,
            color = if (selected) GramaColors.Cream else GramaColors.Muted
        )
    }
}
