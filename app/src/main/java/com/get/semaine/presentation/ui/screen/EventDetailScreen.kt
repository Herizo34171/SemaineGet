package com.get.semaine.presentation.ui.screen

import androidx.compose.foundation.*
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.*
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.*
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.*
import coil.compose.AsyncImage
import com.get.semaine.presentation.ui.components.*
import com.get.semaine.presentation.ui.theme.*
import com.get.semaine.presentation.ui.utils.EventImages
import com.get.semaine.presentation.viewmodel.EventViewModel

@Composable
fun EventDetailScreen(viewModel: EventViewModel, onBack: () -> Unit) {
    val uiState by viewModel.uiState.collectAsState()
    val event = uiState.selectedEvent
        ?: return Box(Modifier.fillMaxSize(), Alignment.Center) {
            CircularProgressIndicator(color = VioletPrimary)
        }

    val dayColor = getDayColor(event.day)
    val imageUrl = EventImages.getImageUrl(event.title, event.day)

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(MaterialTheme.colorScheme.background)
            .verticalScroll(rememberScrollState())
    ) {
        // ── Hero avec grande image ─────────────────────────────────────────
        Box(modifier = Modifier.fillMaxWidth().height(320.dp)) {
            // Grande image de présentation
            AsyncImage(
                model = imageUrl,
                contentDescription = event.title,
                contentScale = ContentScale.Crop,
                modifier = Modifier.fillMaxSize()
            )
            // Gradient overlay sombre
            Box(
                modifier = Modifier.fillMaxSize()
                    .background(
                        Brush.verticalGradient(
                            listOf(
                                Color.Black.copy(0.2f),
                                Color.Black.copy(0.1f),
                                Color.Transparent,
                                Color.Black.copy(0.7f)
                            )
                        )
                    )
            )
            // Bouton retour
            IconButton(
                onClick = { viewModel.clearSelection(); onBack() },
                modifier = Modifier
                    .statusBarsPadding()
                    .padding(8.dp)
                    .size(40.dp)
                    .background(Color.Black.copy(0.3f), RoundedCornerShape(12.dp))
            ) {
                Icon(Icons.AutoMirrored.Filled.ArrowBack, null,
                    tint = Color.White)
            }
            // Contenu bas hero
            Column(
                modifier = Modifier
                    .align(Alignment.BottomStart)
                    .padding(20.dp)
            ) {
                // Badge jour coloré
                Surface(color = dayColor, shape = RoundedCornerShape(8.dp)) {
                    Text(event.day.uppercase(),
                        modifier = Modifier.padding(
                            horizontal = 10.dp, vertical = 4.dp),
                        style = MaterialTheme.typography.labelSmall,
                        color = Color.White,
                        letterSpacing = 2.sp,
                        fontWeight = FontWeight.ExtraBold)
                }
                Spacer(Modifier.height(8.dp))
                Text(event.title,
                    style = MaterialTheme.typography.headlineLarge,
                    color = Color.White,
                    fontWeight = FontWeight.Black)
                Spacer(Modifier.height(10.dp))
                Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                    HeroChip(Icons.Default.Schedule,
                        "${event.startTime} – ${event.endTime}")
                    HeroChip(Icons.Default.LocationOn, event.location)
                }
            }
        }

        // ── Corps ─────────────────────────────────────────────────────────
        Column(modifier = Modifier.padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(14.dp)) {

            // Description
            if (event.description.isNotBlank()) {
                ProSectionCard(Icons.Default.Info,
                    "À propos", iconColor = VioletPrimary) {
                    Text(event.description,
                        style = MaterialTheme.typography.bodyMedium,
                        color = MaterialTheme.colorScheme.onSurfaceVariant,
                        lineHeight = 22.sp)
                }
            }

            // Carte
            ProSectionCard(Icons.Default.Map,
                "Itinéraire", iconColor = StatGreen) {
                MapPlaceholder(location = event.location, accentColor = dayColor)
            }

            // Participants
            ProSectionCard(Icons.Default.People, "Intervenants",
                iconColor = Gold,
                badge = if (event.participants.isNotEmpty())
                    event.participants.size.toString() else null) {
                if (event.participants.isEmpty()) {
                    Box(Modifier.fillMaxWidth().padding(16.dp),
                        Alignment.Center) {
                        Column(horizontalAlignment = Alignment.CenterHorizontally) {
                            Text("👤", fontSize = 32.sp)
                            Spacer(Modifier.height(8.dp))
                            Text("Aucun intervenant",
                                color = MaterialTheme.colorScheme.onSurfaceVariant,
                                style = MaterialTheme.typography.bodyMedium)
                        }
                    }
                } else {
                    event.participants.forEachIndexed { i, p ->
                        ParticipantItem(participant = p, accentColor = dayColor)
                        if (i < event.participants.size - 1)
                            HorizontalDivider(
                                Modifier.padding(vertical = 8.dp),
                                color = MaterialTheme.colorScheme.outline.copy(0.4f))
                    }
                }
            }
            Spacer(Modifier.height(16.dp))
        }
    }
}

@Composable
private fun HeroChip(
    icon: androidx.compose.ui.graphics.vector.ImageVector,
    text: String
) {
    Surface(color = Color.White.copy(0.2f), shape = RoundedCornerShape(20.dp)) {
        Row(Modifier.padding(horizontal = 10.dp, vertical = 5.dp),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.spacedBy(4.dp)) {
            Icon(icon, null, tint = Color.White, modifier = Modifier.size(11.dp))
            Text(text, style = MaterialTheme.typography.bodySmall,
                color = Color.White)
        }
    }
}

@Composable
fun ProSectionCard(
    icon: androidx.compose.ui.graphics.vector.ImageVector,
    title: String,
    iconColor: Color,
    badge: String? = null,
    content: @Composable ColumnScope.() -> Unit
) {
    Card(shape = RoundedCornerShape(18.dp),
        colors = CardDefaults.cardColors(
            containerColor = MaterialTheme.colorScheme.surface),
        elevation = CardDefaults.cardElevation(2.dp),
        modifier = Modifier.fillMaxWidth()) {
        Column(Modifier.padding(16.dp)) {
            Row(Modifier.fillMaxWidth(),
                Arrangement.SpaceBetween, Alignment.CenterVertically) {
                Row(verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy(10.dp)) {
                    Box(Modifier.size(34.dp)
                        .background(iconColor.copy(0.12f),
                            RoundedCornerShape(10.dp)),
                        Alignment.Center) {
                        Icon(icon, null, tint = iconColor,
                            modifier = Modifier.size(16.dp))
                    }
                    Text(title, style = MaterialTheme.typography.titleMedium,
                        fontWeight = FontWeight.Bold,
                        color = MaterialTheme.colorScheme.onSurface)
                }
                badge?.let {
                    Surface(color = iconColor.copy(0.1f),
                        shape = RoundedCornerShape(20.dp)) {
                        Text(it, Modifier.padding(horizontal = 10.dp, vertical = 3.dp),
                            style = MaterialTheme.typography.labelMedium,
                            color = iconColor, fontWeight = FontWeight.Bold)
                    }
                }
            }
            Spacer(Modifier.height(12.dp))
            content()
        }
    }
}