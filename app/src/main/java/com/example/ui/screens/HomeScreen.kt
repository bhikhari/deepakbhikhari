package com.example.ui.screens

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.aspectRatio
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.offset
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.rounded.ArrowForward
import androidx.compose.material.icons.rounded.Call
import androidx.compose.material.icons.rounded.Favorite
import androidx.compose.material.icons.rounded.Groups
import androidx.compose.material.icons.rounded.PhotoLibrary
import androidx.compose.material.icons.rounded.VolunteerActivism
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.rotate
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.R
import com.example.data.BhikhariJiRepository
import com.example.data.BrandInfo
import com.example.data.GalleryPhoto
import com.example.data.ImpactMetric
import com.example.data.ServiceId
import com.example.data.ServiceItem
import com.example.ui.components.BhikhariJiLogoMark
import com.example.ui.components.BhikhariJiTopHeader
import com.example.ui.components.BrandImage
import com.example.ui.components.UpiBadgesRow
import com.example.ui.components.dialPhone
import com.example.ui.components.shareAppText
import com.example.ui.theme.BadgeGallery
import com.example.ui.theme.BorderSoft
import com.example.ui.theme.BrandDisplayFont
import com.example.ui.theme.CardWhite
import com.example.ui.theme.EmeraldBright
import com.example.ui.theme.EmeraldPrimary
import com.example.ui.theme.ForestGreen
import com.example.ui.theme.ForestGreenDark
import com.example.ui.theme.GoldenYellow
import com.example.ui.theme.OffWhiteBg
import com.example.ui.theme.SoftSageSurface
import com.example.ui.theme.TextPrimary
import com.example.ui.theme.TextSecondary

@Composable
fun HomeScreen(
    isHindi: Boolean,
    onToggleLanguage: () -> Unit,
    onOpenMenu: () -> Unit,
    onNavigateService: (ServiceId) -> Unit,
    onNavigateGallery: () -> Unit,
    onNavigateImpact: () -> Unit,
    onNavigateDonate: (String?) -> Unit,
    onNavigateVolunteer: () -> Unit,
    onNavigateContact: () -> Unit,
) {
    val context = LocalContext.current
    val services = BhikhariJiRepository.services

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(OffWhiteBg)
    ) {
        BhikhariJiTopHeader(
            isHindi = isHindi,
            onToggleLanguage = onToggleLanguage,
            onMenuClick = onOpenMenu,
            onPhoneClick = { dialPhone(context) },
            onShareClick = {
                shareAppText(
                    context,
                    "${BrandInfo.NAME} – ${BrandInfo.TAGLINE_HI}\n${BrandInfo.HERO_DESC_HI}\nCall: ${BrandInfo.PHONE}"
                )
            },
            onLogoClick = { /* Already on home */ },
        )

        LazyColumn(
            modifier = Modifier
                .fillMaxSize()
                .testTag("home_feed_list"),
            contentPadding = PaddingValues(bottom = 24.dp),
            verticalArrangement = Arrangement.spacedBy(18.dp),
        ) {
            // 1. Hero Banner matching the attached photo
            item {
                HeroBannerSection(
                    isHindi = isHindi,
                    onDonateClick = { onNavigateDonate(null) },
                    onVolunteerClick = onNavigateVolunteer,
                )
            }

            // 2. Crisp 3x2 Quick Service Tiles matching the phone mockup
            item {
                QuickServiceGrid(
                    isHindi = isHindi,
                    services = services,
                    onServiceClick = onNavigateService,
                    onGalleryClick = onNavigateGallery,
                )
            }

            // 3. Our Impact Banner ("हमारा प्रभाव - 50,000+ लोगों की सहायता")
            item {
                ImpactBannerSection(
                    isHindi = isHindi,
                    metrics = BhikhariJiRepository.impactMetrics,
                    onDonateClick = { onNavigateDonate(null) },
                    onExploreImpact = onNavigateImpact,
                )
            }

            // 4. Desktop-style Service Photo Cards with overlapping circular badges
            item {
                ServicePhotoCardsSection(
                    isHindi = isHindi,
                    services = services,
                    onServiceClick = onNavigateService,
                )
            }

            // 5. Gallery Highlights ("हमारी सेवा की झलकियां")
            item {
                GalleryHighlightsSection(
                    isHindi = isHindi,
                    photos = BhikhariJiRepository.galleryPhotos.take(5),
                    onPhotoClick = { onNavigateGallery() },
                    onSeeAllClick = onNavigateGallery,
                )
            }

            // 6. Donation Appeal Banner with UPI Badges
            item {
                DonationAppealBanner(
                    isHindi = isHindi,
                    onDonateClick = { onNavigateDonate(null) },
                    onUpiClick = { onNavigateDonate(null) },
                    onPhoneClick = { dialPhone(context) },
                )
            }

            // 7. Mission Footer Card matching the bottom strip of mockup
            item {
                MissionFooterSection(
                    isHindi = isHindi,
                    onNavigateAbout = onNavigateImpact,
                    onNavigateGallery = onNavigateGallery,
                    onNavigateVolunteer = onNavigateVolunteer,
                    onNavigateDonate = { onNavigateDonate(null) },
                    onNavigateContact = onNavigateContact,
                )
            }
        }
    }
}

@Composable
private fun HeroBannerSection(
    isHindi: Boolean,
    onDonateClick: () -> Unit,
    onVolunteerClick: () -> Unit,
) {
    Box(
        modifier = Modifier
            .fillMaxWidth()
            .height(290.dp)
            .background(ForestGreenDark)
    ) {
        BrandImage(
            drawableRes = R.drawable.img_hero_banner,
            contentDescription = "Bhikhari Ji volunteer caring for a smiling child in a wheelchair",
            modifier = Modifier.fillMaxSize(),
            contentScale = ContentScale.Crop,
        )

        // Left-to-right and bottom emerald gradient scrim matching the mockup hero
        Box(
            modifier = Modifier
                .fillMaxSize()
                .background(
                    Brush.horizontalGradient(
                        0.0f to ForestGreenDark.copy(alpha = 0.94f),
                        0.48f to ForestGreen.copy(alpha = 0.72f),
                        0.82f to Color.Transparent,
                    )
                )
        )
        Box(
            modifier = Modifier
                .fillMaxSize()
                .background(
                    Brush.verticalGradient(
                        0.0f to Color.Transparent,
                        0.60f to ForestGreenDark.copy(alpha = 0.35f),
                        1.0f to ForestGreenDark.copy(alpha = 0.92f),
                    )
                )
        )

        // Small angled motto badge at top-right matching desktop mockup
        Surface(
            modifier = Modifier
                .align(Alignment.TopEnd)
                .padding(top = 12.dp, end = 10.dp)
                .rotate(-3f),
            color = ForestGreenDark.copy(alpha = 0.88f),
            shape = RoundedCornerShape(12.dp),
            border = BorderStroke(1.dp, GoldenYellow.copy(alpha = 0.7f)),
        ) {
            Text(
                text = if (isHindi) "आइए मिलकर बनाएं\nबेहतर व दयालु समाज..." else "Building a kinder\nsociety together...",
                color = GoldenYellow,
                style = MaterialTheme.typography.labelSmall,
                fontWeight = FontWeight.Bold,
                textAlign = TextAlign.Center,
                modifier = Modifier.padding(horizontal = 10.dp, vertical = 6.dp),
            )
        }

        // Main Hero Copy + CTAs
        Column(
            modifier = Modifier
                .align(Alignment.BottomStart)
                .fillMaxWidth()
                .padding(horizontal = 16.dp, vertical = 18.dp),
        ) {
            Text(
                text = BrandInfo.NAME,
                fontFamily = BrandDisplayFont,
                fontWeight = FontWeight.Bold,
                fontSize = 31.sp,
                lineHeight = 34.sp,
                color = Color.White,
            )
            Spacer(Modifier.height(4.dp))
            Text(
                text = if (isHindi) BrandInfo.HERO_HEADLINE_HI else BrandInfo.HERO_HEADLINE_EN,
                style = MaterialTheme.typography.titleMedium,
                color = GoldenYellow,
                fontWeight = FontWeight.Bold,
                modifier = Modifier.fillMaxWidth(0.84f),
            )
            Spacer(Modifier.height(4.dp))
            Text(
                text = if (isHindi) BrandInfo.HERO_DESC_HI else BrandInfo.HERO_DESC_EN,
                style = MaterialTheme.typography.bodySmall,
                color = Color.White.copy(alpha = 0.94f),
                maxLines = 2,
                overflow = TextOverflow.Ellipsis,
                modifier = Modifier.fillMaxWidth(0.90f),
            )
            Spacer(Modifier.height(14.dp))

            Row(
                horizontalArrangement = Arrangement.spacedBy(10.dp),
                verticalAlignment = Alignment.CenterVertically,
            ) {
                Button(
                    onClick = onDonateClick,
                    colors = ButtonDefaults.buttonColors(
                        containerColor = GoldenYellow,
                        contentColor = ForestGreenDark,
                    ),
                    shape = RoundedCornerShape(26.dp),
                    contentPadding = PaddingValues(horizontal = 18.dp, vertical = 10.dp),
                    elevation = ButtonDefaults.buttonElevation(defaultElevation = 3.dp),
                    modifier = Modifier
                        .height(48.dp)
                        .testTag("hero_donate_button"),
                ) {
                    Icon(
                        imageVector = Icons.Rounded.Favorite,
                        contentDescription = null,
                        tint = Color(0xFFD32F2F),
                        modifier = Modifier.size(18.dp),
                    )
                    Spacer(Modifier.width(7.dp))
                    Text(
                        text = if (isHindi) "Donate Now" else "Donate Now",
                        style = MaterialTheme.typography.labelLarge,
                        fontWeight = FontWeight.Bold,
                    )
                }

                OutlinedButton(
                    onClick = onVolunteerClick,
                    colors = ButtonDefaults.outlinedButtonColors(
                        containerColor = EmeraldPrimary.copy(alpha = 0.88f),
                        contentColor = Color.White,
                    ),
                    border = BorderStroke(1.5.dp, Color.White.copy(alpha = 0.9f)),
                    shape = RoundedCornerShape(26.dp),
                    contentPadding = PaddingValues(horizontal = 18.dp, vertical = 10.dp),
                    modifier = Modifier
                        .height(48.dp)
                        .testTag("hero_volunteer_button"),
                ) {
                    Icon(
                        imageVector = Icons.Rounded.Groups,
                        contentDescription = null,
                        tint = Color.White,
                        modifier = Modifier.size(18.dp),
                    )
                    Spacer(Modifier.width(7.dp))
                    Text(
                        text = if (isHindi) "Volunteer" else "Volunteer",
                        style = MaterialTheme.typography.labelLarge,
                        fontWeight = FontWeight.Bold,
                    )
                }
            }
        }
    }
}

@Composable
private fun QuickServiceGrid(
    isHindi: Boolean,
    services: List<ServiceItem>,
    onServiceClick: (ServiceId) -> Unit,
    onGalleryClick: () -> Unit,
) {
    // Arranged in the exact 3x2 mobile order from the right-hand phone mockup
    val divyang = services.first { it.id == ServiceId.DIVYANG }
    val medical = services.first { it.id == ServiceId.MEDICAL }
    val nature = services.first { it.id == ServiceId.NATURE }
    val homeless = services.first { it.id == ServiceId.HOMELESS }
    val animal = services.first { it.id == ServiceId.ANIMAL }

    Column(
        modifier = Modifier
            .fillMaxWidth()
            .padding(horizontal = 14.dp),
        verticalArrangement = Arrangement.spacedBy(10.dp),
    ) {
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.spacedBy(10.dp),
        ) {
            QuickTileCard(
                icon = divyang.icon,
                tint = divyang.badgeColor,
                label = if (isHindi) divyang.titleHi else divyang.titleEn,
                testTag = "tile_divyang",
                modifier = Modifier.weight(1f),
                onClick = { onServiceClick(ServiceId.DIVYANG) },
            )
            QuickTileCard(
                icon = medical.icon,
                tint = medical.badgeColor,
                label = if (isHindi) medical.titleHi else medical.titleEn,
                testTag = "tile_medical",
                modifier = Modifier.weight(1f),
                onClick = { onServiceClick(ServiceId.MEDICAL) },
            )
            QuickTileCard(
                icon = nature.icon,
                tint = nature.badgeColor,
                label = if (isHindi) nature.titleHi else nature.titleEn,
                testTag = "tile_nature",
                modifier = Modifier.weight(1f),
                onClick = { onServiceClick(ServiceId.NATURE) },
            )
        }

        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.spacedBy(10.dp),
        ) {
            QuickTileCard(
                icon = homeless.icon,
                tint = Color(0xFF1976D2),
                label = if (isHindi) homeless.titleHi else homeless.titleEn,
                testTag = "tile_homeless",
                modifier = Modifier.weight(1f),
                onClick = { onServiceClick(ServiceId.HOMELESS) },
            )
            QuickTileCard(
                icon = animal.icon,
                tint = animal.badgeColor,
                label = if (isHindi) animal.titleHi else animal.titleEn,
                testTag = "tile_animal",
                modifier = Modifier.weight(1f),
                onClick = { onServiceClick(ServiceId.ANIMAL) },
            )
            QuickTileCard(
                icon = Icons.Rounded.PhotoLibrary,
                tint = BadgeGallery,
                label = if (isHindi) "Gallery" else "Gallery",
                testTag = "tile_gallery",
                modifier = Modifier.weight(1f),
                onClick = onGalleryClick,
            )
        }
    }
}

@Composable
private fun QuickTileCard(
    icon: ImageVector,
    tint: Color,
    label: String,
    testTag: String,
    modifier: Modifier = Modifier,
    onClick: () -> Unit,
) {
    Surface(
        onClick = onClick,
        modifier = modifier.testTag(testTag),
        shape = RoundedCornerShape(14.dp),
        color = CardWhite,
        border = BorderStroke(1.dp, BorderSoft),
        shadowElevation = 2.dp,
    ) {
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 6.dp, vertical = 12.dp),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.Center,
        ) {
            Box(
                modifier = Modifier
                    .size(40.dp)
                    .clip(CircleShape)
                    .background(tint.copy(alpha = 0.13f)),
                contentAlignment = Alignment.Center,
            ) {
                Icon(
                    imageVector = icon,
                    contentDescription = label,
                    tint = tint,
                    modifier = Modifier.size(24.dp),
                )
            }
            Spacer(Modifier.height(7.dp))
            Text(
                text = label,
                style = MaterialTheme.typography.labelMedium,
                color = TextPrimary,
                fontWeight = FontWeight.Bold,
                textAlign = TextAlign.Center,
                maxLines = 2,
                lineHeight = 15.sp,
                overflow = TextOverflow.Ellipsis,
            )
        }
    }
}

@Composable
private fun ImpactBannerSection(
    isHindi: Boolean,
    metrics: List<ImpactMetric>,
    onDonateClick: () -> Unit,
    onExploreImpact: () -> Unit,
) {
    Card(
        modifier = Modifier
            .fillMaxWidth()
            .padding(horizontal = 14.dp),
        shape = RoundedCornerShape(20.dp),
        elevation = CardDefaults.cardElevation(defaultElevation = 4.dp),
    ) {
        Box(modifier = Modifier.fillMaxWidth()) {
            // Subtle sunlit nature photo peeking on the right side like mockup
            BrandImage(
                drawableRes = R.drawable.img_service_nature,
                contentDescription = "Greenery background",
                modifier = Modifier.matchParentSize(),
                contentScale = ContentScale.Crop,
            )
            Box(
                modifier = Modifier
                    .matchParentSize()
                    .background(
                        Brush.horizontalGradient(
                            0.0f to ForestGreenDark.copy(alpha = 0.96f),
                            0.65f to ForestGreen.copy(alpha = 0.90f),
                            1.0f to ForestGreenDark.copy(alpha = 0.80f),
                        )
                    )
            )

            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(18.dp),
                horizontalAlignment = Alignment.CenterHorizontally,
            ) {
                Text(
                    text = if (isHindi) "– हमारा प्रभाव –" else "– Our Impact –",
                    color = GoldenYellow,
                    style = MaterialTheme.typography.titleLarge,
                    fontWeight = FontWeight.Bold,
                )
                Spacer(Modifier.height(4.dp))
                Text(
                    text = if (isHindi) "50,000+ लोगों की सहायता" else "50,000+ Lives Touched",
                    color = Color.White,
                    style = MaterialTheme.typography.headlineSmall,
                    fontWeight = FontWeight.Bold,
                    textAlign = TextAlign.Center,
                )
                Spacer(Modifier.height(14.dp))

                // 2x2 Impact stats
                Column(verticalArrangement = Arrangement.spacedBy(10.dp)) {
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.spacedBy(10.dp),
                    ) {
                        ImpactMiniCard(metrics[0], isHindi, Modifier.weight(1f))
                        ImpactMiniCard(metrics[1], isHindi, Modifier.weight(1f))
                    }
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.spacedBy(10.dp),
                    ) {
                        ImpactMiniCard(metrics[2], isHindi, Modifier.weight(1f))
                        ImpactMiniCard(metrics[3], isHindi, Modifier.weight(1f))
                    }
                }

                Spacer(Modifier.height(16.dp))

                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.spacedBy(10.dp),
                    verticalAlignment = Alignment.CenterVertically,
                ) {
                    Button(
                        onClick = onDonateClick,
                        colors = ButtonDefaults.buttonColors(
                            containerColor = GoldenYellow,
                            contentColor = ForestGreenDark,
                        ),
                        shape = RoundedCornerShape(24.dp),
                        modifier = Modifier
                            .weight(1f)
                            .height(48.dp)
                            .testTag("impact_donate_button"),
                    ) {
                        Icon(
                            imageVector = Icons.Rounded.Favorite,
                            contentDescription = null,
                            tint = Color(0xFFD32F2F),
                            modifier = Modifier.size(18.dp),
                        )
                        Spacer(Modifier.width(6.dp))
                        Text(
                            text = if (isHindi) "Donate Now" else "Donate Now",
                            style = MaterialTheme.typography.labelLarge,
                            fontWeight = FontWeight.Bold,
                            maxLines = 1,
                        )
                    }

                    OutlinedButton(
                        onClick = onExploreImpact,
                        colors = ButtonDefaults.outlinedButtonColors(
                            contentColor = Color.White,
                            containerColor = Color.White.copy(alpha = 0.12f),
                        ),
                        border = BorderStroke(1.dp, GoldenYellow.copy(alpha = 0.8f)),
                        shape = RoundedCornerShape(24.dp),
                        modifier = Modifier
                            .weight(1f)
                            .height(48.dp)
                            .testTag("impact_explore_button"),
                    ) {
                        Text(
                            text = if (isHindi) "हमारे कार्य देखें" else "Our Work",
                            style = MaterialTheme.typography.labelLarge,
                            fontWeight = FontWeight.Bold,
                            maxLines = 1,
                        )
                        Spacer(Modifier.width(4.dp))
                        Icon(
                            imageVector = Icons.AutoMirrored.Rounded.ArrowForward,
                            contentDescription = null,
                            modifier = Modifier.size(16.dp),
                        )
                    }
                }
            }
        }
    }
}

@Composable
private fun ImpactMiniCard(
    metric: ImpactMetric,
    isHindi: Boolean,
    modifier: Modifier = Modifier,
) {
    Surface(
        modifier = modifier,
        shape = RoundedCornerShape(14.dp),
        color = Color.White.copy(alpha = 0.94f),
    ) {
        Column(
            modifier = Modifier.padding(horizontal = 10.dp, vertical = 10.dp),
            horizontalAlignment = Alignment.CenterHorizontally,
        ) {
            Icon(
                imageVector = metric.icon,
                contentDescription = null,
                tint = metric.accentColor,
                modifier = Modifier.size(22.dp),
            )
            Spacer(Modifier.height(4.dp))
            Text(
                text = metric.value,
                fontFamily = BrandDisplayFont,
                fontWeight = FontWeight.Bold,
                fontSize = 17.sp,
                color = ForestGreenDark,
                maxLines = 1,
            )
            Text(
                text = if (isHindi) metric.labelHi else metric.labelEn,
                style = MaterialTheme.typography.labelSmall,
                color = TextSecondary,
                textAlign = TextAlign.Center,
                maxLines = 1,
                overflow = TextOverflow.Ellipsis,
            )
        }
    }
}

@Composable
private fun ServicePhotoCardsSection(
    isHindi: Boolean,
    services: List<ServiceItem>,
    onServiceClick: (ServiceId) -> Unit,
) {
    Column(modifier = Modifier.fillMaxWidth()) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 16.dp),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.SpaceBetween,
        ) {
            Column {
                Text(
                    text = if (isHindi) "हमारी मुख्य सेवाएं" else "Our Core Services",
                    style = MaterialTheme.typography.titleLarge,
                    color = ForestGreenDark,
                    fontWeight = FontWeight.Bold,
                )
                Text(
                    text = if (isHindi) "हर सेवा मानवता और करुणा को समर्पित" else "Every pillar dedicated to compassion",
                    style = MaterialTheme.typography.bodySmall,
                    color = TextSecondary,
                )
            }
        }
        Spacer(Modifier.height(10.dp))

        LazyRow(
            contentPadding = PaddingValues(horizontal = 14.dp),
            horizontalArrangement = Arrangement.spacedBy(12.dp),
        ) {
            items(services, key = { it.id.key }) { service ->
                ServiceShowcaseCard(
                    service = service,
                    isHindi = isHindi,
                    onClick = { onServiceClick(service.id) },
                )
            }
        }
    }
}

@Composable
private fun ServiceShowcaseCard(
    service: ServiceItem,
    isHindi: Boolean,
    onClick: () -> Unit,
) {
    Card(
        onClick = onClick,
        modifier = Modifier
            .width(206.dp)
            .testTag("service_card_${service.id.key}"),
        shape = RoundedCornerShape(18.dp),
        colors = CardDefaults.cardColors(containerColor = CardWhite),
        border = BorderStroke(1.dp, BorderSoft),
        elevation = CardDefaults.cardElevation(defaultElevation = 3.dp),
    ) {
        Column(modifier = Modifier.fillMaxWidth()) {
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .height(126.dp)
            ) {
                BrandImage(
                    drawableRes = service.imageRes,
                    contentDescription = if (isHindi) service.titleHi else service.titleEn,
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(108.dp)
                        .clip(RoundedCornerShape(topStart = 18.dp, topEnd = 18.dp)),
                    contentScale = ContentScale.Crop,
                )

                // Overlapping circular colored badge directly from mockup
                Box(
                    modifier = Modifier
                        .align(Alignment.BottomCenter)
                        .offset(y = (-2).dp)
                        .size(42.dp)
                        .clip(CircleShape)
                        .background(service.badgeColor)
                        .border(2.5.dp, CardWhite, CircleShape),
                    contentAlignment = Alignment.Center,
                ) {
                    Icon(
                        imageVector = service.icon,
                        contentDescription = null,
                        tint = Color.White,
                        modifier = Modifier.size(22.dp),
                    )
                }
            }

            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 12.dp)
                    .padding(bottom = 14.dp, top = 2.dp),
                horizontalAlignment = Alignment.CenterHorizontally,
            ) {
                Text(
                    text = if (isHindi) service.titleHi else service.titleEn,
                    style = MaterialTheme.typography.titleMedium,
                    color = ForestGreenDark,
                    fontWeight = FontWeight.Bold,
                    textAlign = TextAlign.Center,
                    maxLines = 1,
                    overflow = TextOverflow.Ellipsis,
                )
                Spacer(Modifier.height(4.dp))
                Text(
                    text = if (isHindi) service.shortDescHi else service.shortDescEn,
                    style = MaterialTheme.typography.bodySmall,
                    color = TextSecondary,
                    textAlign = TextAlign.Center,
                    maxLines = 2,
                    overflow = TextOverflow.Ellipsis,
                    modifier = Modifier.height(34.dp),
                )
                Spacer(Modifier.height(8.dp))
                Row(verticalAlignment = Alignment.CenterVertically) {
                    Text(
                        text = if (isHindi) "और जानें" else "Learn more",
                        style = MaterialTheme.typography.labelMedium,
                        color = EmeraldPrimary,
                        fontWeight = FontWeight.Bold,
                    )
                    Spacer(Modifier.width(4.dp))
                    Icon(
                        imageVector = Icons.AutoMirrored.Rounded.ArrowForward,
                        contentDescription = null,
                        tint = EmeraldPrimary,
                        modifier = Modifier.size(15.dp),
                    )
                }
            }
        }
    }
}

@Composable
private fun GalleryHighlightsSection(
    isHindi: Boolean,
    photos: List<GalleryPhoto>,
    onPhotoClick: () -> Unit,
    onSeeAllClick: () -> Unit,
) {
    Column(modifier = Modifier.fillMaxWidth()) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 16.dp),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.SpaceBetween,
        ) {
            Text(
                text = if (isHindi) "हमारी सेवा की झलकियां" else "Service Gallery",
                style = MaterialTheme.typography.titleLarge,
                color = ForestGreenDark,
                fontWeight = FontWeight.Bold,
                modifier = Modifier.weight(1f),
            )
            Surface(
                onClick = onSeeAllClick,
                shape = RoundedCornerShape(20.dp),
                color = ForestGreen,
                modifier = Modifier.testTag("gallery_see_all_button"),
            ) {
                Row(
                    modifier = Modifier.padding(horizontal = 12.dp, vertical = 7.dp),
                    verticalAlignment = Alignment.CenterVertically,
                ) {
                    Text(
                        text = if (isHindi) "सभी फोटो देखें" else "View All",
                        color = Color.White,
                        style = MaterialTheme.typography.labelMedium,
                        fontWeight = FontWeight.Bold,
                    )
                    Spacer(Modifier.width(4.dp))
                    Icon(
                        imageVector = Icons.AutoMirrored.Rounded.ArrowForward,
                        contentDescription = null,
                        tint = GoldenYellow,
                        modifier = Modifier.size(15.dp),
                    )
                }
            }
        }

        Spacer(Modifier.height(10.dp))

        LazyRow(
            contentPadding = PaddingValues(horizontal = 14.dp),
            horizontalArrangement = Arrangement.spacedBy(10.dp),
        ) {
            items(photos, key = { it.id }) { photo ->
                Box(
                    modifier = Modifier
                        .width(154.dp)
                        .aspectRatio(4f / 3f)
                        .clip(RoundedCornerShape(14.dp))
                        .border(1.dp, BorderSoft, RoundedCornerShape(14.dp))
                        .clickable(onClick = onPhotoClick)
                        .testTag("home_gallery_${photo.id}"),
                ) {
                    BrandImage(
                        drawableRes = photo.imageRes,
                        contentDescription = if (isHindi) photo.titleHi else photo.titleEn,
                        modifier = Modifier.fillMaxSize(),
                        contentScale = ContentScale.Crop,
                    )
                    Box(
                        modifier = Modifier
                            .align(Alignment.BottomCenter)
                            .fillMaxWidth()
                            .background(
                                Brush.verticalGradient(
                                    colors = listOf(Color.Transparent, Color.Black.copy(alpha = 0.72f))
                                )
                            )
                            .padding(horizontal = 8.dp, vertical = 6.dp)
                    ) {
                        Text(
                            text = if (isHindi) photo.titleHi else photo.titleEn,
                            color = Color.White,
                            style = MaterialTheme.typography.labelSmall,
                            fontWeight = FontWeight.SemiBold,
                            maxLines = 1,
                            overflow = TextOverflow.Ellipsis,
                        )
                    }
                }
            }
        }
    }
}

@Composable
private fun DonationAppealBanner(
    isHindi: Boolean,
    onDonateClick: () -> Unit,
    onUpiClick: () -> Unit,
    onPhoneClick: () -> Unit,
) {
    Card(
        modifier = Modifier
            .fillMaxWidth()
            .padding(horizontal = 14.dp),
        shape = RoundedCornerShape(20.dp),
        colors = CardDefaults.cardColors(containerColor = CardWhite),
        border = BorderStroke(1.dp, BorderSoft),
        elevation = CardDefaults.cardElevation(defaultElevation = 3.dp),
    ) {
        Column(modifier = Modifier.fillMaxWidth()) {
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .background(
                        Brush.horizontalGradient(
                            colors = listOf(ForestGreenDark, EmeraldPrimary, EmeraldBright)
                        )
                    )
                    .padding(16.dp)
            ) {
                Column(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalAlignment = Alignment.CenterHorizontally,
                ) {
                    Row(verticalAlignment = Alignment.CenterVertically) {
                        Box(
                            modifier = Modifier
                                .size(44.dp)
                                .clip(CircleShape)
                                .background(Color.White.copy(alpha = 0.16f)),
                            contentAlignment = Alignment.Center,
                        ) {
                            Icon(
                                imageVector = Icons.Rounded.VolunteerActivism,
                                contentDescription = null,
                                tint = GoldenYellow,
                                modifier = Modifier.size(26.dp),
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
                            Text(
                                text = if (isHindi) "आइए दान करें और मानवता की सेवा में सहभागी बनें।" else "Join hands in serving humanity with compassion.",
                                color = Color.White.copy(alpha = 0.9f),
                                style = MaterialTheme.typography.bodySmall,
                            )
                        }
                    }
                    Spacer(Modifier.height(14.dp))
                    Button(
                        onClick = onDonateClick,
                        colors = ButtonDefaults.buttonColors(
                            containerColor = GoldenYellow,
                            contentColor = ForestGreenDark,
                        ),
                        shape = RoundedCornerShape(26.dp),
                        modifier = Modifier
                            .fillMaxWidth()
                            .height(48.dp)
                            .testTag("appeal_donate_button"),
                    ) {
                        Icon(
                            imageVector = Icons.Rounded.Favorite,
                            contentDescription = null,
                            tint = Color(0xFFD32F2F),
                            modifier = Modifier.size(18.dp),
                        )
                        Spacer(Modifier.width(8.dp))
                        Text(
                            text = if (isHindi) "Donate Now • अभी दान करें" else "Donate Now",
                            style = MaterialTheme.typography.labelLarge,
                            fontWeight = FontWeight.Bold,
                        )
                    }
                }
            }

            // Bottom strip with UPI Payment chips and Contact phone matching mockup
            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .background(SoftSageSurface.copy(alpha = 0.5f))
                    .padding(horizontal = 14.dp, vertical = 12.dp),
                horizontalAlignment = Alignment.CenterHorizontally,
                verticalArrangement = Arrangement.spacedBy(10.dp),
            ) {
                Text(
                    text = if (isHindi) "UPI / Online Payment" else "UPI / Online Payment",
                    style = MaterialTheme.typography.labelSmall,
                    color = TextSecondary,
                    fontWeight = FontWeight.Bold,
                )
                UpiBadgesRow(onSelectMethod = { onUpiClick() })
                HorizontalDivider(color = BorderSoft)
                Row(
                    modifier = Modifier
                        .clip(RoundedCornerShape(10.dp))
                        .clickable(onClick = onPhoneClick)
                        .padding(horizontal = 10.dp, vertical = 6.dp)
                        .testTag("appeal_phone_button"),
                    verticalAlignment = Alignment.CenterVertically,
                ) {
                    Icon(
                        imageVector = Icons.Rounded.Call,
                        contentDescription = null,
                        tint = EmeraldPrimary,
                        modifier = Modifier.size(18.dp),
                    )
                    Spacer(Modifier.width(6.dp))
                    Text(
                        text = (if (isHindi) "संपर्क करें: " else "Helpline: ") + BrandInfo.PHONE,
                        style = MaterialTheme.typography.titleSmall,
                        color = ForestGreenDark,
                        fontWeight = FontWeight.Bold,
                    )
                }
            }
        }
    }
}

@Composable
private fun MissionFooterSection(
    isHindi: Boolean,
    onNavigateAbout: () -> Unit,
    onNavigateGallery: () -> Unit,
    onNavigateVolunteer: () -> Unit,
    onNavigateDonate: () -> Unit,
    onNavigateContact: () -> Unit,
) {
    Surface(
        modifier = Modifier
            .fillMaxWidth()
            .padding(horizontal = 14.dp),
        shape = RoundedCornerShape(20.dp),
        color = ForestGreenDark,
    ) {
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .padding(18.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp),
        ) {
            Row(verticalAlignment = Alignment.CenterVertically) {
                BhikhariJiLogoMark(size = 42.dp)
                Spacer(Modifier.width(10.dp))
                Column {
                    Text(
                        text = BrandInfo.NAME,
                        fontFamily = BrandDisplayFont,
                        fontWeight = FontWeight.Bold,
                        fontSize = 18.sp,
                        color = Color.White,
                    )
                    Text(
                        text = if (isHindi) BrandInfo.TAGLINE_HI else BrandInfo.TAGLINE_EN,
                        style = MaterialTheme.typography.labelSmall,
                        color = GoldenYellow,
                    )
                }
            }

            Text(
                text = if (isHindi) BrandInfo.MISSION_HI else BrandInfo.MISSION_EN,
                style = MaterialTheme.typography.bodySmall,
                color = Color.White.copy(alpha = 0.9f),
            )

            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(8.dp),
            ) {
                FooterLinkPill(if (isHindi) "परिचय" else "About", onNavigateAbout)
                FooterLinkPill(if (isHindi) "गैलरी" else "Gallery", onNavigateGallery)
                FooterLinkPill(if (isHindi) "स्वयंसेवक" else "Volunteer", onNavigateVolunteer)
                FooterLinkPill(if (isHindi) "दान" else "Donate", onNavigateDonate)
                FooterLinkPill(if (isHindi) "संपर्क" else "Contact", onNavigateContact)
            }

            HorizontalDivider(color = Color.White.copy(alpha = 0.16f))

            Text(
                text = "© 2025 Bhikhari Ji. All Rights Reserved. • Patna, Bihar",
                style = MaterialTheme.typography.labelSmall,
                color = Color.White.copy(alpha = 0.72f),
                textAlign = TextAlign.Center,
                modifier = Modifier.fillMaxWidth(),
            )
        }
    }
}

@Composable
private fun FooterLinkPill(
    label: String,
    onClick: () -> Unit,
) {
    Surface(
        onClick = onClick,
        shape = RoundedCornerShape(12.dp),
        color = Color.White.copy(alpha = 0.12f),
    ) {
        Text(
            text = label,
            color = Color.White,
            style = MaterialTheme.typography.labelSmall,
            modifier = Modifier.padding(horizontal = 8.dp, vertical = 6.dp),
        )
    }
}
