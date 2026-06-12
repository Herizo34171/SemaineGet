package com.get.semaine.presentation.ui.utils

import androidx.compose.ui.graphics.Color

object EventImages {

    fun getImageUrl(title: String, day: String): String {
        val t = title.lowercase()
        return when {
            t.contains("ouverture") || t.contains("cérémonie") ->
                "https://images.unsplash.com/photo-1540575467063-178a50c2df87?w=800&q=80"
            t.contains("kotlin") || t.contains("code") || t.contains("atelier") ->
                "https://images.unsplash.com/photo-1555099962-4199c345e5dd?w=800&q=80"
            t.contains("ia") || t.contains("intelligence") || t.contains("mobile") ->
                "https://images.unsplash.com/photo-1677442135703-1787eea5ce01?w=800&q=80"
            t.contains("hackathon") ->
                "https://images.unsplash.com/photo-1504384308090-c894fdcc538d?w=800&q=80"
            t.contains("startup") || t.contains("ronde") || t.contains("table") ->
                "https://images.unsplash.com/photo-1559136555-9303baea8ebd?w=800&q=80"
            t.contains("clôture") || t.contains("prix") ->
                "https://images.unsplash.com/photo-1492684223066-81342ee5ff30?w=800&q=80"
            t.contains("conférence") ->
                "https://images.unsplash.com/photo-1475721027785-f74eccf877e2?w=800&q=80"
            t.contains("workshop") || t.contains("formation") ->
                "https://images.unsplash.com/photo-1524178232363-1fb2b075b655?w=800&q=80"
            else -> when (day) {
                "Lundi"    -> "https://images.unsplash.com/photo-1522202176988-66273c2fd55f?w=800&q=80"
                "Mardi"    -> "https://images.unsplash.com/photo-1517245386807-bb43f82c33c4?w=800&q=80"
                "Mercredi" -> "https://images.unsplash.com/photo-1531482615713-2afd69097998?w=800&q=80"
                "Jeudi"    -> "https://images.unsplash.com/photo-1542744094-3a31f272c490?w=800&q=80"
                "Vendredi" -> "https://images.unsplash.com/photo-1540575467063-178a50c2df87?w=800&q=80"
                else       -> "https://images.unsplash.com/photo-1505373877841-8d25f7d46678?w=800&q=80"
            }
        }
    }

    // ← Couleurs définies directement ici sans référencer Color.kt
    fun getCardColor(day: String): Color = when (day) {
        "Lundi"    -> Color(0xFFE8E4FF)   // Lavande
        "Mardi"    -> Color(0xFFD4F5E9)   // Mint
        "Mercredi" -> Color(0xFFFFE8E0)   // Peach
        "Jeudi"    -> Color(0xFFFFF9D4)   // Lemon
        "Vendredi" -> Color(0xFFFFE0F0)   // Rose
        else       -> Color(0xFFDDF0FF)   // Sky
    }
}