package com.get.semaine.presentation.ui.components

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.DeleteForever
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import com.get.semaine.presentation.ui.theme.ErrorRed
import com.get.semaine.presentation.ui.theme.VioletPrimary

@Composable
fun DeleteConfirmDialog(
    eventTitle: String,
    onConfirm: () -> Unit,
    onDismiss: () -> Unit
) {
    AlertDialog(
        onDismissRequest = onDismiss,
        shape = RoundedCornerShape(24.dp),
        icon = {
            Box(Modifier.size(60.dp).background(ErrorRed.copy(0.12f), CircleShape),
                Alignment.Center) {
                Icon(Icons.Default.DeleteForever, null, tint = ErrorRed,
                    modifier = Modifier.size(30.dp))
            }
        },
        title = { Text("Supprimer ?", fontWeight = FontWeight.ExtraBold,
            style = MaterialTheme.typography.headlineSmall) },
        text = {
            Text("«$eventTitle»\nsera supprimé définitivement.",
                style = MaterialTheme.typography.bodyMedium,
                color = MaterialTheme.colorScheme.onSurfaceVariant,
                textAlign = TextAlign.Center)
        },
        confirmButton = {
            Button(onClick = onConfirm, shape = RoundedCornerShape(12.dp),
                colors = ButtonDefaults.buttonColors(containerColor = ErrorRed)) {
                Text("Supprimer", fontWeight = FontWeight.Bold)
            }
        },
        dismissButton = {
            OutlinedButton(onClick = onDismiss, shape = RoundedCornerShape(12.dp),
                colors = ButtonDefaults.outlinedButtonColors(
                    contentColor = VioletPrimary)) {
                Text("Annuler", fontWeight = FontWeight.SemiBold)
            }
        }
    )
}