package com.get.semaine.presentation.ui.screen

import androidx.compose.animation.*
import androidx.compose.animation.core.*
import androidx.compose.foundation.*
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.*
import androidx.compose.foundation.shape.*
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.*
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.*
import androidx.compose.ui.draw.*
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.*
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.*
import coil.compose.AsyncImage
import com.get.semaine.data.model.Event
import com.get.semaine.presentation.ui.components.*
import com.get.semaine.presentation.ui.theme.*
import com.get.semaine.presentation.ui.utils.EventImages
import com.get.semaine.presentation.viewmodel.EventViewModel

@Composable
fun HomeScreen(
    viewModel: EventViewModel,
    isDark: Boolean,
    onToggleTheme: () -> Unit,
    onEventClick: (Event) -> Unit,
    onLoginClick: () -> Unit
) {
    val uiState by viewModel.uiState.collectAsState()
    val eventsByDay by viewModel.eventsByDay.collectAsState()
    val listState = rememberLazyListState()

    Scaffold(
        containerColor = MaterialTheme.colorScheme.background,
        bottomBar = {
            GETBottomBar(
                isAdmin = uiState.isAdmin,
                isDark = isDark,
                onToggleTheme = onToggleTheme,
                onLoginClick = onLoginClick,
                onLogout = { viewModel.logout() }
            )
        },
        floatingActionButton = {
            AnimatedVisibility(
                visible = uiState.isAdmin,
                enter = scaleIn(spring(Spring.DampingRatioMediumBouncy)) + fadeIn(),
                exit = scaleOut() + fadeOut()
            ) {
                FloatingActionButton(
                    onClick = { viewModel.showAddDialog() },
                    containerColor = VioletPrimary,
                    contentColor = Color.White,
                    shape = CircleShape,
                    modifier = Modifier.size(56.dp),
                    elevation = FloatingActionButtonDefaults.elevation(8.dp)
                ) {
                    Icon(Icons.Default.Add, null, modifier = Modifier.size(26.dp))
                }
            }
        },
        floatingActionButtonPosition = FabPosition.Center
    ) { padding ->
        LazyColumn(
            state = listState,
            modifier = Modifier.fillMaxSize().padding(padding),
            contentPadding = PaddingValues(bottom = 32.dp)
        ) {
            // Hero header
            item {
                GETHeroHeader(
                    totalEvents = uiState.events.size,
                    isAdmin = uiState.isAdmin,
                    isDark = isDark,
                    onToggleTheme = onToggleTheme
                )
            }

            // Stats
            item {
                StatsRow(
                    events = uiState.events,
                    modifier = Modifier.padding(horizontal = 16.dp)
                )
                Spacer(Modifier.height(24.dp))
            }

            // Section "En vedette" — cards horizontales avec images
            if (uiState.events.isNotEmpty()) {
                item {
                    FeaturedEventsRow(
                        events = uiState.events.take(3),
                        onEventClick = onEventClick
                    )
                    Spacer(Modifier.height(24.dp))
                }
            }

            // Titre Programme
            item {
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(horizontal = 16.dp),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Text("Programme",
                        style = MaterialTheme.typography.headlineSmall,
                        fontWeight = FontWeight.ExtraBold,
                        color = MaterialTheme.colorScheme.onBackground)
                    Surface(
                        color = VioletPrimary.copy(0.1f),
                        shape = RoundedCornerShape(20.dp)
                    ) {
                        Text("${uiState.events.size} events",
                            modifier = Modifier.padding(
                                horizontal = 12.dp, vertical = 4.dp),
                            style = MaterialTheme.typography.labelMedium,
                            color = VioletPrimary,
                            fontWeight = FontWeight.Bold)
                    }
                }
                Spacer(Modifier.height(12.dp))
            }

            // Événements par jour
            eventsByDay.forEach { (day, events) ->
                item(key = "hdr_$day") {
                    DayHeaderPro(day = day, eventCount = events.size)
                }
                items(events, key = { it.id }) { event ->
                    EventCardPro(
                        event = event,
                        isAdmin = uiState.isAdmin,
                        dayColor = getDayColor(event.day),
                        onClick = { onEventClick(event) },
                        onEdit = { viewModel.showEditDialog(event) },
                        onDelete = { viewModel.showDeleteDialog(event) },
                        modifier = Modifier.padding(horizontal = 16.dp)
                    )
                    Spacer(Modifier.height(12.dp))
                }
                item(key = "sp_$day") { Spacer(Modifier.height(4.dp)) }
            }
        }
    }

    // Dialogs
    if (uiState.showAddDialog)
        EventFormDialog("Nouvel Événement",
            onDismiss = { viewModel.hideAddDialog() },
            onConfirm = { t, d, st, et, l, desc ->
                viewModel.addEvent(t, d, st, et, l, desc) })

    if (uiState.showEditDialog && uiState.eventToEdit != null)
        EventFormDialog("Modifier l'Événement", event = uiState.eventToEdit,
            onDismiss = { viewModel.hideEditDialog() },
            onConfirm = { t, d, st, et, l, desc ->
                viewModel.updateEvent(uiState.eventToEdit!!.id, t, d, st, et, l, desc,
                    uiState.eventToEdit!!.participants) })

    if (uiState.showDeleteDialog && uiState.eventToDelete != null)
        DeleteConfirmDialog(uiState.eventToDelete!!.title,
            onConfirm = { viewModel.deleteEvent() },
            onDismiss = { viewModel.hideDeleteDialog() })
}

// ── Hero Header avec toggle thème en haut droite ───────────────────────────
@Composable
fun GETHeroHeader(
    totalEvents: Int,
    isAdmin: Boolean,
    isDark: Boolean,
    onToggleTheme: () -> Unit
) {
    Box(modifier = Modifier.fillMaxWidth().height(250.dp)) {
        // Fond dégradé violet
        Box(
            modifier = Modifier.fillMaxSize().background(
                Brush.linearGradient(
                    listOf(VioletDeep, VioletPrimary, VioletLight),
                    Offset.Zero,
                    Offset(Float.POSITIVE_INFINITY, Float.POSITIVE_INFINITY)
                )
            )
        )
        // Blobs décoratifs
        Box(Modifier.size(220.dp).align(Alignment.TopEnd)
            .offset(70.dp, (-70).dp)
            .background(Color.White.copy(0.06f), CircleShape))
        Box(Modifier.size(140.dp).align(Alignment.BottomStart)
            .offset((-55).dp, 55.dp)
            .background(VioletDeep.copy(0.5f), CircleShape))
        Box(Modifier.size(90.dp).align(Alignment.TopEnd)
            .offset(12.dp, 12.dp)
            .background(VioletDeep.copy(0.55f), CircleShape))

        Column(
            modifier = Modifier
                .fillMaxSize()
                .statusBarsPadding()
                .padding(horizontal = 20.dp, vertical = 16.dp)
        ) {
            // ── Ligne top : titre + toggle thème ──────────────────────────
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.Top
            ) {
                Column {
                    Text("Bonjour 👋",
                        style = MaterialTheme.typography.bodyMedium,
                        color = Color.White.copy(0.75f))
                    Spacer(Modifier.height(2.dp))
                    Row(verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                        Text("Semaine GET",
                            style = MaterialTheme.typography.displayMedium,
                            fontWeight = FontWeight.Black,
                            color = Color.White)
                        if (isAdmin)
                            Surface(color = Color.White.copy(0.2f),
                                shape = RoundedCornerShape(8.dp)) {
                                Text("ADMIN",
                                    modifier = Modifier.padding(
                                        horizontal = 8.dp, vertical = 3.dp),
                                    style = MaterialTheme.typography.labelSmall,
                                    color = Color.White,
                                    fontWeight = FontWeight.ExtraBold,
                                    letterSpacing = 2.sp)
                            }
                    }
                }

                // Toggle thème — haut droite bien visible
                Column(horizontalAlignment = Alignment.CenterHorizontally,
                    verticalArrangement = Arrangement.spacedBy(6.dp)) {
                    // Compteur events
                    Box(
                        modifier = Modifier.size(64.dp)
                            .background(Color.White.copy(0.15f),
                                RoundedCornerShape(18.dp)),
                        contentAlignment = Alignment.Center
                    ) {
                        Column(horizontalAlignment = Alignment.CenterHorizontally) {
                            Text("$totalEvents",
                                style = MaterialTheme.typography.headlineLarge,
                                fontWeight = FontWeight.Black,
                                color = Color.White)
                            Text("events",
                                style = MaterialTheme.typography.labelSmall,
                                color = Color.White.copy(0.7f))
                        }
                    }
                    // Toggle dark/light — bien visible
                    Surface(
                        onClick = onToggleTheme,
                        color = if (isDark)
                            Gold.copy(alpha = 0.25f)
                        else
                            Color.White.copy(alpha = 0.2f),
                        shape = RoundedCornerShape(12.dp),
                        modifier = Modifier.size(width = 64.dp, height = 32.dp)
                    ) {
                        Row(
                            modifier = Modifier.fillMaxSize()
                                .padding(horizontal = 6.dp),
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.SpaceBetween
                        ) {
                            Icon(
                                if (isDark) Icons.Default.LightMode
                                else Icons.Default.DarkMode,
                                null,
                                tint = if (isDark) Gold else Color.White,
                                modifier = Modifier.size(14.dp)
                            )
                            Text(
                                if (isDark) "☀️" else "🌙",
                                fontSize = 12.sp
                            )
                        }
                    }
                }
            }

            Spacer(Modifier.height(18.dp))

            // Barre jours de la semaine
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween
            ) {
                listOf("Lundi","Mardi","Mercredi","Jeudi","Vendredi")
                    .zip(listOf("L","M","M","J","V"))
                    .forEachIndexed { i, (fullDay, short) ->
                        val color = getDayColor(fullDay)
                        Column(horizontalAlignment = Alignment.CenterHorizontally) {
                            Text(short,
                                style = MaterialTheme.typography.labelSmall,
                                color = Color.White.copy(0.6f))
                            Spacer(Modifier.height(4.dp))
                            Box(
                                modifier = Modifier.size(36.dp)
                                    .background(
                                        color.copy(0.28f),
                                        RoundedCornerShape(12.dp)
                                    ),
                                contentAlignment = Alignment.Center
                            ) {
                                Text(getDayEmoji(fullDay), fontSize = 16.sp)
                            }
                        }
                    }
            }
        }
    }
}

// ── Section En vedette — cards horizontales avec images ────────────────────
@Composable
fun FeaturedEventsRow(
    events: List<Event>,
    onEventClick: (Event) -> Unit
) {
    Column {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 16.dp),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        ) {
            Text("En vedette ✨",
                style = MaterialTheme.typography.titleLarge,
                fontWeight = FontWeight.ExtraBold,
                color = MaterialTheme.colorScheme.onBackground)
            Text("Voir tout",
                style = MaterialTheme.typography.labelLarge,
                color = VioletPrimary,
                fontWeight = FontWeight.SemiBold)
        }
        Spacer(Modifier.height(12.dp))
        LazyRow(
            contentPadding = PaddingValues(horizontal = 16.dp),
            horizontalArrangement = Arrangement.spacedBy(14.dp)
        ) {
            items(events) { event ->
                FeaturedCard(event = event, onClick = { onEventClick(event) })
            }
        }
    }
}

// ── Card vedette avec grande image (style maquette) ────────────────────────
@Composable
fun FeaturedCard(event: Event, onClick: () -> Unit) {
    val cardColor = EventImages.getCardColor(event.day)
    val imageUrl = EventImages.getImageUrl(event.title, event.day)
    val dayColor = getDayColor(event.day)

    Card(
        onClick = onClick,
        modifier = Modifier.size(width = 160.dp, height = 200.dp),
        shape = RoundedCornerShape(20.dp),
        colors = CardDefaults.cardColors(containerColor = cardColor),
        elevation = CardDefaults.cardElevation(4.dp)
    ) {
        Box(modifier = Modifier.fillMaxSize()) {
            // Image en haut
            AsyncImage(
                model = imageUrl,
                contentDescription = event.title,
                contentScale = ContentScale.Crop,
                modifier = Modifier
                    .fillMaxWidth()
                    .height(110.dp)
                    .clip(RoundedCornerShape(topStart = 20.dp, topEnd = 20.dp))
            )
            // Gradient overlay sur l'image
            Box(
                modifier = Modifier
        .fillMaxWidth()
        .height(110.dp)
        .background(
            Brush.verticalGradient(
                colors = listOf(
                    Color.White.copy(alpha = 0.06f),
                    Color.Transparent
                )
            )
        )
            )
            // Badge jour
            Surface(
                modifier = Modifier
                    .padding(10.dp)
                    .align(Alignment.TopStart),
                color = dayColor,
                shape = RoundedCornerShape(8.dp)
            ) {
                Text(event.day.take(3).uppercase(),
                    modifier = Modifier.padding(horizontal = 8.dp, vertical = 3.dp),
                    style = MaterialTheme.typography.labelSmall,
                    color = Color.White,
                    fontWeight = FontWeight.ExtraBold)
            }
            // Texte en bas
            Column(
                modifier = Modifier
                    .align(Alignment.BottomStart)
                    .padding(12.dp)
            ) {
                Text(event.title,
                    style = MaterialTheme.typography.titleSmall,
                    fontWeight = FontWeight.Bold,
                    color = LightTextPrimary,
                    maxLines = 2)
                Spacer(Modifier.height(4.dp))
                Row(verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy(3.dp)) {
                    Icon(Icons.Default.Schedule, null,
                        modifier = Modifier.size(10.dp),
                        tint = LightTextSecondary)
                    Text("${event.startTime}–${event.endTime}",
                        style = MaterialTheme.typography.labelSmall,
                        color = LightTextSecondary)
                }
            }
        }
    }
}

// ── Stats Row ──────────────────────────────────────────────────────────────
@Composable
fun StatsRow(events: List<Event>, modifier: Modifier = Modifier) {
    val days = listOf("Lundi","Mardi","Mercredi","Jeudi","Vendredi")
    val stats = listOf(
        Triple(VioletPrimary, "${events.size}", "Total"),
        Triple(StatGreen,
            "${days.count { d -> events.any { it.day == d } }}", "Jours"),
        Triple(StatOrange,
            "${events.map { it.location }.distinct().size}", "Lieux"),
        Triple(StatBlue,
            "${events.count { it.day == "Vendredi" }}", "Vendredi")
    )
    Row(
        modifier = modifier.fillMaxWidth().padding(top = 16.dp),
        horizontalArrangement = Arrangement.spacedBy(10.dp)
    ) {
        stats.forEach { (color, value, label) ->
            Card(
                modifier = Modifier.weight(1f),
                shape = RoundedCornerShape(16.dp),
                colors = CardDefaults.cardColors(containerColor = color),
                elevation = CardDefaults.cardElevation(4.dp)
            ) {
                Column(
                    modifier = Modifier.padding(10.dp),
                    horizontalAlignment = Alignment.CenterHorizontally
                ) {
                    Text(value,
                        style = MaterialTheme.typography.headlineMedium,
                        fontWeight = FontWeight.Black,
                        color = Color.White)
                    Text(label,
                        style = MaterialTheme.typography.labelSmall,
                        color = Color.White.copy(0.85f))
                }
            }
        }
    }
}

// ── Day Header avec compteur ───────────────────────────────────────────────
@Composable
fun DayHeaderPro(day: String, eventCount: Int = 0) {
    val color = getDayColor(day)
    Row(
        verticalAlignment = Alignment.CenterVertically,
        modifier = Modifier.padding(horizontal = 16.dp, vertical = 8.dp)
    ) {
        Box(
            modifier = Modifier.size(36.dp)
                .background(color.copy(0.15f), RoundedCornerShape(10.dp)),
            contentAlignment = Alignment.Center
        ) { Text(getDayEmoji(day), fontSize = 16.sp) }
        Spacer(Modifier.width(10.dp))
        Text(day,
            style = MaterialTheme.typography.titleLarge,
            color = color, fontWeight = FontWeight.ExtraBold)
        Spacer(Modifier.width(8.dp))
        Surface(color = color.copy(0.12f), shape = RoundedCornerShape(20.dp)) {
            Text("$eventCount",
                modifier = Modifier.padding(horizontal = 8.dp, vertical = 2.dp),
                style = MaterialTheme.typography.labelSmall,
                color = color, fontWeight = FontWeight.Bold)
        }
        Spacer(Modifier.width(8.dp))
        Box(Modifier.weight(1f).height(1.5.dp)
            .background(Brush.horizontalGradient(
                listOf(color.copy(0.3f), Color.Transparent))))
    }
}

// ── Bottom Bar ─────────────────────────────────────────────────────────────
@Composable
fun GETBottomBar(
    isAdmin: Boolean,
    isDark: Boolean,
    onToggleTheme: () -> Unit,
    onLoginClick: () -> Unit,
    onLogout: () -> Unit
) {
    Surface(
        color = MaterialTheme.colorScheme.surface,
        shadowElevation = 16.dp,
        shape = RoundedCornerShape(topStart = 28.dp, topEnd = 28.dp)
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .navigationBarsPadding()
                .height(70.dp)
                .padding(horizontal = 28.dp),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        ) {
            // Accueil actif
            Column(horizontalAlignment = Alignment.CenterHorizontally) {
                Box(
                    modifier = Modifier.size(40.dp)
                        .background(VioletPrimary.copy(0.12f),
                            RoundedCornerShape(12.dp)),
                    contentAlignment = Alignment.Center
                ) {
                    Icon(Icons.Default.GridView, null,
                        tint = VioletPrimary,
                        modifier = Modifier.size(20.dp))
                }
                Spacer(Modifier.height(2.dp))
                Box(Modifier.size(4.dp)
                    .background(VioletPrimary, CircleShape))
            }

            // Calendrier
            Box(
                modifier = Modifier.size(40.dp),
                contentAlignment = Alignment.Center
            ) {
                Icon(Icons.Default.CalendarMonth, null,
                    tint = MaterialTheme.colorScheme.onSurfaceVariant.copy(0.5f),
                    modifier = Modifier.size(20.dp))
            }

            // Espace FAB
            Spacer(Modifier.size(56.dp))

            // Login/Logout
            if (isAdmin) {
                Box(
                    modifier = Modifier.size(40.dp)
                        .background(ErrorRed.copy(0.1f), RoundedCornerShape(12.dp)),
                    contentAlignment = Alignment.Center
                ) {
                    IconButton(onClick = onLogout,
                        modifier = Modifier.size(40.dp)) {
                        Icon(Icons.AutoMirrored.Filled.Logout, null,
                            tint = ErrorRed, modifier = Modifier.size(18.dp))
                    }
                }
            } else {
                Box(
                    modifier = Modifier.size(40.dp)
                        .background(VioletPrimary.copy(0.1f),
                            RoundedCornerShape(12.dp)),
                    contentAlignment = Alignment.Center
                ) {
                    IconButton(onClick = onLoginClick,
                        modifier = Modifier.size(40.dp)) {
                        Icon(Icons.AutoMirrored.Filled.Login, null,
                            tint = VioletPrimary,
                            modifier = Modifier.size(18.dp))
                    }
                }
            }

            // Profil / paramètres
            Box(
                modifier = Modifier.size(40.dp)
                    .background(MaterialTheme.colorScheme.surfaceVariant,
                        RoundedCornerShape(12.dp)),
                contentAlignment = Alignment.Center
            ) {
                Icon(Icons.Default.Person, null,
                    tint = MaterialTheme.colorScheme.onSurfaceVariant,
                    modifier = Modifier.size(20.dp))
            }
        }
    }
}

// ── Helpers ────────────────────────────────────────────────────────────────
fun getDayColor(day: String): Color = when (day) {
    "Lundi" -> DayMon; "Mardi" -> DayTue; "Mercredi" -> DayWed
    "Jeudi" -> DayThu; "Vendredi" -> DayFri; else -> VioletPrimary
}
fun getDayEmoji(day: String): String = when (day) {
    "Lundi" -> "🚀"; "Mardi" -> "💡"; "Mercredi" -> "⚡"
    "Jeudi" -> "🎯"; "Vendredi" -> "🏆"; else -> "📅"
}