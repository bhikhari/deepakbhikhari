package com.example.ui.components

import android.content.ClipData
import android.content.ClipboardManager
import android.content.Context
import android.content.Intent
import android.net.Uri
import android.widget.Toast
import androidx.annotation.DrawableRes
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.WindowInsets
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.navigationBarsPadding
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.statusBars
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.layout.windowInsetsPadding
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.rounded.ArrowBack
import androidx.compose.material.icons.automirrored.rounded.KeyboardArrowRight
import androidx.compose.material.icons.rounded.Call
import androidx.compose.material.icons.rounded.Email
import androidx.compose.material.icons.rounded.Favorite
import androidx.compose.material.icons.rounded.Groups
import androidx.compose.material.icons.rounded.Home
import androidx.compose.material.icons.rounded.Info
import androidx.compose.material.icons.rounded.LocationOn
import androidx.compose.material.icons.rounded.Menu
import androidx.compose.material.icons.rounded.PhotoLibrary
import androidx.compose.material.icons.rounded.Share
import androidx.compose.material.icons.rounded.VolunteerActivism
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.ModalBottomSheet
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.minimumInteractiveComponentSize
import androidx.compose.material3.rememberModalBottomSheetState
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalInspectionMode
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import coil.compose.AsyncImage
import com.example.R
import com.example.data.BhikhariJiRepository
import com.example.data.BrandInfo
import com.example.data.ServiceId
import com.example.ui.theme.BorderSoft
import com.example.ui.theme.BrandDisplayFont
import com.example.ui.theme.CardWhite
import com.example.ui.theme.EmeraldPrimary
import com.example.ui.theme.ForestGreen
import com.example.ui.theme.ForestGreenDark
import com.example.ui.theme.GPayBlue
import com.example.ui.theme.GoldenYellow
import com.example.ui.theme.PaytmCyan
import com.example.ui.theme.PaytmNavy
import com.example.ui.theme.PhonePePurple
import com.example.ui.theme.SoftSageSurface
import com.example.ui.theme.TextPrimary
import com.example.ui.theme.TextSecondary

@Composable
fun BrandImage(
    @DrawableRes drawableRes: Int,
    contentDescription: String,
    modifier: Modifier = Modifier,
    contentScale: ContentScale = ContentScale.Crop,
) {
    val previewPainter = if (LocalInspectionMode.current) {
        painterResource(drawableRes)
    } else {
        null
    }
    AsyncImage(
        model = drawableRes,
        contentDescription = contentDescription,
        placeholder = previewPainter,
        error = previewPainter,
        contentScale = contentScale,
        modifier = modifier,
    )
}

@Composable
fun BhikhariJiLogoMark(
    modifier: Modifier = Modifier,
    size: Dp = 44.dp,
) {
    Surface(
        modifier = modifier.size(size),
        shape = CircleShape,
        color = ForestGreen,
        border = BorderStroke(1.5.dp, GoldenYellow.copy(alpha = 0.6f)),
        shadowElevation = 2.dp,
    ) {
        BrandImage(
            drawableRes = R.drawable.img_launcher_fg,
            contentDescription = BrandInfo.NAME,
            modifier = Modifier.size(size),
            contentScale = ContentScale.Crop,
        )
    }
}

@Composable
fun BhikhariJiTopHeader(
    isHindi: Boolean,
    onToggleLanguage: () -> Unit,
    onMenuClick: () -> Unit,
    onPhoneClick: () -> Unit,
    onShareClick: () -> Unit,
    onLogoClick: () -> Unit,
    modifier: Modifier = Modifier,
) {
    Column(modifier = modifier.fillMaxWidth()) {
        // Slim deep teal-green contact utility strip matching the mockup
        Box(
            modifier = Modifier
                .fillMaxWidth()
                .background(
                    Brush.horizontalGradient(
                        colors = listOf(ForestGreenDark, ForestGreen, ForestGreenDark)
                    )
                )
                .windowInsetsPadding(WindowInsets.statusBars)
        ) {
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 12.dp, vertical = 4.dp),
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.SpaceBetween,
            ) {
                Row(
                    modifier = Modifier
                        .minimumInteractiveComponentSize()
                        .clickable(onClick = onPhoneClick)
                        .testTag("top_phone_button"),
                    verticalAlignment = Alignment.CenterVertically,
                ) {
                    Icon(
                        imageVector = Icons.Rounded.Call,
                        contentDescription = null,
                        tint = GoldenYellow,
                        modifier = Modifier.size(14.dp),
                    )
                    Spacer(Modifier.width(5.dp))
                    Text(
                        text = BrandInfo.PHONE,
                        color = Color.White,
                        style = MaterialTheme.typography.labelMedium,
                        fontWeight = FontWeight.SemiBold,
                        maxLines = 1,
                    )
                }

                Row(verticalAlignment = Alignment.CenterVertically) {
                    Icon(
                        imageVector = Icons.Rounded.LocationOn,
                        contentDescription = null,
                        tint = GoldenYellow,
                        modifier = Modifier.size(13.dp),
                    )
                    Spacer(Modifier.width(3.dp))
                    Text(
                        text = "Patna, Bihar",
                        color = Color.White.copy(alpha = 0.92f),
                        style = MaterialTheme.typography.labelSmall,
                        maxLines = 1,
                    )
                    Spacer(Modifier.width(6.dp))
                    Box(
                        modifier = Modifier
                            .minimumInteractiveComponentSize()
                            .clip(CircleShape)
                            .clickable(onClick = onShareClick)
                            .padding(6.dp)
                            .testTag("top_share_button"),
                        contentAlignment = Alignment.Center,
                    ) {
                        Icon(
                            imageVector = Icons.Rounded.Share,
                            contentDescription = "Share Bhikhari Ji",
                            tint = Color.White,
                            modifier = Modifier.size(15.dp),
                        )
                    }
                }
            }
        }

        // Clean white brand bar matching the phone mockup header
        Surface(
            modifier = Modifier.fillMaxWidth(),
            color = CardWhite,
            shadowElevation = 3.dp,
        ) {
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 12.dp, vertical = 6.dp),
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.SpaceBetween,
            ) {
                Row(
                    modifier = Modifier
                        .weight(1f)
                        .clip(RoundedCornerShape(10.dp))
                        .clickable(onClick = onLogoClick)
                        .padding(vertical = 4.dp, horizontal = 2.dp)
                        .testTag("brand_logo_home"),
                    verticalAlignment = Alignment.CenterVertically,
                ) {
                    BhikhariJiLogoMark(size = 44.dp)
                    Spacer(Modifier.width(10.dp))
                    Column {
                        Text(
                            text = BrandInfo.NAME,
                            fontFamily = BrandDisplayFont,
                            fontWeight = FontWeight.Bold,
                            fontSize = 20.sp,
                            lineHeight = 22.sp,
                            color = ForestGreenDark,
                            maxLines = 1,
                            overflow = TextOverflow.Ellipsis,
                        )
                        Text(
                            text = if (isHindi) BrandInfo.TAGLINE_HI else BrandInfo.TAGLINE_EN,
                            style = MaterialTheme.typography.labelSmall,
                            color = EmeraldPrimary,
                            fontWeight = FontWeight.SemiBold,
                            maxLines = 1,
                            overflow = TextOverflow.Ellipsis,
                        )
                    }
                }

                // Language Toggle Pill (HI / EN)
                Surface(
                    onClick = onToggleLanguage,
                    shape = RoundedCornerShape(10.dp),
                    color = SoftSageSurface,
                    border = BorderStroke(1.dp, EmeraldPrimary.copy(alpha = 0.25f)),
                    modifier = Modifier
                        .minimumInteractiveComponentSize()
                        .testTag("language_toggle_button"),
                ) {
                    Text(
                        text = if (isHindi) "EN" else "हि",
                        color = ForestGreenDark,
                        style = MaterialTheme.typography.labelMedium,
                        fontWeight = FontWeight.Bold,
                        modifier = Modifier.padding(horizontal = 10.dp, vertical = 6.dp),
                    )
                }

                Spacer(Modifier.width(2.dp))

                IconButton(
                    onClick = onMenuClick,
                    modifier = Modifier.testTag("menu_button"),
                ) {
                    Surface(
                        color = ForestGreen,
                        shape = RoundedCornerShape(8.dp),
                        modifier = Modifier.size(34.dp),
                    ) {
                        Box(contentAlignment = Alignment.Center) {
                            Icon(
                                imageVector = Icons.Rounded.Menu,
                                contentDescription = "Open menu",
                                tint = Color.White,
                                modifier = Modifier.size(20.dp),
                            )
                        }
                    }
                }
            }
        }
    }
}

@Composable
fun SubScreenTopBar(
    title: String,
    subtitle: String? = null,
    onBack: () -> Unit,
    isHindi: Boolean,
    onToggleLanguage: () -> Unit,
    onShare: (() -> Unit)? = null,
) {
    Surface(
        modifier = Modifier.fillMaxWidth(),
        color = ForestGreenDark,
        shadowElevation = 4.dp,
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .windowInsetsPadding(WindowInsets.statusBars)
                .padding(horizontal = 6.dp, vertical = 8.dp),
            verticalAlignment = Alignment.CenterVertically,
        ) {
            IconButton(
                onClick = onBack,
                modifier = Modifier.testTag("subscreen_back_button"),
            ) {
                Icon(
                    imageVector = Icons.AutoMirrored.Rounded.ArrowBack,
                    contentDescription = "Back",
                    tint = Color.White,
                )
            }
            Column(modifier = Modifier.weight(1f)) {
                Text(
                    text = title,
                    color = Color.White,
                    style = MaterialTheme.typography.titleLarge,
                    maxLines = 1,
                    overflow = TextOverflow.Ellipsis,
                )
                if (!subtitle.isNullOrBlank()) {
                    Text(
                        text = subtitle,
                        color = GoldenYellow,
                        style = MaterialTheme.typography.labelSmall,
                        maxLines = 1,
                        overflow = TextOverflow.Ellipsis,
                    )
                }
            }
            if (onShare != null) {
                IconButton(
                    onClick = onShare,
                    modifier = Modifier.testTag("subscreen_share_button"),
                ) {
                    Icon(
                        imageVector = Icons.Rounded.Share,
                        contentDescription = "Share",
                        tint = Color.White,
                        modifier = Modifier.size(20.dp),
                    )
                }
            }
            Surface(
                onClick = onToggleLanguage,
                shape = RoundedCornerShape(10.dp),
                color = Color.White.copy(alpha = 0.14f),
                modifier = Modifier
                    .padding(end = 8.dp)
                    .minimumInteractiveComponentSize()
                    .testTag("subscreen_lang_toggle"),
            ) {
                Text(
                    text = if (isHindi) "EN" else "हि",
                    color = Color.White,
                    style = MaterialTheme.typography.labelMedium,
                    modifier = Modifier.padding(horizontal = 10.dp, vertical = 6.dp),
                )
            }
        }
    }
}

@Composable
fun UpiBadgesRow(
    modifier: Modifier = Modifier,
    onSelectMethod: ((String) -> Unit)? = null,
) {
    Row(
        modifier = modifier,
        horizontalArrangement = Arrangement.spacedBy(8.dp),
        verticalAlignment = Alignment.CenterVertically,
    ) {
        UpiChip(
            label = "PhonePe",
            accent = PhonePePurple,
            prefix = "पे",
            onClick = { onSelectMethod?.invoke("PhonePe") },
        )
        UpiChip(
            label = "GPay",
            accent = GPayBlue,
            prefix = "G",
            onClick = { onSelectMethod?.invoke("GPay") },
        )
        UpiChip(
            label = "Paytm",
            accent = PaytmNavy,
            prefix = "₹",
            secondaryAccent = PaytmCyan,
            onClick = { onSelectMethod?.invoke("Paytm") },
        )
    }
}

@Composable
private fun UpiChip(
    label: String,
    accent: Color,
    prefix: String,
    secondaryAccent: Color = accent,
    onClick: () -> Unit,
) {
    Surface(
        onClick = onClick,
        shape = RoundedCornerShape(8.dp),
        color = CardWhite,
        border = BorderStroke(1.dp, BorderSoft),
        modifier = Modifier.minimumInteractiveComponentSize(),
    ) {
        Row(
            modifier = Modifier.padding(horizontal = 8.dp, vertical = 5.dp),
            verticalAlignment = Alignment.CenterVertically,
        ) {
            Box(
                modifier = Modifier
                    .size(18.dp)
                    .clip(CircleShape)
                    .background(accent),
                contentAlignment = Alignment.Center,
            ) {
                Text(
                    text = prefix,
                    color = Color.White,
                    fontSize = 10.sp,
                    fontWeight = FontWeight.Bold,
                )
            }
            Spacer(Modifier.width(5.dp))
            Text(
                text = label,
                color = secondaryAccent,
                style = MaterialTheme.typography.labelSmall,
                fontWeight = FontWeight.Bold,
                maxLines = 1,
            )
        }
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun QuickMenuSheet(
    isHindi: Boolean,
    onDismiss: () -> Unit,
    onNavigateHome: () -> Unit,
    onNavigateAbout: () -> Unit,
    onNavigateService: (ServiceId) -> Unit,
    onNavigateGallery: () -> Unit,
    onNavigateDonate: () -> Unit,
    onNavigateVolunteer: () -> Unit,
    onNavigateContact: () -> Unit,
) {
    val sheetState = rememberModalBottomSheetState(skipPartiallyExpanded = true)
    ModalBottomSheet(
        onDismissRequest = onDismiss,
        sheetState = sheetState,
        containerColor = CardWhite,
        shape = RoundedCornerShape(topStart = 24.dp, topEnd = 24.dp),
    ) {
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .navigationBarsPadding()
                .padding(horizontal = 20.dp)
                .padding(bottom = 20.dp),
        ) {
            Row(
                verticalAlignment = Alignment.CenterVertically,
                modifier = Modifier.padding(bottom = 14.dp),
            ) {
                BhikhariJiLogoMark(size = 44.dp)
                Spacer(Modifier.width(12.dp))
                Column {
                    Text(
                        text = BrandInfo.NAME,
                        fontFamily = BrandDisplayFont,
                        fontWeight = FontWeight.Bold,
                        fontSize = 19.sp,
                        color = ForestGreenDark,
                    )
                    Text(
                        text = if (isHindi) BrandInfo.TAGLINE_HI else BrandInfo.TAGLINE_EN,
                        style = MaterialTheme.typography.labelMedium,
                        color = EmeraldPrimary,
                    )
                }
            }

            HorizontalDivider(color = BorderSoft)
            Spacer(Modifier.height(8.dp))

            MenuRowItem(
                icon = Icons.Rounded.Home,
                label = if (isHindi) "होम (Home)" else "Home",
                tint = EmeraldPrimary,
                testTag = "menu_item_home",
            ) { onDismiss(); onNavigateHome() }

            MenuRowItem(
                icon = Icons.Rounded.Info,
                label = if (isHindi) "हमारा परिचय व प्रभाव (About & Impact)" else "About Us & Impact",
                tint = ForestGreen,
                testTag = "menu_item_about",
            ) { onDismiss(); onNavigateAbout() }

            MenuRowItem(
                icon = Icons.Rounded.PhotoLibrary,
                label = if (isHindi) "सेवा की झलकियां (Gallery)" else "Service Gallery",
                tint = Color(0xFF0A6A56),
                testTag = "menu_item_gallery",
            ) { onDismiss(); onNavigateGallery() }

            MenuRowItem(
                icon = Icons.Rounded.Groups,
                label = if (isHindi) "स्वयंसेवक बनें (Volunteer)" else "Become a Volunteer",
                tint = EmeraldPrimary,
                testTag = "menu_item_volunteer",
            ) { onDismiss(); onNavigateVolunteer() }

            MenuRowItem(
                icon = Icons.Rounded.Favorite,
                label = if (isHindi) "दान करें (Donate Now)" else "Donate Now",
                tint = Color(0xFFD32F2F),
                testTag = "menu_item_donate",
            ) { onDismiss(); onNavigateDonate() }

            MenuRowItem(
                icon = Icons.Rounded.Call,
                label = if (isHindi) "संपर्क करें (Contact)" else "Contact Us",
                tint = ForestGreenDark,
                testTag = "menu_item_contact",
            ) { onDismiss(); onNavigateContact() }

            Spacer(Modifier.height(10.dp))
            HorizontalDivider(color = BorderSoft)
            Spacer(Modifier.height(10.dp))

            Text(
                text = if (isHindi) "हमारी मुख्य सेवाएं" else "Our Core Services",
                style = MaterialTheme.typography.titleSmall,
                color = TextSecondary,
                modifier = Modifier.padding(horizontal = 8.dp, vertical = 4.dp),
            )

            BhikhariJiRepository.services.forEach { service ->
                MenuRowItem(
                    icon = service.icon,
                    label = if (isHindi) service.titleHi else service.titleEn,
                    tint = service.badgeColor,
                    testTag = "menu_service_${service.id.key}",
                ) {
                    onDismiss()
                    onNavigateService(service.id)
                }
            }
        }
    }
}

@Composable
private fun MenuRowItem(
    icon: ImageVector,
    label: String,
    tint: Color,
    testTag: String,
    onClick: () -> Unit,
) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .minimumInteractiveComponentSize()
            .clip(RoundedCornerShape(12.dp))
            .clickable(onClick = onClick)
            .padding(horizontal = 8.dp, vertical = 8.dp)
            .testTag(testTag),
        verticalAlignment = Alignment.CenterVertically,
    ) {
        Box(
            modifier = Modifier
                .size(34.dp)
                .clip(RoundedCornerShape(10.dp))
                .background(tint.copy(alpha = 0.12f)),
            contentAlignment = Alignment.Center,
        ) {
            Icon(
                imageVector = icon,
                contentDescription = null,
                tint = tint,
                modifier = Modifier.size(19.dp),
            )
        }
        Spacer(Modifier.width(12.dp))
        Text(
            text = label,
            style = MaterialTheme.typography.bodyLarge,
            color = TextPrimary,
            fontWeight = FontWeight.Medium,
            modifier = Modifier.weight(1f),
        )
        Icon(
            imageVector = Icons.AutoMirrored.Rounded.KeyboardArrowRight,
            contentDescription = null,
            tint = TextSecondary,
            modifier = Modifier.size(20.dp),
        )
    }
}

// Intent Helpers (zero dangerous permissions required)
fun dialPhone(context: Context, phone: String = BrandInfo.PHONE_RAW) {
    val intent = Intent(Intent.ACTION_DIAL, Uri.parse("tel:$phone"))
    runCatching { context.startActivity(intent) }.onFailure {
        Toast.makeText(context, "Phone: $phone", Toast.LENGTH_SHORT).show()
    }
}

fun sendEmail(context: Context, email: String = BrandInfo.EMAIL, subject: String = "Bhikhari Ji Seva Inquiry") {
    val intent = Intent(Intent.ACTION_SENDTO).apply {
        data = Uri.parse("mailto:$email")
        putExtra(Intent.EXTRA_SUBJECT, subject)
    }
    runCatching { context.startActivity(intent) }.onFailure {
        copyToClipboard(context, "Email", email)
    }
}

fun openMaps(context: Context) {
    val uri = Uri.parse("geo:0,0?q=${Uri.encode(BrandInfo.LOCATION)}")
    val intent = Intent(Intent.ACTION_VIEW, uri)
    runCatching { context.startActivity(intent) }.onFailure {
        Toast.makeText(context, BrandInfo.LOCATION, Toast.LENGTH_SHORT).show()
    }
}

fun shareAppText(context: Context, text: String) {
    val intent = Intent(Intent.ACTION_SEND).apply {
        type = "text/plain"
        putExtra(Intent.EXTRA_TEXT, text)
    }
    runCatching { context.startActivity(Intent.createChooser(intent, BrandInfo.NAME)) }
}

fun copyToClipboard(context: Context, label: String, text: String) {
    val cm = context.getSystemService(Context.CLIPBOARD_SERVICE) as? ClipboardManager
    cm?.setPrimaryClip(ClipData.newPlainText(label, text))
    Toast.makeText(context, "$label copied: $text", Toast.LENGTH_SHORT).show()
}

fun launchUpiPayment(
    context: Context,
    amount: Int,
    note: String,
    upiId: String = BrandInfo.UPI_ID,
): Boolean {
    val uri = Uri.Builder()
        .scheme("upi")
        .authority("pay")
        .appendQueryParameter("pa", upiId)
        .appendQueryParameter("pn", BrandInfo.NAME)
        .appendQueryParameter("tn", note)
        .appendQueryParameter("am", amount.toString())
        .appendQueryParameter("cu", "INR")
        .build()
    val intent = Intent(Intent.ACTION_VIEW, uri)
    return runCatching {
        context.startActivity(Intent.createChooser(intent, "Pay with UPI"))
        true
    }.getOrDefault(false)
}
