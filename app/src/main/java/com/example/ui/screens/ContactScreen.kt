package com.example.ui.screens

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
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
import androidx.compose.material.icons.automirrored.rounded.Send
import androidx.compose.material.icons.rounded.Call
import androidx.compose.material.icons.rounded.CheckCircle
import androidx.compose.material.icons.rounded.Email
import androidx.compose.material.icons.rounded.LocationOn
import androidx.compose.material.icons.rounded.Share
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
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
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.unit.dp
import com.example.data.BrandInfo
import com.example.data.ContactMessage
import com.example.ui.components.BhikhariJiTopHeader
import com.example.ui.components.SubScreenTopBar
import com.example.ui.components.dialPhone
import com.example.ui.components.openMaps
import com.example.ui.components.sendEmail
import com.example.ui.components.shareAppText
import com.example.ui.theme.BorderSoft
import com.example.ui.theme.CardWhite
import com.example.ui.theme.EmeraldPrimary
import com.example.ui.theme.ForestGreenDark
import com.example.ui.theme.GoldenYellow
import com.example.ui.theme.OffWhiteBg
import com.example.ui.theme.SoftSageSurface
import com.example.ui.theme.TextPrimary
import com.example.ui.theme.TextSecondary

@Composable
fun ContactScreen(
    isHindi: Boolean,
    showBackButton: Boolean,
    contactMessages: List<ContactMessage>,
    onToggleLanguage: () -> Unit,
    onOpenMenu: () -> Unit,
    onBack: () -> Unit,
    onSubmitMessage: (name: String, phone: String, message: String) -> ContactMessage,
) {
    val context = LocalContext.current
    var name by remember { mutableStateOf("") }
    var phone by remember { mutableStateOf("") }
    var message by remember { mutableStateOf("") }
    var formError by remember { mutableStateOf(false) }
    var showSuccessBanner by remember { mutableStateOf(false) }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(OffWhiteBg)
    ) {
        if (showBackButton) {
            SubScreenTopBar(
                title = if (isHindi) "संपर्क करें" else "Contact Us",
                subtitle = BrandInfo.LOCATION,
                onBack = onBack,
                isHindi = isHindi,
                onToggleLanguage = onToggleLanguage,
            )
        } else {
            BhikhariJiTopHeader(
                isHindi = isHindi,
                onToggleLanguage = onToggleLanguage,
                onMenuClick = onOpenMenu,
                onPhoneClick = { dialPhone(context) },
                onShareClick = {
                    shareAppText(
                        context,
                        "${BrandInfo.NAME} – ${BrandInfo.LOCATION}\nCall: ${BrandInfo.PHONE}\nEmail: ${BrandInfo.EMAIL}"
                    )
                },
                onLogoClick = onBack,
            )
        }

        LazyColumn(
            modifier = Modifier
                .fillMaxSize()
                .testTag("contact_screen_list"),
            contentPadding = PaddingValues(14.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp),
        ) {
            item {
                Column(modifier = Modifier.padding(horizontal = 2.dp)) {
                    Text(
                        text = if (isHindi) "हमसे सीधे संपर्क करें" else "Get in Touch",
                        style = MaterialTheme.typography.headlineSmall,
                        color = ForestGreenDark,
                        fontWeight = FontWeight.Bold,
                    )
                    Text(
                        text = if (isHindi) "सहायता, सुझाव या सहयोग के लिए कभी भी कॉल या संदेश भेजें।" else "Call, email, or message us for assistance, support, or collaboration.",
                        style = MaterialTheme.typography.bodySmall,
                        color = TextSecondary,
                    )
                }
            }

            item {
                ContactActionCard(
                    icon = Icons.Rounded.Call,
                    tint = EmeraldPrimary,
                    title = if (isHindi) "हेल्पलाइन नंबर (कॉल करें)" else "Helpline Number (Tap to Call)",
                    value = BrandInfo.PHONE,
                    testTag = "contact_call_card",
                    onClick = { dialPhone(context) },
                )
            }
            item {
                ContactActionCard(
                    icon = Icons.Rounded.Email,
                    tint = Color(0xFF1976D2),
                    title = if (isHindi) "ईमेल पता" else "Email Address",
                    value = BrandInfo.EMAIL,
                    testTag = "contact_email_card",
                    onClick = { sendEmail(context) },
                )
            }
            item {
                ContactActionCard(
                    icon = Icons.Rounded.LocationOn,
                    tint = Color(0xFFD32F2F),
                    title = if (isHindi) "संस्था का पता" else "Office Location",
                    value = if (isHindi) BrandInfo.ADDRESS_FULL_HI else BrandInfo.ADDRESS_FULL_EN,
                    testTag = "contact_location_card",
                    onClick = { openMaps(context) },
                )
            }
            item {
                ContactActionCard(
                    icon = Icons.Rounded.Share,
                    tint = Color(0xFF7B52AB),
                    title = if (isHindi) "संस्था की जानकारी शेयर करें" else "Share Bhikhari Ji",
                    value = if (isHindi) "मित्रों और परिवार के साथ साझा करें" else "Spread kindness with friends & family",
                    testTag = "contact_share_card",
                    onClick = {
                        shareAppText(
                            context,
                            "${BrandInfo.NAME} – ${BrandInfo.TAGLINE_HI}\n${BrandInfo.MISSION_HI}\nHelpline: ${BrandInfo.PHONE}\nEmail: ${BrandInfo.EMAIL}"
                        )
                    },
                )
            }

            item {
                Card(
                    shape = RoundedCornerShape(18.dp),
                    colors = CardDefaults.cardColors(containerColor = CardWhite),
                    border = BorderStroke(1.dp, BorderSoft),
                    modifier = Modifier.padding(top = 4.dp),
                ) {
                    Column(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(16.dp),
                        verticalArrangement = Arrangement.spacedBy(10.dp),
                    ) {
                        Text(
                            text = if (isHindi) "संदेश भेजें" else "Send a Message",
                            style = MaterialTheme.typography.titleMedium,
                            color = ForestGreenDark,
                            fontWeight = FontWeight.Bold,
                        )

                        if (showSuccessBanner) {
                            Surface(
                                shape = RoundedCornerShape(12.dp),
                                color = SoftSageSurface,
                                border = BorderStroke(1.dp, EmeraldPrimary.copy(alpha = 0.4f)),
                                modifier = Modifier.fillMaxWidth(),
                            ) {
                                Row(
                                    modifier = Modifier.padding(10.dp),
                                    verticalAlignment = Alignment.CenterVertically,
                                ) {
                                    Icon(
                                        imageVector = Icons.Rounded.CheckCircle,
                                        contentDescription = null,
                                        tint = EmeraldPrimary,
                                        modifier = Modifier.size(20.dp),
                                    )
                                    Spacer(Modifier.width(8.dp))
                                    Text(
                                        text = if (isHindi) "आपका संदेश सफलतापूर्वक सहेजा गया। हमारी टीम शीघ्र संपर्क करेगी!" else "Message saved! Our team will reach out shortly.",
                                        style = MaterialTheme.typography.bodySmall,
                                        color = ForestGreenDark,
                                        fontWeight = FontWeight.SemiBold,
                                    )
                                }
                            }
                        }

                        OutlinedTextField(
                            value = name,
                            onValueChange = { name = it; formError = false; showSuccessBanner = false },
                            label = { Text(if (isHindi) "आपका नाम *" else "Your Name *") },
                            singleLine = true,
                            colors = OutlinedTextFieldDefaults.colors(
                                focusedBorderColor = EmeraldPrimary,
                                focusedLabelColor = EmeraldPrimary,
                            ),
                            modifier = Modifier
                                .fillMaxWidth()
                                .testTag("contact_name_input"),
                        )

                        OutlinedTextField(
                            value = phone,
                            onValueChange = { phone = it.filter { c -> c.isDigit() || c == '+' }.take(13); formError = false },
                            label = { Text(if (isHindi) "मोबाइल नंबर *" else "Phone Number *") },
                            singleLine = true,
                            keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Phone),
                            colors = OutlinedTextFieldDefaults.colors(
                                focusedBorderColor = EmeraldPrimary,
                                focusedLabelColor = EmeraldPrimary,
                            ),
                            modifier = Modifier
                                .fillMaxWidth()
                                .testTag("contact_phone_input"),
                        )

                        OutlinedTextField(
                            value = message,
                            onValueChange = { message = it; formError = false },
                            label = { Text(if (isHindi) "आपका संदेश / सहायता विवरण *" else "Your Message *") },
                            minLines = 3,
                            maxLines = 5,
                            colors = OutlinedTextFieldDefaults.colors(
                                focusedBorderColor = EmeraldPrimary,
                                focusedLabelColor = EmeraldPrimary,
                            ),
                            modifier = Modifier
                                .fillMaxWidth()
                                .testTag("contact_message_input"),
                        )

                        if (formError) {
                            Text(
                                text = if (isHindi) "कृपया नाम, मोबाइल नंबर और संदेश भरें।" else "Please fill in your name, phone, and message.",
                                style = MaterialTheme.typography.labelSmall,
                                color = Color(0xFFD32F2F),
                            )
                        }

                        Button(
                            onClick = {
                                if (name.isBlank() || phone.filter { it.isDigit() }.length < 10 || message.isBlank()) {
                                    formError = true
                                    return@Button
                                }
                                onSubmitMessage(name, phone, message)
                                name = ""
                                phone = ""
                                message = ""
                                showSuccessBanner = true
                            },
                            colors = ButtonDefaults.buttonColors(
                                containerColor = ForestGreenDark,
                                contentColor = Color.White,
                            ),
                            shape = RoundedCornerShape(26.dp),
                            modifier = Modifier
                                .fillMaxWidth()
                                .height(50.dp)
                                .testTag("contact_submit_button"),
                        ) {
                            Icon(
                                imageVector = Icons.AutoMirrored.Rounded.Send,
                                contentDescription = null,
                                tint = GoldenYellow,
                                modifier = Modifier.size(18.dp),
                            )
                            Spacer(Modifier.width(8.dp))
                            Text(
                                text = if (isHindi) "संदेश भेजें" else "Send Message",
                                style = MaterialTheme.typography.labelLarge,
                                fontWeight = FontWeight.Bold,
                            )
                        }
                    }
                }
            }

            if (contactMessages.isNotEmpty()) {
                item {
                    Text(
                        text = if (isHindi) "आपके भेजे गए संदेश" else "Sent Messages",
                        style = MaterialTheme.typography.titleSmall,
                        color = TextSecondary,
                        modifier = Modifier.padding(top = 4.dp),
                    )
                }
                items(contactMessages, key = { it.id }) { msg ->
                    Surface(
                        shape = RoundedCornerShape(12.dp),
                        color = SoftSageSurface,
                        border = BorderStroke(1.dp, BorderSoft),
                        modifier = Modifier.fillMaxWidth(),
                    ) {
                        Column(modifier = Modifier.padding(12.dp)) {
                            Row(
                                modifier = Modifier.fillMaxWidth(),
                                horizontalArrangement = Arrangement.SpaceBetween,
                            ) {
                                Text(
                                    text = msg.name,
                                    style = MaterialTheme.typography.titleSmall,
                                    color = ForestGreenDark,
                                    fontWeight = FontWeight.Bold,
                                )
                                Text(
                                    text = msg.dateText,
                                    style = MaterialTheme.typography.labelSmall,
                                    color = TextSecondary,
                                )
                            }
                            Spacer(Modifier.height(4.dp))
                            Text(
                                text = msg.message,
                                style = MaterialTheme.typography.bodySmall,
                                color = TextPrimary,
                            )
                        }
                    }
                }
            }
        }
    }
}

@Composable
private fun ContactActionCard(
    icon: ImageVector,
    tint: Color,
    title: String,
    value: String,
    testTag: String,
    onClick: () -> Unit,
) {
    Surface(
        shape = RoundedCornerShape(16.dp),
        color = CardWhite,
        border = BorderStroke(1.dp, BorderSoft),
        shadowElevation = 2.dp,
        modifier = Modifier
            .fillMaxWidth()
            .clickable(onClick = onClick)
            .testTag(testTag),
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(14.dp),
            verticalAlignment = Alignment.CenterVertically,
        ) {
            Box(
                modifier = Modifier
                    .size(44.dp)
                    .clip(CircleShape)
                    .background(tint.copy(alpha = 0.12f)),
                contentAlignment = Alignment.Center,
            ) {
                Icon(
                    imageVector = icon,
                    contentDescription = title,
                    tint = tint,
                    modifier = Modifier.size(22.dp),
                )
            }
            Spacer(Modifier.width(12.dp))
            Column(modifier = Modifier.weight(1f)) {
                Text(
                    text = title,
                    style = MaterialTheme.typography.labelMedium,
                    color = TextSecondary,
                )
                Text(
                    text = value,
                    style = MaterialTheme.typography.titleSmall,
                    color = ForestGreenDark,
                    fontWeight = FontWeight.Bold,
                )
            }
        }
    }
}
