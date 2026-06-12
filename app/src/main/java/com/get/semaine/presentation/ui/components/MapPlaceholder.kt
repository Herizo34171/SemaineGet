package com.get.semaine.presentation.ui.components

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.get.semaine.presentation.ui.theme.*

@Composable
fun MapPlaceholder(
    location: String,
    accentColor: Color = VioletPrimary
) {
    Box(
        modifier = Modifier
            .fillMaxWidth()
            .height(160.dp)
            .clip(RoundedCornerShape(14.dp))
            .background(
                Brush.linearGradient(
                    listOf(Color(0xFFE8E4FF), Color(0xFFD4CFFF))
                )
            )
    ) {
        // Grille simulée
        Column(modifier = Modifier.fillMaxSize()) {
            repeat(4) {
                Row(modifier = Modifier.weight(1f).fillMaxWidth()) {
                    repeat(6) {
                        Box(
                            modifier = Modifier.weight(1f).fillMaxHeight()
                                .padding(0.5.dp)
                                .background(Color.White.copy(alpha = 0.5f))
                        )
                    }
                }
            }
        }
        // Route simulée
        Box(
            modifier = Modifier.fillMaxWidth(0.6f).height(3.dp)
                .align(Alignment.Center)
                .background(accentColor.copy(0.3f), RoundedCornerShape(2.dp))
        )
        // Pin central
        Column(
            modifier = Modifier.align(Alignment.Center),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Surface(
                color = accentColor,
                shape = RoundedCornerShape(12.dp),
                shadowElevation = 8.dp
            ) {
                Row(
                    modifier = Modifier.padding(horizontal = 14.dp, vertical = 8.dp),
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy(6.dp)
                ) {
                    Icon(Icons.Default.LocationOn, null,
                        tint = Color.White, modifier = Modifier.size(16.dp))
                    Text(location, color = Color.White,
                        style = MaterialTheme.typography.labelLarge,
                        fontWeight = FontWeight.Bold)
                }
            }
            Box(
                modifier = Modifier.size(width = 12.dp, height = 6.dp)
                    .background(accentColor,
                        RoundedCornerShape(bottomStart = 6.dp, bottomEnd = 6.dp))
            )
        }
        // Bouton Maps
        Surface(
            modifier = Modifier.align(Alignment.BottomEnd).padding(8.dp),
            color = Color.White,
            shape = RoundedCornerShape(8.dp),
            shadowElevation = 4.dp
        ) {
            Row(
                modifier = Modifier.padding(horizontal = 8.dp, vertical = 4.dp),
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.spacedBy(4.dp)
            ) {
                Icon(Icons.Default.OpenInNew, null,
                    tint = accentColor, modifier = Modifier.size(12.dp))
                Text("Maps", style = MaterialTheme.typography.labelSmall,
                    color = accentColor, fontWeight = FontWeight.SemiBold)
            }
        }
    }
}