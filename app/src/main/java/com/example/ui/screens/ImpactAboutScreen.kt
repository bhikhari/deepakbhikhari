package com.example.ui.screens

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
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
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.rounded.Eco
import androidx.compose.material.icons.rounded.Favorite
import androidx.compose.material.icons.rounded.Groups
import androidx.compose.material.icons.rounded.Handshake
import androidx.compose.material.icons.rounded.LocationOn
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
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.R
import com.example.data.BhikhariJiRepository
import com.example.data.BrandInfo
import com.example.ui.components.BhikhariJiLogoMark
import com.example.ui.components.BrandImage
import com.example.ui.components.SubScreenTopBar
import com.example.ui.theme.BorderSoft
import com.example.ui.theme.BrandDisplayFont
import com.example.ui.theme.CardWhite
import com.example.ui.theme.EmeraldPrimary
import com.example.ui.theme.ForestGreen
import com.example.ui.theme.ForestGreenDark
import com.example.ui.theme.GoldenYellow
import com.example.ui.theme.OffWhiteBg
import com.example.ui.theme.SoftSageSurface
import com.example.ui.theme.TextPrimary
import com.example.ui.theme.TextSecondary

@Composable
fun ImpactAboutScreen(
    isHindi: Boolean,
    onToggleLanguage: () -> Unit,
    onBack: () -> Unit,
    onNavigateDonate: () -> Unit,
    onNavigateVolunteer: () -> Unit,
) {
    val metrics = BhikhariJiRepository.impactMetrics

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(OffWhiteBg)
    ) {
        SubScreenTopBar(
            title = if (isHindi) "हमारा परिचय व प्रभाव" else "About Us & Impact",
            subtitle = if (isHindi) BrandInfo.TAGLINE_HI else BrandInfo.TAGLINE_EN,
            onBack = onBack,
            isHindi = isHindi,
            onToggleLanguage = onToggleLanguage,
        )

        LazyColumn(
            modifier = Modifier
                .fillMaxSize()
                .testTag("impact_about_list"),
            contentPadding = PaddingValues(16.dp),
            verticalArrangement = Arrangement.spacedBy(16.dp),
        ) {
            item {
                Card(
                    shape = RoundedCornerShape(22.dp),
                    elevation = CardDefaults.cardElevation(defaultElevation = 4.dp),
                ) {
                    Box(modifier = Modifier.fillMaxWidth()) {
                        BrandImage(
                            drawableRes = R.drawable.img_hero_banner,
                            contentDescription = "Bhikhari Ji impact",
                            modifier = Modifier
                                .fillMaxWidth()
                                .height(210.dp),
                            contentScale = ContentScale.Crop,
                        )
                        Box(
                            modifier = Modifier
                                .fillMaxWidth()
                                .height(210.dp)
                                .background(
                                    Brush.verticalGradient(
                                        listOf(
                                            ForestGreenDark.copy(alpha = 0.55f),
                                            ForestGreenDark.copy(alpha = 0.90f),
                                        )
                                    )
                                )
                        )
                        Column(
                            modifier = Modifier
                                .fillMaxWidth()
                                .height(210.dp)
                                .padding(18.dp),
                            verticalArrangement = Arrangement.Center,
                            horizontalAlignment = Alignment.CenterHorizontally,
                        ) {
                            BhikhariJiLogoMark(size = 58.dp)
                            Spacer(Modifier.height(10.dp))
                            Text(
                                text = BrandInfo.NAME,
                                fontFamily = BrandDisplayFont,
                                fontWeight = FontWeight.Bold,
                                fontSize = 26.sp,
                                color = Color.White,
                            )
                            Text(
                                text = if (isHindi) BrandInfo.HERO_HEADLINE_HI else BrandInfo.HERO_HEADLINE_EN,
                                style = MaterialTheme.typography.titleSmall,
                                color = GoldenYellow,
                                textAlign = TextAlign.Center,
                            )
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
                        modifier = Modifier.padding(16.dp),
                        verticalArrangement = Arrangement.spacedBy(8.dp),
                    ) {
                        Text(
                            text = if (isHindi) "हमारा संकल्प" else "Our Mission",
                            style = MaterialTheme.typography.titleLarge,
                            color = ForestGreenDark,
                            fontWeight = FontWeight.Bold,
                        )
                        Text(
                            text = if (isHindi) {
                                "भिकारी जी संस्था पटना, बिहार से शुरू हुई एक जन-सेवा पहल है जिसका मूल उद्देश्य दिव्यांग भाई-बहनों, अस्पतालों में जरूरतमंद मरीजों, बेघर व गरीब परिवारों, बेजुबान पशु-पक्षियों और प्रकृति का निस्वार्थ संरक्षण व सेवा करना है।"
                            } else {
                                "Bhikhari Ji is a grassroots social service initiative rooted in Patna, Bihar, devoted to selfless care for persons with disabilities, needy hospital patients, homeless families, street animals, and our green environment."
                            },
                            style = MaterialTheme.typography.bodyLarge,
                            color = TextSecondary,
                        )
                        Row(
                            modifier = Modifier.padding(top = 4.dp),
                            verticalAlignment = Alignment.CenterVertically,
                        ) {
                            Icon(
                                imageVector = Icons.Rounded.LocationOn,
                                contentDescription = null,
                                tint = EmeraldPrimary,
                                modifier = Modifier.size(18.dp),
                            )
                            Spacer(Modifier.width(6.dp))
                            Text(
                                text = if (isHindi) BrandInfo.ADDRESS_FULL_HI else BrandInfo.ADDRESS_FULL_EN,
                                style = MaterialTheme.typography.labelMedium,
                                color = ForestGreenDark,
                            )
                        }
                    }
                }
            }

            item {
                Text(
                    text = if (isHindi) "अब तक का प्रभाव (Our Impact)" else "Our Impact So Far",
                    style = MaterialTheme.typography.titleLarge,
                    color = ForestGreenDark,
                    fontWeight = FontWeight.Bold,
                )
            }

            item {
                Column(verticalArrangement = Arrangement.spacedBy(10.dp)) {
                    metrics.chunked(2).forEach { pair ->
                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.spacedBy(10.dp),
                        ) {
                            pair.forEach { metric ->
                                Card(
                                    modifier = Modifier.weight(1f),
                                    shape = RoundedCornerShape(16.dp),
                                    colors = CardDefaults.cardColors(containerColor = CardWhite),
                                    border = BorderStroke(1.dp, BorderSoft),
                                    elevation = CardDefaults.cardElevation(defaultElevation = 2.dp),
                                ) {
                                    Column(
                                        modifier = Modifier
                                            .fillMaxWidth()
                                            .padding(14.dp),
                                        horizontalAlignment = Alignment.CenterHorizontally,
                                    ) {
                                        Box(
                                            modifier = Modifier
                                                .size(44.dp)
                                                .clip(CircleShape)
                                                .background(metric.accentColor.copy(alpha = 0.14f)),
                                            contentAlignment = Alignment.Center,
                                        ) {
                                            Icon(
                                                imageVector = metric.icon,
                                                contentDescription = null,
                                                tint = metric.accentColor,
                                                modifier = Modifier.size(24.dp),
                                            )
                                        }
                                        Spacer(Modifier.height(8.dp))
                                        Text(
                                            text = metric.value,
                                            fontFamily = BrandDisplayFont,
                                            fontWeight = FontWeight.Bold,
                                            fontSize = 22.sp,
                                            color = ForestGreenDark,
                                        )
                                        Text(
                                            text = if (isHindi) metric.labelHi else metric.labelEn,
                                            style = MaterialTheme.typography.labelMedium,
                                            color = TextSecondary,
                                            textAlign = TextAlign.Center,
                                        )
                                    }
                                }
                            }
                        }
                    }
                }
            }

            item {
                Surface(
                    shape = RoundedCornerShape(18.dp),
                    color = SoftSageSurface,
                    border = BorderStroke(1.dp, EmeraldPrimary.copy(alpha = 0.25f)),
                ) {
                    Column(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(16.dp),
                        verticalArrangement = Arrangement.spacedBy(12.dp),
                    ) {
                        Row(verticalAlignment = Alignment.CenterVertically) {
                            Icon(
                                imageVector = Icons.Rounded.Eco,
                                contentDescription = null,
                                tint = EmeraldPrimary,
                                modifier = Modifier.size(24.dp),
                            )
                            Spacer(Modifier.width(8.dp))
                            Text(
                                text = if (isHindi) "हरियाली ही जीवन है..." else "Greenery is Life...",
                                style = MaterialTheme.typography.titleMedium,
                                color = ForestGreenDark,
                                fontWeight = FontWeight.Bold,
                            )
                        }
                        Text(
                            text = if (isHindi) {
                                "हमारा विश्वास है कि मानव सेवा, जीव दया और प्रकृति संरक्षण एक ही सूत्र में बंधे हैं। प्रत्येक व्यक्ति का छोटा प्रयास समाज में बड़ा बदलाव ला सकता है।"
                            } else {
                                "We believe human service, kindness to animals, and environmental care are deeply connected. Every small effort creates lasting change."
                            },
                            style = MaterialTheme.typography.bodyMedium,
                            color = TextPrimary,
                        )
                        Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                            Icon(
                                imageVector = Icons.Rounded.Handshake,
                                contentDescription = null,
                                tint = ForestGreen,
                                modifier = Modifier.size(18.dp),
                            )
                            Text(
                                text = if (isHindi) "100% पारदर्शी व जन-सहभागिता आधारित सेवा" else "100% Transparent Community-Driven Care",
                                style = MaterialTheme.typography.labelMedium,
                                color = ForestGreenDark,
                            )
                        }
                    }
                }
            }

            item {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.spacedBy(10.dp),
                ) {
                    Button(
                        onClick = onNavigateDonate,
                        colors = ButtonDefaults.buttonColors(
                            containerColor = GoldenYellow,
                            contentColor = ForestGreenDark,
                        ),
                        shape = RoundedCornerShape(26.dp),
                        modifier = Modifier
                            .weight(1f)
                            .height(50.dp)
                            .testTag("about_donate_button"),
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
                            fontWeight = FontWeight.Bold,
                        )
                    }

                    OutlinedButton(
                        onClick = onNavigateVolunteer,
                        shape = RoundedCornerShape(26.dp),
                        border = BorderStroke(1.5.dp, EmeraldPrimary),
                        modifier = Modifier
                            .weight(1f)
                            .height(50.dp)
                            .testTag("about_volunteer_button"),
                    ) {
                        Icon(
                            imageVector = Icons.Rounded.Groups,
                            contentDescription = null,
                            tint = EmeraldPrimary,
                            modifier = Modifier.size(18.dp),
                        )
                        Spacer(Modifier.width(6.dp))
                        Text(
                            text = if (isHindi) "Volunteer" else "Volunteer",
                            color = ForestGreenDark,
                            fontWeight = FontWeight.Bold,
                        )
                    }
                }
            }
        }
    }
}
