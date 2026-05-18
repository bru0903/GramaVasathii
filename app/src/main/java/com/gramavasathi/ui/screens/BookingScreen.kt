package com.gramavasathi.ui.screens

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.outlined.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.gramavasathi.ui.components.*
import com.gramavasathi.ui.theme.GramaColors
import com.gramavasathi.viewmodel.FarmViewModel

private val mealOptions = listOf(
    "Full board – local home cooking",
    "Breakfast only",
    "No meals – self catering"
)

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun BookingScreen(viewModel: FarmViewModel) {
    val state by viewModel.bookingUiState.collectAsState()

    // Booking success dialog
    if (state.bookingConfirmed) {
        AlertDialog(
            onDismissRequest = { viewModel.resetBooking() },
            icon = { Text("🎉", fontSize = 36.sp) },
            title = { Text("Booking Request Sent!", fontWeight = FontWeight.Bold, textAlign = TextAlign.Center) },
            text = {
                Text(
                    "Your request for ${state.selectedFarm?.name ?: "the farm"} has been sent. " +
                    "The host will confirm within 24 hours. Get ready for your Matti Vasane experience!",
                    textAlign = TextAlign.Center,
                    color = GramaColors.Muted
                )
            },
            confirmButton = {
                Button(
                    onClick = { viewModel.resetBooking() },
                    colors = ButtonDefaults.buttonColors(containerColor = GramaColors.Earth)
                ) { Text("Done") }
            },
            containerColor = GramaColors.WarmWhite
        )
    }

    Scaffold(
        topBar = { GramaTopBar("Grama Vasathi", "ಗ್ರಾಮ ವಾಸತಿ · Booking") }
    ) { padding ->
        LazyColumn(
            modifier = Modifier.fillMaxSize().padding(padding),
            contentPadding = PaddingValues(bottom = 32.dp)
        ) {
            item {
                HeroBanner(
                    tag = "📅 Simulated Booking",
                    title = "Reserve Your\nFarm Stay",
                    subtitle = "Pick your dates and confirm your village experience."
                )
            }

            // Farm summary
            item {
                Card(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(horizontal = 16.dp, vertical = 12.dp),
                    colors = CardDefaults.cardColors(containerColor = GramaColors.Earth),
                    shape = RoundedCornerShape(12.dp)
                ) {
                    Row(
                        modifier = Modifier.padding(18.dp).fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Column {
                            Text("Selected Farm", fontSize = 11.sp,
                                color = GramaColors.Cream.copy(alpha = 0.6f))
                            Text(state.selectedFarm?.name ?: "Browse farms to select one",
                                fontSize = 15.sp, fontWeight = FontWeight.SemiBold,
                                color = GramaColors.Cream)
                        }
                        Column(horizontalAlignment = Alignment.End) {
                            Text("From", fontSize = 11.sp,
                                color = GramaColors.Cream.copy(alpha = 0.6f))
                            Text(state.selectedFarm?.let { "₹${it.pricePerNight}/night" } ?: "--",
                                fontSize = 15.sp, fontWeight = FontWeight.SemiBold,
                                color = GramaColors.ClayLight)
                        }
                    }
                }
            }

            // Check-in date
            item {
                Column(modifier = Modifier.padding(horizontal = 16.dp, vertical = 4.dp)) {
                    SectionTitle("Check-in Date")
                    OutlinedTextField(
                        value = state.checkInDate,
                        onValueChange = { viewModel.updateCheckIn(it) },
                        modifier = Modifier.fillMaxWidth(),
                        placeholder = { Text("e.g., 25 May 2026", fontSize = 13.sp) },
                        leadingIcon = {
                            Icon(Icons.Outlined.CalendarMonth, null, tint = GramaColors.Muted)
                        },
                        colors = OutlinedTextFieldDefaults.colors(
                            focusedBorderColor   = GramaColors.Clay,
                            unfocusedBorderColor = GramaColors.Border
                        ),
                        shape = RoundedCornerShape(10.dp),
                        singleLine = true
                    )
                }
            }

            // Check-out date
            item {
                Column(modifier = Modifier.padding(horizontal = 16.dp, vertical = 4.dp)) {
                    Spacer(Modifier.height(8.dp))
                    SectionTitle("Check-out Date")
                    OutlinedTextField(
                        value = state.checkOutDate,
                        onValueChange = { viewModel.updateCheckOut(it) },
                        modifier = Modifier.fillMaxWidth(),
                        placeholder = { Text("e.g., 27 May 2026", fontSize = 13.sp) },
                        leadingIcon = {
                            Icon(Icons.Outlined.CalendarMonth, null, tint = GramaColors.Muted)
                        },
                        colors = OutlinedTextFieldDefaults.colors(
                            focusedBorderColor   = GramaColors.Clay,
                            unfocusedBorderColor = GramaColors.Border
                        ),
                        shape = RoundedCornerShape(10.dp),
                        singleLine = true
                    )
                }
            }

            // Guest count
            item {
                Card(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(horizontal = 16.dp, vertical = 12.dp),
                    colors = CardDefaults.cardColors(containerColor = GramaColors.WarmWhite),
                    border = BorderStroke(1.dp, GramaColors.Border),
                    shape = RoundedCornerShape(12.dp)
                ) {
                    Column(modifier = Modifier.padding(16.dp)) {
                        Text("NUMBER OF GUESTS", fontSize = 11.sp,
                            color = GramaColors.Muted, letterSpacing = 0.8.sp,
                            fontWeight = FontWeight.Medium)
                        Spacer(Modifier.height(10.dp))
                        Row(
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.spacedBy(16.dp)
                        ) {
                            OutlinedIconButton(
                                onClick = { viewModel.updateGuestCount(state.guestCount - 1) },
                                border = BorderStroke(1.dp, GramaColors.Border)
                            ) {
                                Icon(Icons.Outlined.Remove, null)
                            }
                            Text("${state.guestCount}", fontSize = 20.sp,
                                fontWeight = FontWeight.Bold, color = GramaColors.Earth,
                                modifier = Modifier.widthIn(min = 32.dp),
                                textAlign = TextAlign.Center)
                            OutlinedIconButton(
                                onClick = { viewModel.updateGuestCount(state.guestCount + 1) },
                                border = BorderStroke(1.dp, GramaColors.Border)
                            ) {
                                Icon(Icons.Outlined.Add, null)
                            }
                            Text("Max 6 guests", fontSize = 12.sp, color = GramaColors.Muted)
                        }
                    }
                }
            }

            // Meal preference
            item {
                Column(modifier = Modifier.padding(horizontal = 16.dp, vertical = 4.dp)) {
                    SectionTitle("Meal Preference")
                    mealOptions.forEach { option ->
                        Row(
                            modifier = Modifier
                                .fillMaxWidth()
                                .padding(vertical = 4.dp),
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.spacedBy(8.dp)
                        ) {
                            RadioButton(
                                selected = state.mealPreference == option,
                                onClick = { viewModel.updateMealPreference(option) },
                                colors = RadioButtonDefaults.colors(selectedColor = GramaColors.Earth)
                            )
                            Text(option, fontSize = 13.sp, color = GramaColors.Earth)
                        }
                    }
                }
            }

            // Special requests
            item {
                Column(modifier = Modifier.padding(horizontal = 16.dp, vertical = 8.dp)) {
                    SectionTitle("Special Requests")
                    OutlinedTextField(
                        value = state.specialRequests,
                        onValueChange = { viewModel.updateSpecialRequests(it) },
                        modifier = Modifier.fillMaxWidth().height(90.dp),
                        placeholder = { Text("Vegetarian, mobility needs, pickup required...", fontSize = 13.sp) },
                        colors = OutlinedTextFieldDefaults.colors(
                            focusedBorderColor   = GramaColors.Clay,
                            unfocusedBorderColor = GramaColors.Border
                        ),
                        shape = RoundedCornerShape(10.dp)
                    )
                }
            }

            // Error
            state.errorMessage?.let { msg ->
                item {
                    Surface(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(horizontal = 16.dp, vertical = 4.dp),
                        color = Color(0xFFFFF3E0),
                        shape = RoundedCornerShape(8.dp)
                    ) {
                        Text(msg, modifier = Modifier.padding(12.dp),
                            color = Color(0xFFE65100), fontSize = 13.sp)
                    }
                }
            }

            // Confirm button
            item {
                Spacer(Modifier.height(8.dp))
                Button(
                    onClick = { viewModel.submitBooking() },
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(horizontal = 16.dp)
                        .height(52.dp),
                    enabled = !state.isSubmitting,
                    colors = ButtonDefaults.buttonColors(containerColor = GramaColors.Leaf),
                    shape = RoundedCornerShape(12.dp)
                ) {
                    if (state.isSubmitting) {
                        CircularProgressIndicator(color = Color.White,
                            modifier = Modifier.size(20.dp), strokeWidth = 2.dp)
                    } else {
                        Icon(Icons.Outlined.CheckCircle, null, modifier = Modifier.size(18.dp))
                        Spacer(Modifier.width(8.dp))
                        val price = state.selectedFarm?.pricePerNight?.times(2) ?: 0
                        Text("Confirm Booking — ₹$price", fontSize = 15.sp, fontWeight = FontWeight.Medium)
                    }
                }

                Spacer(Modifier.height(12.dp))
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.Center,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Icon(Icons.Outlined.Security, null,
                        tint = GramaColors.Leaf, modifier = Modifier.size(14.dp))
                    Spacer(Modifier.width(6.dp))
                    Text("No payment now — host confirms within 24 hours",
                        fontSize = 12.sp, color = GramaColors.Muted)
                }
            }
        }
    }
}
