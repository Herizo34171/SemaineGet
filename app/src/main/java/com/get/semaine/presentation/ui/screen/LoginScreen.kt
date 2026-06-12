package com.get.semaine.presentation.ui.screen

import androidx.compose.animation.AnimatedVisibility
import androidx.compose.animation.fadeIn
import androidx.compose.animation.fadeOut
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.*
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.get.semaine.presentation.ui.theme.*
import com.get.semaine.presentation.viewmodel.EventViewModel

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun LoginScreen(
    viewModel: EventViewModel,
    onLoginSuccess: () -> Unit,
    onBack: () -> Unit
) {
    var username by remember { mutableStateOf("") }
    var password by remember { mutableStateOf("") }
    var passwordVisible by remember { mutableStateOf(false) }
    var loginError by remember { mutableStateOf(false) }

    Box(Modifier.fillMaxSize().background(MaterialTheme.colorScheme.background)) {
        // Fond violet haut
        Box(
            Modifier.fillMaxWidth().height(320.dp)
                .background(Brush.linearGradient(
                    listOf(VioletDeep, VioletPrimary),
                    Offset.Zero,
                    Offset(Float.POSITIVE_INFINITY, Float.POSITIVE_INFINITY)))
        ) {
            Box(Modifier.size(200.dp).align(Alignment.TopEnd)
                .offset(60.dp, (-60).dp)
                .background(Color.White.copy(0.06f), CircleShape))
            Box(Modifier.size(120.dp).align(Alignment.BottomStart)
                .offset((-40).dp)
                .background(VioletDeep.copy(0.5f), CircleShape))
        }

        Column(
            Modifier.fillMaxSize().verticalScroll(rememberScrollState()),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            // Back
            Row(Modifier.fillMaxWidth().statusBarsPadding().padding(8.dp)) {
                IconButton(onClick = onBack,
                    modifier = Modifier.size(40.dp)
                        .background(Color.White.copy(0.15f), RoundedCornerShape(12.dp))) {
                    Icon(Icons.AutoMirrored.Filled.ArrowBack, null, tint = Color.White)
                }
            }
            Spacer(Modifier.height(12.dp))

            // Avatar
            Box(Modifier.size(72.dp).background(Color.White.copy(0.18f), CircleShape),
                Alignment.Center) {
                Icon(Icons.Default.AdminPanelSettings, null,
                    modifier = Modifier.size(40.dp), tint = Color.White)
            }
            Spacer(Modifier.height(10.dp))
            Text("Espace Admin", style = MaterialTheme.typography.headlineLarge,
                fontWeight = FontWeight.Black, color = Color.White)
            Text("Semaine GET • Gestion des événements",
                style = MaterialTheme.typography.bodySmall,
                color = Color.White.copy(0.6f))

            Spacer(Modifier.height(32.dp))

            // Formulaire card
            Card(Modifier.fillMaxWidth().padding(horizontal = 20.dp),
                shape = RoundedCornerShape(24.dp),
                colors = CardDefaults.cardColors(
                    containerColor = MaterialTheme.colorScheme.surface),
                elevation = CardDefaults.cardElevation(20.dp)) {
                Column(Modifier.padding(26.dp)) {
                    Text("Connexion", style = MaterialTheme.typography.headlineMedium,
                        fontWeight = FontWeight.ExtraBold,
                        color = MaterialTheme.colorScheme.onSurface)
                    Text("Identifiez-vous pour accéder au tableau de bord",
                        style = MaterialTheme.typography.bodySmall,
                        color = MaterialTheme.colorScheme.onSurfaceVariant)
                    Spacer(Modifier.height(24.dp))

                    // Username
                    Text("Identifiant", style = MaterialTheme.typography.labelLarge,
                        fontWeight = FontWeight.SemiBold,
                        color = MaterialTheme.colorScheme.onSurface)
                    Spacer(Modifier.height(6.dp))
                    OutlinedTextField(
                        value = username,
                        onValueChange = { username = it; loginError = false },
                        placeholder = { Text("ex: admin",
                            color = MaterialTheme.colorScheme.onSurfaceVariant.copy(0.4f)) },
                        leadingIcon = {
                            Icon(Icons.Default.Person, null,
                                tint = if (username.isNotEmpty()) VioletPrimary
                                else MaterialTheme.colorScheme.onSurfaceVariant,
                                modifier = Modifier.size(20.dp))
                        },
                        singleLine = true, isError = loginError,
                        shape = RoundedCornerShape(14.dp),
                        colors = OutlinedTextFieldDefaults.colors(
                            focusedBorderColor = VioletPrimary,
                            unfocusedBorderColor = MaterialTheme.colorScheme.outline),
                        modifier = Modifier.fillMaxWidth()
                    )
                    Spacer(Modifier.height(14.dp))

                    // Password
                    Text("Mot de passe", style = MaterialTheme.typography.labelLarge,
                        fontWeight = FontWeight.SemiBold,
                        color = MaterialTheme.colorScheme.onSurface)
                    Spacer(Modifier.height(6.dp))
                    OutlinedTextField(
                        value = password,
                        onValueChange = { password = it; loginError = false },
                        placeholder = { Text("••••••••",
                            color = MaterialTheme.colorScheme.onSurfaceVariant.copy(0.4f)) },
                        leadingIcon = {
                            Icon(Icons.Default.Lock, null,
                                tint = if (password.isNotEmpty()) VioletPrimary
                                else MaterialTheme.colorScheme.onSurfaceVariant,
                                modifier = Modifier.size(20.dp))
                        },
                        singleLine = true, isError = loginError,
                        visualTransformation = if (passwordVisible)
                            VisualTransformation.None else PasswordVisualTransformation(),
                        keyboardOptions = KeyboardOptions(
                            keyboardType = KeyboardType.Password),
                        trailingIcon = {
                            IconButton({ passwordVisible = !passwordVisible }) {
                                Icon(
                                    if (passwordVisible) Icons.Default.VisibilityOff
                                    else Icons.Default.Visibility, null,
                                    tint = MaterialTheme.colorScheme.onSurfaceVariant,
                                    modifier = Modifier.size(18.dp))
                            }
                        },
                        shape = RoundedCornerShape(14.dp),
                        colors = OutlinedTextFieldDefaults.colors(
                            focusedBorderColor = VioletPrimary,
                            unfocusedBorderColor = MaterialTheme.colorScheme.outline),
                        modifier = Modifier.fillMaxWidth()
                    )

                    // Erreur
                    AnimatedVisibility(loginError, enter = fadeIn(), exit = fadeOut()) {
                        Surface(color = ErrorRed.copy(0.1f),
                            shape = RoundedCornerShape(8.dp),
                            modifier = Modifier.fillMaxWidth().padding(top = 8.dp)) {
                            Row(Modifier.padding(10.dp),
                                verticalAlignment = Alignment.CenterVertically,
                                horizontalArrangement = Arrangement.spacedBy(6.dp)) {
                                Icon(Icons.Default.Error, null, tint = ErrorRed,
                                    modifier = Modifier.size(14.dp))
                                Text("Identifiants incorrects", color = ErrorRed,
                                    style = MaterialTheme.typography.bodySmall,
                                    fontWeight = FontWeight.Medium)
                            }
                        }
                    }

                    Spacer(Modifier.height(24.dp))

                    // Bouton violet
                    Button(
                        onClick = {
                            if (viewModel.login(username.trim(), password.trim()))
                                onLoginSuccess() else loginError = true
                        },
                        modifier = Modifier.fillMaxWidth().height(52.dp),
                        enabled = username.isNotBlank() && password.isNotBlank(),
                        shape = RoundedCornerShape(14.dp),
                        colors = ButtonDefaults.buttonColors(
                            containerColor = VioletPrimary,
                            contentColor = Color.White,
                            disabledContainerColor = MaterialTheme.colorScheme.outline)
                    ) {
                        Icon(Icons.Default.Lock, null, modifier = Modifier.size(18.dp))
                        Spacer(Modifier.width(8.dp))
                        Text("Se connecter", fontWeight = FontWeight.ExtraBold,
                            fontSize = 15.sp)
                    }

                    Spacer(Modifier.height(14.dp))

                    // Hint
                    Surface(color = VioletSoft.copy(0.4f),
                        shape = RoundedCornerShape(10.dp),
                        modifier = Modifier.fillMaxWidth()) {
                        Text("💡  admin  /  admin123",
                            modifier = Modifier.padding(10.dp),
                            style = MaterialTheme.typography.bodySmall,
                            color = VioletPrimary.copy(0.7f),
                            textAlign = TextAlign.Center)
                    }
                }
            }
            Spacer(Modifier.height(40.dp))
        }
    }
}