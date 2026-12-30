package com.example.ui.screens

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.border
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
import androidx.compose.material.icons.rounded.CheckCircle
import androidx.compose.material.icons.rounded.Favorite
import androidx.compose.material.icons.rounded.Groups
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.data.BhikhariJiRepository
import com.example.data.BrandInfo
import com.example.data.ServiceId
import com.example.ui.components.BrandImage
import com.example.ui.components.SubScreenTopBar
import com.example.ui.components.shareAppText
import com.example.ui.theme.BorderSoft
import com.example.ui.theme.BrandDisplayFont
import com.example.ui.theme.CardWhite
import com.example.ui.theme.EmeraldPrimary
import com.example.ui.theme.ForestGreenDark
import com.example.ui.theme.GoldenYellow
import com.example.ui.theme.OffWhiteBg
import com.example.ui.theme.SoftSageSurface
import com.example.ui.theme.TextPrimary
import com.example.ui.theme.TextSecondary

@Composable
fun ServiceDetailScreen(
    serviceId: ServiceId,
    isHindi: Boolean,
    onToggleLanguage: () -> Unit,
    onBack: () -> Unit,
    onDonateForCause: (String) -> Unit,
    onBecomeVolunteer: () -> Unit,
    onOpenGallery: (String) -> Unit,
) {
    val context = LocalContext.current
    val service = BhikhariJiRepository.services.firstOrNull { it.id == serviceId }
        ?: BhikhariJiRepository.services.first()
    val relatedPhotos = BhikhariJiRepository.galleryPhotos.filter { it.categoryKey == service.id.key }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(OffWhiteBg)
    ) {
        SubScreenTopBar(
            title = if (isHindi) service.titleHi else service.titleEn,
            subtitle = if (isHindi) BrandInfo.NAME else BrandInfo.NAME,
            onBack = onBack,
            isHindi = isHindi,
            onToggleLanguage = onToggleLanguage,
            onShare = {
                shareAppText(
                    context,
                    "${service.titleHi} (${BrandInfo.NAME})\n${service.fullDescHi}\nसंपर्क: ${BrandInfo.PHONE}"
                )
            },
        )

        LazyColumn(
            modifier = Modifier
                .fillMaxSize()
                .testTag("service_detail_list"),
            contentPadding = PaddingValues(bottom = 28.dp),
            verticalArrangement = Arrangement.spacedBy(16.dp),
        ) {
            item {
                Box(
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(250.dp)
                ) {
                    BrandImage(
                        drawableRes = service.imageRes,
                        contentDescription = if (isHindi) service.titleHi else service.titleEn,
                        modifier = Modifier
                            .fillMaxWidth()
                            .height(226.dp),
                        contentScale = ContentScale.Crop,
                    )
                    Box(
                        modifier = Modifier
                            .fillMaxWidth()
                            .height(226.dp)
                            .background(
                                Brush.verticalGradient(
                                    0.0f to Color.Transparent,
                                    0.6f to Color.Transparent,
                                    1.0f to ForestGreenDark.copy(alpha = 0.6f),
                                )
                            )
                    )
                    Box(
                        modifier = Modifier
                            .align(Alignment.BottomCenter)
                            .size(56.dp)
                            .clip(CircleShape)
                            .background(service.badgeColor)
                            .border(3.dp, CardWhite, CircleShape),
                        contentAlignment = Alignment.Center,
                    ) {
                        Icon(
                            imageVector = service.icon,
                            contentDescription = null,
                            tint = Color.White,
                            modifier = Modifier.size(30.dp),
                        )
                    }
                }
            }

            item {
                Column(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(horizontal = 16.dp),
                    horizontalAlignment = Alignment.CenterHorizontally,
                ) {
                    Text(
                        text = if (isHindi) service.titleHi else service.titleEn,
                        style = MaterialTheme.typography.headlineMedium,
                        color = ForestGreenDark,
                        fontWeight = FontWeight.Bold,
                    )
                    Spacer(Modifier.height(6.dp))
                    Surface(
                        shape = RoundedCornerShape(16.dp),
                        color = service.badgeColor.copy(alpha = 0.12f),
                        border = BorderStroke(1.dp, service.badgeColor.copy(alpha = 0.3f)),
                    ) {
                        Row(
                            modifier = Modifier.padding(horizontal = 14.dp, vertical = 6.dp),
                            verticalAlignment = Alignment.CenterVertically,
                        ) {
                            Text(
                                text = service.impactValue,
                                fontFamily = BrandDisplayFont,
                                fontWeight = FontWeight.Bold,
                                fontSize = 15.sp,
                                color = service.badgeColor,
                            )
                            Spacer(Modifier.width(6.dp))
                            Text(
                                text = if (isHindi) service.impactLabelHi else service.impactLabelEn,
                                style = MaterialTheme.typography.labelMedium,
                                color = TextPrimary,
                            )
                        }
                    }
                }
            }

            item {
                Card(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(horizontal = 16.dp),
                    shape = RoundedCornerShape(18.dp),
                    colors = CardDefaults.cardColors(containerColor = CardWhite),
                    border = BorderStroke(1.dp, BorderSoft),
                ) {
                    Column(
                        modifier = Modifier.padding(16.dp),
                        verticalArrangement = Arrangement.spacedBy(8.dp),
                    ) {
                        Text(
                            text = if (isHindi) "हमारा कार्य व उद्देश्य" else "About This Initiative",
                            style = MaterialTheme.typography.titleMedium,
                            color = ForestGreenDark,
                            fontWeight = FontWeight.Bold,
                        )
                        Text(
                            text = if (isHindi) service.fullDescHi else service.fullDescEn,
                            style = MaterialTheme.typography.bodyLarge,
                            color = TextSecondary,
                        )
                    }
                }
            }

            item {
                Card(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(horizontal = 16.dp),
                    shape = RoundedCornerShape(18.dp),
                    colors = CardDefaults.cardColors(containerColor = SoftSageSurface.copy(alpha = 0.7f)),
                    border = BorderStroke(1.dp, EmeraldPrimary.copy(alpha = 0.18f)),
                ) {
                    Column(
                        modifier = Modifier.padding(16.dp),
                        verticalArrangement = Arrangement.spacedBy(10.dp),
                    ) {
                        Text(
                            text = if (isHindi) "प्रमुख सेवा कार्य" else "Key Activities",
                            style = MaterialTheme.typography.titleMedium,
                            color = ForestGreenDark,
                            fontWeight = FontWeight.Bold,
                        )
                        val highlights = if (isHindi) service.highlightsHi else service.highlightsEn
                        highlights.forEach { point ->
                            Row(
                                verticalAlignment = Alignment.Top,
                                modifier = Modifier.fillMaxWidth(),
                            ) {
                                Icon(
                                    imageVector = Icons.Rounded.CheckCircle,
                                    contentDescription = null,
                                    tint = service.badgeColor,
                                    modifier = Modifier
                                        .padding(top = 2.dp)
                                        .size(20.dp),
                                )
                                Spacer(Modifier.width(10.dp))
                                Text(
                                    text = point,
                                    style = MaterialTheme.typography.bodyMedium,
                                    color = TextPrimary,
                                    modifier = Modifier.weight(1f),
                                )
                            }
                        }
                    }
                }
            }

            if (relatedPhotos.isNotEmpty()) {
                item {
                    Column(modifier = Modifier.fillMaxWidth()) {
                        Row(
                            modifier = Modifier
                                .fillMaxWidth()
                                .padding(horizontal = 16.dp),
                            horizontalArrangement = Arrangement.SpaceBetween,
                            verticalAlignment = Alignment.CenterVertically,
                        ) {
                            Text(
                                text = if (isHindi) "संबंधित झलकियां" else "Related Photos",
                                style = MaterialTheme.typography.titleMedium,
                                color = ForestGreenDark,
                                fontWeight = FontWeight.Bold,
                            )
                            Surface(
                                onClick = { onOpenGallery(service.id.key) },
                                shape = RoundedCornerShape(14.dp),
                                color = SoftSageSurface,
                            ) {
                                Text(
                                    text = if (isHindi) "गैलरी देखें" else "Open Gallery",
                                    color = EmeraldPrimary,
                                    style = MaterialTheme.typography.labelMedium,
                                    modifier = Modifier.padding(horizontal = 10.dp, vertical = 6.dp),
                                )
                            }
                        }
                        Spacer(Modifier.height(10.dp))
                        LazyRow(
                            contentPadding = PaddingValues(horizontal = 16.dp),
                            horizontalArrangement = Arrangement.spacedBy(10.dp),
                        ) {
                            items(relatedPhotos, key = { it.id }) { photo ->
                                BrandImage(
                                    drawableRes = photo.imageRes,
                                    contentDescription = if (isHindi) photo.titleHi else photo.titleEn,
                                    modifier = Modifier
                                        .width(190.dp)
                                        .aspectRatio(4f / 3f)
                                        .clip(RoundedCornerShape(14.dp))
                                        .border(1.dp, BorderSoft, RoundedCornerShape(14.dp)),
                                    contentScale = ContentScale.Crop,
                                )
                            }
                        }
                    }
                }
            }

            item {
                Column(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(horizontal = 16.dp),
                    verticalArrangement = Arrangement.spacedBy(10.dp),
                ) {
                    Button(
                        onClick = { onDonateForCause(service.id.key) },
                        colors = ButtonDefaults.buttonColors(
                            containerColor = GoldenYellow,
                            contentColor = ForestGreenDark,
                        ),
                        shape = RoundedCornerShape(26.dp),
                        modifier = Modifier
                            .fillMaxWidth()
                            .height(52.dp)
                            .testTag("service_donate_button"),
                    ) {
                        Icon(
                            imageVector = Icons.Rounded.Favorite,
                            contentDescription = null,
                            tint = Color(0xFFD32F2F),
                            modifier = Modifier.size(20.dp),
                        )
                        Spacer(Modifier.width(8.dp))
                        Text(
                            text = if (isHindi) "इस सेवा के लिए दान करें" else "Support This Cause",
                            style = MaterialTheme.typography.labelLarge,
                            fontWeight = FontWeight.Bold,
                        )
                    }

                    OutlinedButton(
                        onClick = onBecomeVolunteer,
                        colors = ButtonDefaults.outlinedButtonColors(
                            contentColor = ForestGreenDark,
                            containerColor = CardWhite,
                        ),
                        border = BorderStroke(1.5.dp, EmeraldPrimary),
                        shape = RoundedCornerShape(26.dp),
                        modifier = Modifier
                            .fillMaxWidth()
                            .height(50.dp)
                            .testTag("service_volunteer_button"),
                    ) {
                        Icon(
                            imageVector = Icons.Rounded.Groups,
                            contentDescription = null,
                            tint = EmeraldPrimary,
                            modifier = Modifier.size(20.dp),
                        )
                        Spacer(Modifier.width(8.dp))
                        Text(
                            text = if (isHindi) "स्वयंसेवक बनकर जुड़ें" else "Join as a Volunteer",
                            style = MaterialTheme.typography.labelLarge,
                            fontWeight = FontWeight.Bold,
                        )
                    }
                }
            }
        }
    }
}
