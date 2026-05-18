package com.gramavasathi.ui.screens

import androidx.compose.foundation.*
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.outlined.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.gramavasathi.data.model.FarmStay
import com.gramavasathi.ui.components.*
import com.gramavasathi.ui.theme.GramaColors
import com.gramavasathi.viewmodel.FarmViewModel

private val activityFilters = listOf(
    "All", "Cow Milking", "Birdwatching", "Field Plowing", "Local Cooking", "Honey Harvest"
)

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun FarmStaysScreen(viewModel: FarmViewModel, onBookFarm: (FarmStay) -> Unit) {
    val state by viewModel.farmUiState.collectAsState()

    Scaffold(
        topBar = { GramaTopBar("Grama Vasathi", "ಗ್ರಾಮ ವಾಸತಿ · Farm Stays") }
    ) { padding ->
        LazyColumn(
            modifier = Modifier.fillMaxSize().padding(padding),
            contentPadding = PaddingValues(bottom = 24.dp)
        ) {
            item {
                HeroBanner(
                    tag = "🗺 Verified Catalog",
                    title = "Authentic\nFarm Stays",
                    subtitle = "Filter by activities and find your perfect Matti Vasane experience."
                )
            }

            // Search bar
            item {
                OutlinedTextField(
                    value = state.searchQuery,
                    onValueChange = { viewModel.setSearchQuery(it) },
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(horizontal = 16.dp, vertical = 12.dp),
                    placeholder = { Text("Search farms, villages...", fontSize = 13.sp) },
                    leadingIcon = { Icon(Icons.Outlined.Search, null, tint = GramaColors.Muted) },
                    colors = OutlinedTextFieldDefaults.colors(
                        focusedBorderColor   = GramaColors.Clay,
                        unfocusedBorderColor = GramaColors.Border,
                        containerColor       = GramaColors.WarmWhite
                    ),
                    shape = RoundedCornerShape(12.dp),
                    singleLine = true
                )
            }

            // Filter chips
            item {
                LazyRow(
                    contentPadding = PaddingValues(horizontal = 16.dp),
                    horizontalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    items(activityFilters) { filter ->
                        ActivityChip(
                            label = filter,
                            selected = state.selectedFilter == filter,
                            onClick = { viewModel.setFilter(filter) }
                        )
                    }
                }
                Spacer(Modifier.height(16.dp))
            }

            // Loading / Error / Content
            when {
                state.isLoading -> item {
                    Box(Modifier.fillMaxWidth().padding(40.dp), contentAlignment = Alignment.Center) {
                        CircularProgressIndicator(color = GramaColors.Earth)
                    }
                }
                state.filteredFarms.isEmpty() -> item {
                    Box(Modifier.fillMaxWidth().padding(40.dp), contentAlignment = Alignment.Center) {
                        Text("No farms found. Try a different filter.", color = GramaColors.Muted)
                    }
                }
                else -> items(state.filteredFarms) { farm ->
                    FarmCard(farm = farm, onBook = { onBookFarm(farm) })
                }
            }
        }
    }
}

// ─── Farm Card ────────────────────────────────────────────────────────────────
@Composable
fun FarmCard(farm: FarmStay, onBook: () -> Unit) {
    Card(
        modifier = Modifier
            .fillMaxWidth()
            .padding(horizontal = 16.dp, vertical = 7.dp),
        colors = CardDefaults.cardColors(containerColor = GramaColors.WarmWhite),
        border = BorderStroke(1.dp, GramaColors.Border),
        shape = RoundedCornerShape(14.dp)
    ) {
        // Image placeholder with emoji
        Box(
            modifier = Modifier
                .fillMaxWidth()
                .height(130.dp)
                .background(GramaColors.Earth.copy(alpha = 0.08f)),
            contentAlignment = Alignment.Center
        ) {
            Text(
                when (farm.id) {
                    "1" -> "🌿"; "2" -> "🌧"; "3" -> "🏺"; "4" -> "☕"; else -> "🌊"
                },
                fontSize = 52.sp
            )

            // Score badge
            Surface(
                modifier = Modifier.align(Alignment.TopStart).padding(10.dp),
                color = GramaColors.Earth,
                shape = RoundedCornerShape(20.dp)
            ) {
                Text("⭐ ${farm.readinessScore}/100",
                    modifier = Modifier.padding(horizontal = 10.dp, vertical = 4.dp),
                    fontSize = 11.sp, fontWeight = FontWeight.SemiBold, color = GramaColors.Cream)
            }

            // Verified badge
            if (farm.isVerified) {
                Surface(
                    modifier = Modifier.align(Alignment.TopEnd).padding(10.dp),
                    color = Color.White.copy(alpha = 0.9f),
                    shape = RoundedCornerShape(20.dp)
                ) {
                    Row(
                        modifier = Modifier.padding(horizontal = 10.dp, vertical = 4.dp),
                        horizontalArrangement = Arrangement.spacedBy(4.dp),
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Icon(Icons.Outlined.Verified, null,
                            tint = GramaColors.Leaf, modifier = Modifier.size(13.dp))
                        Text("Verified", fontSize = 10.sp, fontWeight = FontWeight.Bold,
                            color = GramaColors.Leaf)
                    }
                }
            }
        }

        Column(modifier = Modifier.padding(16.dp)) {
            Text(farm.name, fontSize = 16.sp, fontWeight = FontWeight.Bold,
                color = GramaColors.Earth, fontFamily = androidx.compose.ui.text.font.FontFamily.Serif)

            Row(
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.spacedBy(4.dp),
                modifier = Modifier.padding(vertical = 3.dp)
            ) {
                Icon(Icons.Outlined.LocationOn, null,
                    tint = GramaColors.Muted, modifier = Modifier.size(13.dp))
                Text("${farm.village}, ${farm.district}", fontSize = 12.sp, color = GramaColors.Muted)
            }

            // Activity pills
            Row(
                horizontalArrangement = Arrangement.spacedBy(6.dp),
                modifier = Modifier.padding(vertical = 8.dp)
            ) {
                farm.activities.take(3).forEach { activity ->
                    Surface(
                        color = Color(0xFFFEF9F0),
                        border = BorderStroke(1.dp, Color(0xFFE8C090)),
                        shape = RoundedCornerShape(20.dp)
                    ) {
                        Text(activity,
                            modifier = Modifier.padding(horizontal = 10.dp, vertical = 4.dp),
                            fontSize = 11.sp, fontWeight = FontWeight.Medium, color = GramaColors.Clay)
                    }
                }
            }

            HorizontalDivider(color = GramaColors.Border, thickness = 1.dp)
            Spacer(Modifier.height(10.dp))

            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Column {
                    Text("₹${farm.pricePerNight}", fontSize = 18.sp,
                        fontWeight = FontWeight.Bold, color = GramaColors.Earth)
                    Text("per night", fontSize = 11.sp, color = GramaColors.Muted)
                }
                Row(
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy(4.dp)
                ) {
                    Icon(Icons.Outlined.Star, null,
                        tint = Color(0xFFF0A020), modifier = Modifier.size(14.dp))
                    Text("${farm.rating} (${farm.reviewCount})", fontSize = 12.sp, color = GramaColors.Muted)
                }
                Button(
                    onClick = onBook,
                    colors = ButtonDefaults.buttonColors(containerColor = GramaColors.Earth),
                    shape = RoundedCornerShape(8.dp),
                    contentPadding = PaddingValues(horizontal = 18.dp, vertical = 8.dp)
                ) {
                    Text("Book Now", fontSize = 12.sp, fontWeight = FontWeight.Medium)
                }
            }
        }
    }
}
