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
import androidx.compose.foundation.layout.aspectRatio
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.foundation.lazy.grid.items
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.rounded.Close
import androidx.compose.material.icons.rounded.LocationOn
import androidx.compose.material.icons.rounded.Share
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.FilterChip
import androidx.compose.material3.FilterChipDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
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
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.compose.ui.window.Dialog
import androidx.compose.ui.window.DialogProperties
import com.example.data.BhikhariJiRepository
import com.example.data.BrandInfo
import com.example.data.GalleryPhoto
import com.example.ui.components.BrandImage
import com.example.ui.components.SubScreenTopBar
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

private data class GalleryCategory(val key: String, val labelHi: String, val labelEn: String)

private val galleryCategories = listOf(
    GalleryCategory("all", "सभी", "All"),
    GalleryCategory("divyang", "दिव्यांग", "Divyang"),
    GalleryCategory("medical", "चिकित्सा", "Medical"),
    GalleryCategory("homeless", "भोजन व वस्त्र", "Food & Aid"),
    GalleryCategory("animal", "पशु सेवा", "Animals"),
    GalleryCategory("nature", "प्रकृति", "Nature"),
)

@Composable
fun GalleryScreen(
    selectedFilter: String,
    isHindi: Boolean,
    onSelectFilter: (String) -> Unit,
    onToggleLanguage: () -> Unit,
    onBack: () -> Unit,
) {
    val context = LocalContext.current
    var previewPhoto by remember { mutableStateOf<GalleryPhoto?>(null) }

    val filtered = remember(selectedFilter) {
        if (selectedFilter == "all") {
            BhikhariJiRepository.galleryPhotos
        } else {
            BhikhariJiRepository.galleryPhotos.filter { it.categoryKey == selectedFilter }
        }
    }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(OffWhiteBg)
    ) {
        SubScreenTopBar(
            title = if (isHindi) "हमारी सेवा की झलकियां" else "Service Gallery",
            subtitle = if (isHindi) "करुणा और सेवा के वास्तविक पल" else "Moments of compassion & action",
            onBack = onBack,
            isHindi = isHindi,
            onToggleLanguage = onToggleLanguage,
        )

        LazyRow(
            contentPadding = PaddingValues(horizontal = 14.dp, vertical = 12.dp),
            horizontalArrangement = Arrangement.spacedBy(8.dp),
        ) {
            items(galleryCategories, key = { it.key }) { cat ->
                val selected = cat.key == selectedFilter
                FilterChip(
                    selected = selected,
                    onClick = { onSelectFilter(cat.key) },
                    label = {
                        Text(
                            text = if (isHindi) cat.labelHi else cat.labelEn,
                            fontWeight = if (selected) FontWeight.Bold else FontWeight.Medium,
                        )
                    },
                    colors = FilterChipDefaults.filterChipColors(
                        selectedContainerColor = EmeraldPrimary,
                        selectedLabelColor = Color.White,
                        containerColor = CardWhite,
                        labelColor = ForestGreenDark,
                    ),
                    border = FilterChipDefaults.filterChipBorder(
                        enabled = true,
                        selected = selected,
                        borderColor = BorderSoft,
                        selectedBorderColor = EmeraldPrimary,
                    ),
                    modifier = Modifier.testTag("gallery_chip_${cat.key}"),
                )
            }
        }

        LazyVerticalGrid(
            columns = GridCells.Adaptive(minSize = 160.dp),
            modifier = Modifier
                .fillMaxSize()
                .testTag("gallery_grid"),
            contentPadding = PaddingValues(start = 14.dp, end = 14.dp, bottom = 24.dp),
            horizontalArrangement = Arrangement.spacedBy(12.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp),
        ) {
            items(filtered, key = { it.id }) { photo ->
                Card(
                    onClick = { previewPhoto = photo },
                    shape = RoundedCornerShape(16.dp),
                    colors = CardDefaults.cardColors(containerColor = CardWhite),
                    border = BorderStroke(1.dp, BorderSoft),
                    elevation = CardDefaults.cardElevation(defaultElevation = 2.dp),
                    modifier = Modifier.testTag("gallery_item_${photo.id}"),
                ) {
                    Column {
                        Box(
                            modifier = Modifier
                                .fillMaxWidth()
                                .aspectRatio(4f / 3f)
                        ) {
                            BrandImage(
                                drawableRes = photo.imageRes,
                                contentDescription = if (isHindi) photo.titleHi else photo.titleEn,
                                modifier = Modifier.fillMaxSize(),
                                contentScale = ContentScale.Crop,
                            )
                            Surface(
                                shape = RoundedCornerShape(8.dp),
                                color = ForestGreenDark.copy(alpha = 0.85f),
                                modifier = Modifier
                                    .align(Alignment.TopStart)
                                    .padding(8.dp),
                            ) {
                                Text(
                                    text = if (isHindi) photo.categoryLabelHi else photo.categoryLabelEn,
                                    color = GoldenYellow,
                                    style = MaterialTheme.typography.labelSmall,
                                    modifier = Modifier.padding(horizontal = 7.dp, vertical = 3.dp),
                                )
                            }
                        }
                        Column(modifier = Modifier.padding(10.dp)) {
                            Text(
                                text = if (isHindi) photo.titleHi else photo.titleEn,
                                style = MaterialTheme.typography.titleSmall,
                                color = ForestGreenDark,
                                fontWeight = FontWeight.Bold,
                                maxLines = 1,
                                overflow = TextOverflow.Ellipsis,
                            )
                            Spacer(Modifier.height(2.dp))
                            Row(verticalAlignment = Alignment.CenterVertically) {
                                Icon(
                                    imageVector = Icons.Rounded.LocationOn,
                                    contentDescription = null,
                                    tint = EmeraldPrimary,
                                    modifier = Modifier.size(13.dp),
                                )
                                Spacer(Modifier.width(3.dp))
                                Text(
                                    text = photo.location,
                                    style = MaterialTheme.typography.labelSmall,
                                    color = TextSecondary,
                                    maxLines = 1,
                                    overflow = TextOverflow.Ellipsis,
                                )
                            }
                        }
                    }
                }
            }
        }
    }

    previewPhoto?.let { photo ->
        Dialog(
            onDismissRequest = { previewPhoto = null },
            properties = DialogProperties(usePlatformDefaultWidth = false),
        ) {
            Box(
                modifier = Modifier
                    .fillMaxSize()
                    .background(Color.Black.copy(alpha = 0.90f))
                    .clickable { previewPhoto = null }
                    .padding(18.dp),
                contentAlignment = Alignment.Center,
            ) {
                Surface(
                    shape = RoundedCornerShape(22.dp),
                    color = CardWhite,
                    modifier = Modifier
                        .fillMaxWidth()
                        .clickable(enabled = false) { },
                ) {
                    Column {
                        Box(
                            modifier = Modifier
                                .fillMaxWidth()
                                .aspectRatio(4f / 3f)
                        ) {
                            BrandImage(
                                drawableRes = photo.imageRes,
                                contentDescription = if (isHindi) photo.titleHi else photo.titleEn,
                                modifier = Modifier
                                    .fillMaxSize()
                                    .clip(RoundedCornerShape(topStart = 22.dp, topEnd = 22.dp)),
                                contentScale = ContentScale.Crop,
                            )
                            Box(
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .height(72.dp)
                                    .background(
                                        Brush.verticalGradient(
                                            listOf(Color.Black.copy(alpha = 0.6f), Color.Transparent)
                                        )
                                    )
                            )
                            IconButton(
                                onClick = { previewPhoto = null },
                                modifier = Modifier
                                    .align(Alignment.TopEnd)
                                    .padding(6.dp)
                                    .testTag("lightbox_close_button"),
                            ) {
                                Icon(
                                    imageVector = Icons.Rounded.Close,
                                    contentDescription = "Close",
                                    tint = Color.White,
                                )
                            }
                        }
                        Column(
                            modifier = Modifier.padding(16.dp),
                            verticalArrangement = Arrangement.spacedBy(6.dp),
                        ) {
                            Text(
                                text = if (isHindi) photo.titleHi else photo.titleEn,
                                style = MaterialTheme.typography.titleLarge,
                                color = ForestGreenDark,
                                fontWeight = FontWeight.Bold,
                            )
                            Text(
                                text = if (isHindi) photo.captionHi else photo.captionEn,
                                style = MaterialTheme.typography.bodyMedium,
                                color = TextPrimary,
                            )
                            Row(
                                modifier = Modifier.fillMaxWidth(),
                                verticalAlignment = Alignment.CenterVertically,
                                horizontalArrangement = Arrangement.SpaceBetween,
                            ) {
                                Surface(
                                    shape = RoundedCornerShape(10.dp),
                                    color = SoftSageSurface,
                                ) {
                                    Row(
                                        modifier = Modifier.padding(horizontal = 8.dp, vertical = 5.dp),
                                        verticalAlignment = Alignment.CenterVertically,
                                    ) {
                                        Icon(
                                            imageVector = Icons.Rounded.LocationOn,
                                            contentDescription = null,
                                            tint = EmeraldPrimary,
                                            modifier = Modifier.size(14.dp),
                                        )
                                        Spacer(Modifier.width(4.dp))
                                        Text(
                                            text = photo.location,
                                            style = MaterialTheme.typography.labelSmall,
                                            color = ForestGreenDark,
                                        )
                                    }
                                }
                                IconButton(
                                    onClick = {
                                        shareAppText(
                                            context,
                                            "${photo.titleHi} – ${BrandInfo.NAME}\n${photo.captionHi}"
                                        )
                                    },
                                    modifier = Modifier.testTag("lightbox_share_button"),
                                ) {
                                    Icon(
                                        imageVector = Icons.Rounded.Share,
                                        contentDescription = "Share photo",
                                        tint = EmeraldPrimary,
                                    )
                                }
                            }
                        }
                    }
                }
            }
        }
    }
}
