package com.get.semaine.presentation.ui.components

import androidx.compose.foundation.ExperimentalFoundationApi
import androidx.compose.foundation.background
import androidx.compose.foundation.combinedClickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import coil.compose.AsyncImage
import com.get.semaine.data.model.Event
import com.get.semaine.presentation.ui.screen.getDayColor
import com.get.semaine.presentation.ui.screen.getDayEmoji
import com.get.semaine.presentation.ui.theme.*
import com.get.semaine.presentation.ui.utils.EventImages

@OptIn(ExperimentalFoundationApi::class)
@Composable
fun EventCardPro(
    event: Event,
    isAdmin: Boolean,
    dayColor: Color,
    onClick: () -> Unit,
    onEdit: () -> Unit,
    onDelete: () -> Unit,
    modifier: Modifier = Modifier
) {
    var showMenu by remember { mutableStateOf(false) }
    val imageUrl = EventImages.getImageUrl(event.title, event.day)
    val cardBgColor = EventImages.getCardColor(event.day)

    Card(
        modifier = modifier.fillMaxWidth()
            .combinedClickable(
                onClick = onClick,
                onLongClick = { if (isAdmin) showMenu = true }
            ),
        shape = RoundedCornerShape(20.dp),
        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
        elevation = CardDefaults.cardElevation(3.dp)
    ) {
        Column {
            // ── Image de couverture ──────────────────────────────────────
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .height(140.dp)
            ) {
                AsyncImage(
                    model = imageUrl,
                    contentDescription = event.title,
                    contentScale = ContentScale.Crop,
                    modifier = Modifier
                        .fillMaxSize()
                        .clip(RoundedCornerShape(topStart = 20.dp, topEnd = 20.dp))
                )
                // Gradient overlay bas
                Box(
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(80.dp)
                        .align(Alignment.BottomCenter)
                        .background(
                            Brush.verticalGradient(
                                listOf(Color.Transparent,
                                    MaterialTheme.colorScheme.surface)
                            )
                        )
                )
                // Badge jour en haut à gauche
                Surface(
                    modifier = Modifier.padding(10.dp).align(Alignment.TopStart),
                    color = dayColor,
                    shape = RoundedCornerShape(8.dp)
                ) {
                    Text(event.day.take(3).uppercase(),
                        modifier = Modifier.padding(
                            horizontal = 8.dp, vertical = 3.dp),
                        style = MaterialTheme.typography.labelSmall,
                        color = Color.White,
                        fontWeight = FontWeight.ExtraBold)
                }
                // Menu admin en haut à droite
                if (isAdmin) {
                    Box(modifier = Modifier.align(Alignment.TopEnd)) {
                        Surface(
                            modifier = Modifier.padding(8.dp),
                            color = Color.Black.copy(0.35f),
                            shape = RoundedCornerShape(8.dp),
                            onClick = { showMenu = true }
                        ) {
                            Icon(Icons.Default.MoreVert, null,
                                tint = Color.White,
                                modifier = Modifier.padding(4.dp).size(16.dp))
                        }
                        DropdownMenu(showMenu, { showMenu = false }) {
                            DropdownMenuItem(
                                text = { Text("Modifier",
                                    fontWeight = FontWeight.Medium) },
                                onClick = { showMenu = false; onEdit() },
                                leadingIcon = {
                                    Icon(Icons.Default.Edit, null,
                                        modifier = Modifier.size(16.dp),
                                        tint = VioletPrimary)
                                }
                            )
                            HorizontalDivider()
                            DropdownMenuItem(
                                text = { Text("Supprimer",
                                    color = ErrorRed,
                                    fontWeight = FontWeight.Medium) },
                                onClick = { showMenu = false; onDelete() },
                                leadingIcon = {
                                    Icon(Icons.Default.Delete, null,
                                        modifier = Modifier.size(16.dp),
                                        tint = ErrorRed)
                                }
                            )
                        }
                    }
                }
            }

            // ── Contenu texte ────────────────────────────────────────────
            Column(modifier = Modifier.padding(
                start = 14.dp, end = 14.dp,
                top = 4.dp, bottom = 14.dp)) {
                Text(event.title,
                    style = MaterialTheme.typography.titleMedium,
                    fontWeight = FontWeight.ExtraBold,
                    color = MaterialTheme.colorScheme.onSurface,
                    maxLines = 2)
                Spacer(Modifier.height(8.dp))
                Row(
                    horizontalArrangement = Arrangement.spacedBy(8.dp),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    // Chip horaire
                    Surface(color = dayColor.copy(0.1f),
                        shape = RoundedCornerShape(8.dp)) {
                        Row(Modifier.padding(horizontal = 8.dp, vertical = 5.dp),
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.spacedBy(4.dp)) {
                            Icon(Icons.Default.Schedule, null,
                                modifier = Modifier.size(11.dp),
                                tint = dayColor)
                            Text("${event.startTime} – ${event.endTime}",
                                style = MaterialTheme.typography.labelSmall,
                                color = dayColor,
                                fontWeight = FontWeight.SemiBold)
                        }
                    }
                    // Chip lieu
                    Surface(color = MaterialTheme.colorScheme.surfaceVariant,
                        shape = RoundedCornerShape(8.dp)) {
                        Row(Modifier.padding(horizontal = 8.dp, vertical = 5.dp),
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.spacedBy(4.dp)) {
                            Icon(Icons.Default.LocationOn, null,
                                modifier = Modifier.size(11.dp),
                                tint = MaterialTheme.colorScheme.onSurfaceVariant)
                            Text(event.location,
                                style = MaterialTheme.typography.labelSmall,
                                color = MaterialTheme.colorScheme.onSurfaceVariant,
                                maxLines = 1)
                        }
                    }
                    Spacer(Modifier.weight(1f))
                    // Flèche
                    Box(
                        modifier = Modifier.size(28.dp)
                            .background(dayColor.copy(0.1f),
                                RoundedCornerShape(8.dp)),
                        contentAlignment = Alignment.Center
                    ) {
                        Icon(Icons.Default.ArrowForward, null,
                            tint = dayColor,
                            modifier = Modifier.size(14.dp))
                    }
                }
            }
        }
    }
}

// Alias de compatibilité
@OptIn(ExperimentalFoundationApi::class)
@Composable
fun EventCard(event: Event, isAdmin: Boolean,
    onClick: () -> Unit, onEdit: () -> Unit, onDelete: () -> Unit) {
    EventCardPro(event, isAdmin, getDayColor(event.day), onClick, onEdit, onDelete)
}

@OptIn(ExperimentalFoundationApi::class)
@Composable
fun EventCardModern(event: Event, isAdmin: Boolean, dayColor: Color,
    onClick: () -> Unit, onEdit: () -> Unit, onDelete: () -> Unit) {
    EventCardPro(event, isAdmin, dayColor, onClick, onEdit, onDelete)
}