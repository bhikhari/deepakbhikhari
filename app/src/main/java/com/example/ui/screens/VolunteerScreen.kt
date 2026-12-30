package com.example.ui.screens

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.ExperimentalLayoutApi
import androidx.compose.foundation.layout.FlowRow
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.rounded.Badge
import androidx.compose.material.icons.rounded.CheckCircle
import androidx.compose.material.icons.rounded.Groups
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.FilterChip
import androidx.compose.material3.FilterChipDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.OutlinedTextFieldDefaults
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.unit.dp
import com.example.data.BhikhariJiRepository
import com.example.data.VolunteerRecord
import com.example.ui.components.SubScreenTopBar
import com.example.ui.theme.BorderSoft
import com.example.ui.theme.CardWhite
import com.example.ui.theme.EmeraldBright
import com.example.ui.theme.EmeraldPrimary
import com.example.ui.theme.ForestGreenDark
import com.example.ui.theme.GoldenYellow
import com.example.ui.theme.OffWhiteBg
import com.example.ui.theme.SoftSageSurface
import com.example.ui.theme.TextPrimary
import com.example.ui.theme.TextSecondary

@OptIn(ExperimentalLayoutApi::class)
@Composable
fun VolunteerScreen(
    isHindi: Boolean,
    volunteerRecords: List<VolunteerRecord>,
    onToggleLanguage: () -> Unit,
    onBack: () -> Unit,
    onRegisterVolunteer: (name: String, phone: String, city: String, area: String) -> VolunteerRecord,
) {
    var name by remember { mutableStateOf("") }
    var phone by remember { mutableStateOf("") }
    var city by remember { mutableStateOf("Patna, Bihar") }
    var selectedAreaKey by remember { mutableStateOf("divyang") }
    var nameError by remember { mutableStateOf(false) }
    var phoneError by remember { mutableStateOf(false) }
    var createdPass by remember { mutableStateOf<VolunteerRecord?>(null) }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(OffWhiteBg)
    ) {
        SubScreenTopBar(
            title = if (isHindi) "स्वयंसेवक बनें" else "Become a Volunteer",
            subtitle = if (isHindi) "आइए मिलकर एक बेहतर समाज बनाएं" else "Join hands for humanity",
            onBack = onBack,
            isHindi = isHindi,
            onToggleLanguage = onToggleLanguage,
        )

        LazyColumn(
            modifier = Modifier
                .fillMaxSize()
                .testTag("volunteer_screen_list"),
            contentPadding = PaddingValues(14.dp),
            verticalArrangement = Arrangement.spacedBy(14.dp),
        ) {
            item {
                Card(
                    shape = RoundedCornerShape(20.dp),
                    elevation = CardDefaults.cardElevation(defaultElevation = 3.dp),
                ) {
                    Box(
                        modifier = Modifier
                            .fillMaxWidth()
                            .background(
                                Brush.horizontalGradient(
                                    listOf(ForestGreenDark, EmeraldPrimary, EmeraldBright)
                                )
                            )
                            .padding(18.dp)
                    ) {
                        Row(verticalAlignment = Alignment.CenterVertically) {
                            Box(
                                modifier = Modifier
                                    .size(54.dp)
                                    .clip(CircleShape)
                                    .background(Color.White.copy(alpha = 0.16f)),
                                contentAlignment = Alignment.Center,
                            ) {
                                Icon(
                                    imageVector = Icons.Rounded.Groups,
                                    contentDescription = null,
                                    tint = GoldenYellow,
                                    modifier = Modifier.size(30.dp),
                                )
                            }
                            Spacer(Modifier.width(12.dp))
                            Column(modifier = Modifier.weight(1f)) {
                                Text(
                                    text = if (isHindi) "मानवता की सेना में शामिल हों" else "Join Our Volunteer Family",
                                    color = Color.White,
                                    style = MaterialTheme.typography.titleMedium,
                                    fontWeight = FontWeight.Bold,
                                )
                                Text(
                                    text = if (isHindi) "आपका थोड़ा सा समय किसी के जीवन में उजाला ला सकता है।" else "Even a few hours of kindness can transform lives.",
                                    color = Color.White.copy(alpha = 0.9f),
                                    style = MaterialTheme.typography.bodySmall,
                                )
                            }
                        }
                    }
                }
            }

            item {
                Card(
                    shape = RoundedCornerShape(18.dp),
                    colors = CardDefaults.cardColors(containerColor = CardWhite),
                    border = BorderStroke(1.dp, BorderSoft),
                ) {
                    Column(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(16.dp),
                        verticalArrangement = Arrangement.spacedBy(12.dp),
                    ) {
                        Text(
                            text = if (isHindi) "पंजीकरण फॉर्म" else "Registration Form",
                            style = MaterialTheme.typography.titleMedium,
                            color = ForestGreenDark,
                            fontWeight = FontWeight.Bold,
                        )

                        OutlinedTextField(
                            value = name,
                            onValueChange = {
                                name = it
                                nameError = false
                            },
                            label = { Text(if (isHindi) "पूरा नाम *" else "Full Name *") },
                            isError = nameError,
                            supportingText = if (nameError) {
                                { Text(if (isHindi) "कृपया अपना नाम लिखें" else "Please enter your name") }
                            } else null,
                            singleLine = true,
                            colors = OutlinedTextFieldDefaults.colors(
                                focusedBorderColor = EmeraldPrimary,
                                focusedLabelColor = EmeraldPrimary,
                            ),
                            modifier = Modifier
                                .fillMaxWidth()
                                .testTag("volunteer_name_input"),
                        )

                        OutlinedTextField(
                            value = phone,
                            onValueChange = { input ->
                                phone = input.filter { it.isDigit() || it == '+' }.take(13)
                                phoneError = false
                            },
                            label = { Text(if (isHindi) "मोबाइल नंबर *" else "Phone Number *") },
                            isError = phoneError,
                            supportingText = if (phoneError) {
                                { Text(if (isHindi) "कृपया सही मोबाइल नंबर दर्ज करें" else "Enter a valid phone number") }
                            } else null,
                            singleLine = true,
                            keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Phone),
                            colors = OutlinedTextFieldDefaults.colors(
                                focusedBorderColor = EmeraldPrimary,
                                focusedLabelColor = EmeraldPrimary,
                            ),
                            modifier = Modifier
                                .fillMaxWidth()
                                .testTag("volunteer_phone_input"),
                        )

                        OutlinedTextField(
                            value = city,
                            onValueChange = { city = it },
                            label = { Text(if (isHindi) "शहर / जिला" else "City / District") },
                            singleLine = true,
                            colors = OutlinedTextFieldDefaults.colors(
                                focusedBorderColor = EmeraldPrimary,
                                focusedLabelColor = EmeraldPrimary,
                            ),
                            modifier = Modifier
                                .fillMaxWidth()
                                .testTag("volunteer_city_input"),
                        )

                        Text(
                            text = if (isHindi) "सेवा क्षेत्र चुनें" else "Preferred Area of Seva",
                            style = MaterialTheme.typography.titleSmall,
                            color = ForestGreenDark,
                        )

                        FlowRow(
                            horizontalArrangement = Arrangement.spacedBy(8.dp),
                            verticalArrangement = Arrangement.spacedBy(8.dp),
                        ) {
                            BhikhariJiRepository.services.forEach { svc ->
                                val selected = svc.id.key == selectedAreaKey
                                FilterChip(
                                    selected = selected,
                                    onClick = { selectedAreaKey = svc.id.key },
                                    label = {
                                        Text(
                                            text = if (isHindi) svc.titleHi else svc.titleEn,
                                            style = MaterialTheme.typography.labelMedium,
                                        )
                                    },
                                    colors = FilterChipDefaults.filterChipColors(
                                        selectedContainerColor = EmeraldPrimary,
                                        selectedLabelColor = Color.White,
                                        containerColor = SoftSageSurface,
                                        labelColor = ForestGreenDark,
                                    ),
                                    modifier = Modifier.testTag("volunteer_area_${svc.id.key}"),
                                )
                            }
                        }

                        Button(
                            onClick = {
                                val validName = name.trim().length >= 2
                                val digits = phone.filter { it.isDigit() }
                                val validPhone = digits.length >= 10
                                nameError = !validName
                                phoneError = !validPhone
                                if (!validName || !validPhone) return@Button

                                val svc = BhikhariJiRepository.services.firstOrNull { it.id.key == selectedAreaKey }
                                val areaLabel = if (isHindi) svc?.titleHi ?: "सभी सेवाएं" else svc?.titleEn ?: "All Services"
                                createdPass = onRegisterVolunteer(name, phone, city, areaLabel)
                                name = ""
                                phone = ""
                            },
                            colors = ButtonDefaults.buttonColors(
                                containerColor = EmeraldPrimary,
                                contentColor = Color.White,
                            ),
                            shape = RoundedCornerShape(26.dp),
                            modifier = Modifier
                                .fillMaxWidth()
                                .height(52.dp)
                                .testTag("volunteer_submit_button"),
                        ) {
                            Icon(Icons.Rounded.CheckCircle, contentDescription = null)
                            Spacer(Modifier.width(8.dp))
                            Text(
                                text = if (isHindi) "पंजीकरण जमा करें" else "Submit Registration",
                                style = MaterialTheme.typography.labelLarge,
                                fontWeight = FontWeight.Bold,
                            )
                        }
                    }
                }
            }

            if (volunteerRecords.isNotEmpty()) {
                item {
                    Row(verticalAlignment = Alignment.CenterVertically) {
                        Icon(
                            imageVector = Icons.Rounded.Badge,
                            contentDescription = null,
                            tint = EmeraldPrimary,
                            modifier = Modifier.size(20.dp),
                        )
                        Spacer(Modifier.width(6.dp))
                        Text(
                            text = if (isHindi) "आपके स्वयंसेवक पास" else "Registered Volunteer Passes",
                            style = MaterialTheme.typography.titleMedium,
                            color = ForestGreenDark,
                            fontWeight = FontWeight.Bold,
                        )
                    }
                }
                items(volunteerRecords, key = { it.passId }) { vol ->
                    Surface(
                        shape = RoundedCornerShape(14.dp),
                        color = SoftSageSurface,
                        border = BorderStroke(1.dp, EmeraldPrimary.copy(alpha = 0.25f)),
                        modifier = Modifier.fillMaxWidth(),
                    ) {
                        Row(
                            modifier = Modifier
                                .fillMaxWidth()
                                .padding(14.dp),
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.SpaceBetween,
                        ) {
                            Column(modifier = Modifier.weight(1f)) {
                                Text(
                                    text = vol.name,
                                    style = MaterialTheme.typography.titleSmall,
                                    color = ForestGreenDark,
                                    fontWeight = FontWeight.Bold,
                                )
                                Text(
                                    text = "${vol.area} • ${vol.city}",
                                    style = MaterialTheme.typography.bodySmall,
                                    color = TextPrimary,
                                )
                                Text(
                                    text = "${vol.phone} | ${vol.dateText}",
                                    style = MaterialTheme.typography.labelSmall,
                                    color = TextSecondary,
                                )
                            }
                            Surface(
                                shape = RoundedCornerShape(10.dp),
                                color = ForestGreenDark,
                            ) {
                                Text(
                                    text = vol.passId,
                                    color = GoldenYellow,
                                    style = MaterialTheme.typography.labelSmall,
                                    fontWeight = FontWeight.Bold,
                                    modifier = Modifier.padding(horizontal = 8.dp, vertical = 5.dp),
                                )
                            }
                        }
                    }
                }
            }
        }
    }

    createdPass?.let { pass ->
        AlertDialog(
            onDismissRequest = { createdPass = null },
            containerColor = CardWhite,
            icon = {
                Icon(
                    imageVector = Icons.Rounded.CheckCircle,
                    contentDescription = null,
                    tint = EmeraldPrimary,
                    modifier = Modifier.size(40.dp),
                )
            },
            title = {
                Text(
                    text = if (isHindi) "स्वागत है, स्वयंसेवक!" else "Welcome Aboard!",
                    color = ForestGreenDark,
                    fontWeight = FontWeight.Bold,
                )
            },
            text = {
                Column(verticalArrangement = Arrangement.spacedBy(6.dp)) {
                    Text(
                        text = if (isHindi) {
                            "${pass.name} जी, भिकारी जी परिवार से जुड़ने के लिए धन्यवाद! आपका स्वयंसेवक पास बन गया है।"
                        } else {
                            "Thank you ${pass.name} for joining Bhikhari Ji! Your volunteer pass ID is ready."
                        },
                        style = MaterialTheme.typography.bodyMedium,
                        color = TextPrimary,
                    )
                    Surface(
                        shape = RoundedCornerShape(12.dp),
                        color = SoftSageSurface,
                        modifier = Modifier.fillMaxWidth(),
                    ) {
                        Column(modifier = Modifier.padding(10.dp)) {
                            Text("Pass ID: ${pass.passId}", fontWeight = FontWeight.Bold, color = ForestGreenDark)
                            Text("Seva Area: ${pass.area}", style = MaterialTheme.typography.labelMedium, color = TextSecondary)
                            Text("City: ${pass.city}", style = MaterialTheme.typography.labelMedium, color = TextSecondary)
                        }
                    }
                }
            },
            confirmButton = {
                Button(
                    onClick = { createdPass = null },
                    colors = ButtonDefaults.buttonColors(containerColor = EmeraldPrimary),
                ) {
                    Text(if (isHindi) "ठीक है" else "Done", color = Color.White)
                }
            },
        )
    }
}
