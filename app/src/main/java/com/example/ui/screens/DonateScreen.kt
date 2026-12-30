package com.example.ui.screens

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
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
import androidx.compose.material.icons.rounded.CheckCircle
import androidx.compose.material.icons.rounded.ContentCopy
import androidx.compose.material.icons.rounded.Favorite
import androidx.compose.material.icons.rounded.ReceiptLong
import androidx.compose.material.icons.rounded.VolunteerActivism
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.FilterChip
import androidx.compose.material3.FilterChipDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.OutlinedTextFieldDefaults
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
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
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.data.BhikhariJiRepository
import com.example.data.BrandInfo
import com.example.data.DonationRecord
import com.example.ui.components.BhikhariJiTopHeader
import com.example.ui.components.SubScreenTopBar
import com.example.ui.components.copyToClipboard
import com.example.ui.components.dialPhone
import com.example.ui.components.launchUpiPayment
import com.example.ui.components.shareAppText
import com.example.ui.theme.BorderSoft
import com.example.ui.theme.BrandDisplayFont
import com.example.ui.theme.CardWhite
import com.example.ui.theme.EmeraldBright
import com.example.ui.theme.EmeraldPrimary
import com.example.ui.theme.ForestGreenDark
import com.example.ui.theme.GPayBlue
import com.example.ui.theme.GoldenYellow
import com.example.ui.theme.GoldenYellowSoft
import com.example.ui.theme.OffWhiteBg
import com.example.ui.theme.PaytmCyan
import com.example.ui.theme.PaytmNavy
import com.example.ui.theme.PhonePePurple
import com.example.ui.theme.SoftSageSurface
import com.example.ui.theme.TextPrimary
import com.example.ui.theme.TextSecondary

@OptIn(ExperimentalLayoutApi::class)
@Composable
fun DonateScreen(
    isHindi: Boolean,
    showBackButton: Boolean,
    selectedCauseKey: String,
    selectedAmount: Int,
    selectedPaymentMethod: String,
    donationRecords: List<DonationRecord>,
    onToggleLanguage: () -> Unit,
    onOpenMenu: () -> Unit,
    onBack: () -> Unit,
    onSelectCause: (String) -> Unit,
    onSelectAmount: (Int) -> Unit,
    onSelectPaymentMethod: (String) -> Unit,
    onRecordDonation: (amount: Int, causeLabel: String, donorName: String, method: String) -> DonationRecord,
) {
    val context = LocalContext.current
    var customAmountText by remember(selectedAmount) { mutableStateOf(selectedAmount.toString()) }
    var donorName by remember { mutableStateOf("") }
    var amountError by remember { mutableStateOf(false) }
    var confirmationRecord by remember { mutableStateOf<DonationRecord?>(null) }
    var upiAppLaunched by remember { mutableStateOf(false) }

    val selectedCause = BhikhariJiRepository.donationCauses.firstOrNull { it.key == selectedCauseKey }
        ?: BhikhariJiRepository.donationCauses.first()

    val effectiveAmount = customAmountText.toIntOrNull() ?: selectedAmount

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(OffWhiteBg)
    ) {
        if (showBackButton) {
            SubScreenTopBar(
                title = if (isHindi) "दान करें (Donate)" else "Donate Now",
                subtitle = if (isHindi) "मानवता की सेवा में सहभागी बनें" else "Join hands in serving humanity",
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
                        "${BrandInfo.NAME} में दान करें\nUPI: ${BrandInfo.UPI_ID}\nCall: ${BrandInfo.PHONE}"
                    )
                },
                onLogoClick = onBack,
            )
        }

        LazyColumn(
            modifier = Modifier
                .fillMaxSize()
                .testTag("donate_screen_list"),
            contentPadding = PaddingValues(14.dp),
            verticalArrangement = Arrangement.spacedBy(14.dp),
        ) {
            // Appeal Hero Card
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
                                    imageVector = Icons.Rounded.VolunteerActivism,
                                    contentDescription = null,
                                    tint = GoldenYellow,
                                    modifier = Modifier.size(30.dp),
                                )
                            }
                            Spacer(Modifier.width(12.dp))
                            Column(modifier = Modifier.weight(1f)) {
                                Text(
                                    text = if (isHindi) "आपका सहयोग, किसी की जिंदगी बदल सकता है" else "Your Support Can Change a Life",
                                    color = Color.White,
                                    style = MaterialTheme.typography.titleMedium,
                                    fontWeight = FontWeight.Bold,
                                )
                                Spacer(Modifier.height(2.dp))
                                Text(
                                    text = if (isHindi) "आइए दान करें और मानवता की सेवा में सहभागी बनें।" else "Every contribution directly supports meals, care, animals, and trees.",
                                    color = Color.White.copy(alpha = 0.9f),
                                    style = MaterialTheme.typography.bodySmall,
                                )
                            }
                        }
                    }
                }
            }

            // Cause Selector
            item {
                Card(
                    shape = RoundedCornerShape(18.dp),
                    colors = CardDefaults.cardColors(containerColor = CardWhite),
                    border = BorderStroke(1.dp, BorderSoft),
                ) {
                    Column(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(14.dp),
                        verticalArrangement = Arrangement.spacedBy(10.dp),
                    ) {
                        Text(
                            text = if (isHindi) "1. सेवा क्षेत्र चुनें" else "1. Choose a Cause",
                            style = MaterialTheme.typography.titleMedium,
                            color = ForestGreenDark,
                            fontWeight = FontWeight.Bold,
                        )
                        FlowRow(
                            horizontalArrangement = Arrangement.spacedBy(8.dp),
                            verticalArrangement = Arrangement.spacedBy(8.dp),
                        ) {
                            BhikhariJiRepository.donationCauses.forEach { cause ->
                                val selected = cause.key == selectedCauseKey
                                FilterChip(
                                    selected = selected,
                                    onClick = { onSelectCause(cause.key) },
                                    label = {
                                        Text(
                                            text = if (isHindi) cause.labelHi else cause.labelEn,
                                            style = MaterialTheme.typography.labelMedium,
                                        )
                                    },
                                    colors = FilterChipDefaults.filterChipColors(
                                        selectedContainerColor = EmeraldPrimary,
                                        selectedLabelColor = Color.White,
                                        containerColor = SoftSageSurface,
                                        labelColor = ForestGreenDark,
                                    ),
                                    border = FilterChipDefaults.filterChipBorder(
                                        enabled = true,
                                        selected = selected,
                                        borderColor = BorderSoft,
                                        selectedBorderColor = EmeraldPrimary,
                                    ),
                                    modifier = Modifier.testTag("cause_chip_${cause.key}"),
                                )
                            }
                        }
                        Surface(
                            shape = RoundedCornerShape(12.dp),
                            color = SoftSageSurface,
                        ) {
                            Text(
                                text = if (isHindi) selectedCause.suggestedImpactHi else selectedCause.suggestedImpactEn,
                                style = MaterialTheme.typography.bodySmall,
                                color = ForestGreenDark,
                                modifier = Modifier.padding(10.dp),
                            )
                        }
                    }
                }
            }

            // Amount Selector
            item {
                Card(
                    shape = RoundedCornerShape(18.dp),
                    colors = CardDefaults.cardColors(containerColor = CardWhite),
                    border = BorderStroke(1.dp, BorderSoft),
                ) {
                    Column(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(14.dp),
                        verticalArrangement = Arrangement.spacedBy(10.dp),
                    ) {
                        Text(
                            text = if (isHindi) "2. सहयोग राशि चुनें (₹)" else "2. Select Amount (₹)",
                            style = MaterialTheme.typography.titleMedium,
                            color = ForestGreenDark,
                            fontWeight = FontWeight.Bold,
                        )

                        BhikhariJiRepository.presetAmounts.chunked(3).forEach { row ->
                            Row(
                                modifier = Modifier.fillMaxWidth(),
                                horizontalArrangement = Arrangement.spacedBy(8.dp),
                            ) {
                                row.forEach { preset ->
                                    val isSelected = effectiveAmount == preset
                                    Surface(
                                        onClick = {
                                            onSelectAmount(preset)
                                            customAmountText = preset.toString()
                                            amountError = false
                                        },
                                        modifier = Modifier
                                            .weight(1f)
                                            .height(48.dp)
                                            .testTag("amount_preset_$preset"),
                                        shape = RoundedCornerShape(12.dp),
                                        color = if (isSelected) GoldenYellow else SoftSageSurface,
                                        border = BorderStroke(
                                            width = if (isSelected) 2.dp else 1.dp,
                                            color = if (isSelected) ForestGreenDark else BorderSoft,
                                        ),
                                    ) {
                                        Box(contentAlignment = Alignment.Center) {
                                            Text(
                                                text = "₹$preset",
                                                fontFamily = BrandDisplayFont,
                                                fontWeight = FontWeight.Bold,
                                                fontSize = 15.sp,
                                                color = ForestGreenDark,
                                            )
                                        }
                                    }
                                }
                            }
                        }

                        OutlinedTextField(
                            value = customAmountText,
                            onValueChange = { input ->
                                val filtered = input.filter { it.isDigit() }.take(7)
                                customAmountText = filtered
                                amountError = false
                                filtered.toIntOrNull()?.let { if (it > 0) onSelectAmount(it) }
                            },
                            label = { Text(if (isHindi) "अन्य राशि लिखें (₹)" else "Custom Amount (₹)") },
                            isError = amountError,
                            supportingText = if (amountError) {
                                { Text(if (isHindi) "कृपया ₹1 या अधिक राशि दर्ज करें" else "Please enter ₹1 or more") }
                            } else null,
                            singleLine = true,
                            keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number),
                            colors = OutlinedTextFieldDefaults.colors(
                                focusedBorderColor = EmeraldPrimary,
                                focusedLabelColor = EmeraldPrimary,
                            ),
                            modifier = Modifier
                                .fillMaxWidth()
                                .testTag("donate_custom_amount_input"),
                        )

                        Surface(
                            shape = RoundedCornerShape(12.dp),
                            color = GoldenYellowSoft,
                            border = BorderStroke(1.dp, GoldenYellow),
                        ) {
                            Row(
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .padding(horizontal = 12.dp, vertical = 8.dp),
                                verticalAlignment = Alignment.CenterVertically,
                            ) {
                                Icon(
                                    imageVector = Icons.Rounded.Favorite,
                                    contentDescription = null,
                                    tint = Color(0xFFD32F2F),
                                    modifier = Modifier.size(18.dp),
                                )
                                Spacer(Modifier.width(8.dp))
                                Text(
                                    text = BhikhariJiRepository.impactMessageForAmount(effectiveAmount, isHindi),
                                    style = MaterialTheme.typography.bodySmall,
                                    color = ForestGreenDark,
                                    fontWeight = FontWeight.SemiBold,
                                )
                            }
                        }

                        OutlinedTextField(
                            value = donorName,
                            onValueChange = { donorName = it },
                            label = { Text(if (isHindi) "आपका नाम (वैकल्पिक)" else "Your Name (Optional)") },
                            singleLine = true,
                            colors = OutlinedTextFieldDefaults.colors(
                                focusedBorderColor = EmeraldPrimary,
                                focusedLabelColor = EmeraldPrimary,
                            ),
                            modifier = Modifier
                                .fillMaxWidth()
                                .testTag("donate_donor_name_input"),
                        )
                    }
                }
            }

            // Payment Method Selection (PhonePe, GPay, Paytm) + Copy UPI ID
            item {
                Card(
                    shape = RoundedCornerShape(18.dp),
                    colors = CardDefaults.cardColors(containerColor = CardWhite),
                    border = BorderStroke(1.dp, BorderSoft),
                ) {
                    Column(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(14.dp),
                        verticalArrangement = Arrangement.spacedBy(10.dp),
                    ) {
                        Text(
                            text = if (isHindi) "3. UPI / Online Payment चुनें" else "3. Choose UPI / Online Payment",
                            style = MaterialTheme.typography.titleMedium,
                            color = ForestGreenDark,
                            fontWeight = FontWeight.Bold,
                        )
                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.spacedBy(8.dp),
                        ) {
                            PaymentMethodCard(
                                name = "PhonePe",
                                badgeText = "पे",
                                color = PhonePePurple,
                                selected = selectedPaymentMethod == "PhonePe",
                                onClick = { onSelectPaymentMethod("PhonePe") },
                                modifier = Modifier.weight(1f),
                            )
                            PaymentMethodCard(
                                name = "GPay",
                                badgeText = "G",
                                color = GPayBlue,
                                selected = selectedPaymentMethod == "GPay",
                                onClick = { onSelectPaymentMethod("GPay") },
                                modifier = Modifier.weight(1f),
                            )
                            PaymentMethodCard(
                                name = "Paytm",
                                badgeText = "₹",
                                color = PaytmNavy,
                                textColor = PaytmCyan,
                                selected = selectedPaymentMethod == "Paytm",
                                onClick = { onSelectPaymentMethod("Paytm") },
                                modifier = Modifier.weight(1f),
                            )
                        }

                        Surface(
                            shape = RoundedCornerShape(12.dp),
                            color = SoftSageSurface,
                            border = BorderStroke(1.dp, BorderSoft),
                            modifier = Modifier
                                .fillMaxWidth()
                                .clickable { copyToClipboard(context, "UPI ID", BrandInfo.UPI_ID) }
                                .testTag("copy_upi_row"),
                        ) {
                            Row(
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .padding(horizontal = 12.dp, vertical = 10.dp),
                                verticalAlignment = Alignment.CenterVertically,
                                horizontalArrangement = Arrangement.SpaceBetween,
                            ) {
                                Column {
                                    Text(
                                        text = if (isHindi) "सीधे UPI ID पर भेजें" else "Official UPI ID",
                                        style = MaterialTheme.typography.labelSmall,
                                        color = TextSecondary,
                                    )
                                    Text(
                                        text = BrandInfo.UPI_ID,
                                        fontFamily = BrandDisplayFont,
                                        fontWeight = FontWeight.Bold,
                                        color = ForestGreenDark,
                                        fontSize = 15.sp,
                                    )
                                }
                                IconButton(
                                    onClick = { copyToClipboard(context, "UPI ID", BrandInfo.UPI_ID) },
                                    modifier = Modifier.testTag("copy_upi_button"),
                                ) {
                                    Icon(
                                        imageVector = Icons.Rounded.ContentCopy,
                                        contentDescription = "Copy UPI ID",
                                        tint = EmeraldPrimary,
                                    )
                                }
                            }
                        }

                        Spacer(Modifier.height(2.dp))

                        Button(
                            onClick = {
                                val amt = customAmountText.toIntOrNull()
                                if (amt == null || amt < 1) {
                                    amountError = true
                                    return@Button
                                }
                                val causeLabel = if (isHindi) selectedCause.labelHi else selectedCause.labelEn
                                val launched = launchUpiPayment(
                                    context = context,
                                    amount = amt,
                                    note = "Bhikhari Ji - ${selectedCause.labelEn}",
                                )
                                upiAppLaunched = launched
                                confirmationRecord = onRecordDonation(
                                    amt,
                                    causeLabel,
                                    donorName,
                                    selectedPaymentMethod,
                                )
                            },
                            colors = ButtonDefaults.buttonColors(
                                containerColor = GoldenYellow,
                                contentColor = ForestGreenDark,
                            ),
                            shape = RoundedCornerShape(28.dp),
                            elevation = ButtonDefaults.buttonElevation(defaultElevation = 3.dp),
                            modifier = Modifier
                                .fillMaxWidth()
                                .height(54.dp)
                                .testTag("donate_submit_button"),
                        ) {
                            Icon(
                                imageVector = Icons.Rounded.Favorite,
                                contentDescription = null,
                                tint = Color(0xFFD32F2F),
                                modifier = Modifier.size(20.dp),
                            )
                            Spacer(Modifier.width(8.dp))
                            Text(
                                text = if (isHindi) "₹$effectiveAmount दान करें ($selectedPaymentMethod)" else "Donate ₹$effectiveAmount via $selectedPaymentMethod",
                                style = MaterialTheme.typography.labelLarge,
                                fontWeight = FontWeight.Bold,
                            )
                        }
                    }
                }
            }

            // Recorded Donations / Receipts
            if (donationRecords.isNotEmpty()) {
                item {
                    Row(
                        verticalAlignment = Alignment.CenterVertically,
                        modifier = Modifier.padding(top = 4.dp),
                    ) {
                        Icon(
                            imageVector = Icons.Rounded.ReceiptLong,
                            contentDescription = null,
                            tint = EmeraldPrimary,
                            modifier = Modifier.size(20.dp),
                        )
                        Spacer(Modifier.width(6.dp))
                        Text(
                            text = if (isHindi) "आपके सहयोग संकल्प (Receipts)" else "Your Recent Pledges",
                            style = MaterialTheme.typography.titleMedium,
                            color = ForestGreenDark,
                            fontWeight = FontWeight.Bold,
                        )
                    }
                }
                items(donationRecords, key = { it.id }) { record ->
                    Surface(
                        shape = RoundedCornerShape(14.dp),
                        color = CardWhite,
                        border = BorderStroke(1.dp, BorderSoft),
                        modifier = Modifier.fillMaxWidth(),
                    ) {
                        Row(
                            modifier = Modifier
                                .fillMaxWidth()
                                .padding(12.dp),
                            horizontalArrangement = Arrangement.SpaceBetween,
                            verticalAlignment = Alignment.CenterVertically,
                        ) {
                            Column(modifier = Modifier.weight(1f)) {
                                Text(
                                    text = "${record.causeLabel} • ${record.paymentMethod}",
                                    style = MaterialTheme.typography.titleSmall,
                                    color = ForestGreenDark,
                                    fontWeight = FontWeight.Bold,
                                )
                                Text(
                                    text = "${record.donorName} | ${record.id}",
                                    style = MaterialTheme.typography.labelSmall,
                                    color = TextSecondary,
                                )
                                Text(
                                    text = record.dateText,
                                    style = MaterialTheme.typography.labelSmall,
                                    color = TextSecondary,
                                )
                            }
                            Text(
                                text = "₹${record.amount}",
                                fontFamily = BrandDisplayFont,
                                fontWeight = FontWeight.Bold,
                                fontSize = 18.sp,
                                color = EmeraldPrimary,
                            )
                        }
                    }
                }
            }
        }
    }

    confirmationRecord?.let { rec ->
        AlertDialog(
            onDismissRequest = { confirmationRecord = null },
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
                    text = if (isHindi) "हार्दिक धन्यवाद!" else "Thank You for Your Kindness!",
                    color = ForestGreenDark,
                    fontWeight = FontWeight.Bold,
                    textAlign = TextAlign.Center,
                )
            },
            text = {
                Column(verticalArrangement = Arrangement.spacedBy(6.dp)) {
                    Text(
                        text = if (upiAppLaunched) {
                            if (isHindi) "UPI भुगतान ऐप खुल रहा है। आपका सहयोग संकल्प सुरक्षित कर लिया गया है।"
                            else "Opening your UPI payment app. Your pledge reference has been saved."
                        } else {
                            if (isHindi) "कृपया अपने PhonePe/GPay/Paytm ऐप से UPI ID '${BrandInfo.UPI_ID}' पर ₹${rec.amount} भेजें। आपका संकल्प सुरक्षित कर लिया गया है।"
                            else "Please send ₹${rec.amount} to UPI ID '${BrandInfo.UPI_ID}' via PhonePe/GPay/Paytm. Your pledge has been saved locally."
                        },
                        style = MaterialTheme.typography.bodyMedium,
                        color = TextPrimary,
                    )
                    Surface(
                        shape = RoundedCornerShape(10.dp),
                        color = SoftSageSurface,
                        modifier = Modifier.fillMaxWidth(),
                    ) {
                        Column(modifier = Modifier.padding(10.dp)) {
                            Text("Ref: ${rec.id}", style = MaterialTheme.typography.labelMedium, color = ForestGreenDark)
                            Text("Amount: ₹${rec.amount}", style = MaterialTheme.typography.labelMedium, color = EmeraldPrimary, fontWeight = FontWeight.Bold)
                            Text("Cause: ${rec.causeLabel}", style = MaterialTheme.typography.labelSmall, color = TextSecondary)
                        }
                    }
                }
            },
            confirmButton = {
                Button(
                    onClick = { confirmationRecord = null },
                    colors = ButtonDefaults.buttonColors(
                        containerColor = EmeraldPrimary,
                        contentColor = Color.White,
                    ),
                ) {
                    Text(if (isHindi) "ठीक है" else "Done")
                }
            },
            dismissButton = {
                TextButton(
                    onClick = {
                        copyToClipboard(context, "UPI ID", BrandInfo.UPI_ID)
                    }
                ) {
                    Text(if (isHindi) "UPI कॉपी करें" else "Copy UPI", color = EmeraldPrimary)
                }
            },
        )
    }
}

@Composable
private fun PaymentMethodCard(
    name: String,
    badgeText: String,
    color: Color,
    textColor: Color = color,
    selected: Boolean,
    onClick: () -> Unit,
    modifier: Modifier = Modifier,
) {
    Surface(
        onClick = onClick,
        modifier = modifier
            .height(64.dp)
            .testTag("payment_method_${name.lowercase()}"),
        shape = RoundedCornerShape(12.dp),
        color = if (selected) SoftSageSurface else CardWhite,
        border = BorderStroke(if (selected) 2.dp else 1.dp, if (selected) EmeraldPrimary else BorderSoft),
    ) {
        Column(
            modifier = Modifier.fillMaxSize(),
            verticalArrangement = Arrangement.Center,
            horizontalAlignment = Alignment.CenterHorizontally,
        ) {
            Box(
                modifier = Modifier
                    .size(24.dp)
                    .clip(CircleShape)
                    .background(color),
                contentAlignment = Alignment.Center,
            ) {
                Text(badgeText, color = Color.White, fontWeight = FontWeight.Bold, fontSize = 12.sp)
            }
            Spacer(Modifier.height(4.dp))
            Text(
                text = name,
                style = MaterialTheme.typography.labelSmall,
                color = textColor,
                fontWeight = FontWeight.Bold,
            )
        }
    }
}
