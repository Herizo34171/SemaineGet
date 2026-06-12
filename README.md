<div align="center">

# 📱 Semaine GET — Application Android Native

![Android](https://img.shields.io/badge/Android-3DDC84?style=for-the-badge&logo=android&logoColor=white)
![Kotlin](https://img.shields.io/badge/Kotlin-7F52FF?style=for-the-badge&logo=kotlin&logoColor=white)
![Jetpack Compose](https://img.shields.io/badge/Jetpack_Compose-4285F4?style=for-the-badge&logo=jetpackcompose&logoColor=white)
![Room](https://img.shields.io/badge/Room_DB-FF6F00?style=for-the-badge&logo=sqlite&logoColor=white)
![Hilt](https://img.shields.io/badge/Hilt-DI-6C63FF?style=for-the-badge)

**Application Android de gestion d'événements pour la Semaine Thématique GET**
*Lundi → Vendredi | IAC Madagascar*

</div>

---

## 📋 Table des matières

- [Présentation](#-présentation)
- [Fonctionnalités](#-fonctionnalités)
- [Architecture](#-architecture)
- [Technologies](#-technologies)
- [Installation](#-installation)
- [Utilisation](#-utilisation)
- [Structure du projet](#-structure-du-projet)
- [Captures d'écran](#-captures-décran)
- [Auteur](#-auteur)

---

## 🎯 Présentation

**Semaine GET** est une application Android native développée en **Kotlin avec Jetpack Compose**
pour la gestion et la consultation du programme hebdomadaire de la semaine thématique GET
organisée à l'**IAC (Institut Africain de l'Informatique)** de Madagascar.

L'application propose deux modes d'utilisation :
- 👤 **Mode Visiteur** — Consultation du programme, détails des événements
- 🔐 **Mode Administrateur** — Gestion CRUD complète des événements

---

## ✨ Fonctionnalités

### 👥 Visiteur
- ✅ Consultation du programme hebdomadaire (Lundi → Vendredi)
- ✅ Affichage des événements groupés par jour avec couleurs distinctives
- ✅ Détail complet d'un événement (description, horaire, lieu, carte)
- ✅ Liste des intervenants avec contacts
- ✅ Images de présentation pour chaque événement
- ✅ Section "En vedette" avec scroll horizontal
- ✅ Statistiques hebdomadaires (total, jours, lieux)

### 🔐 Administrateur (admin / admin123)
- ✅ Ajouter un événement (FAB +)
- ✅ Modifier un événement (menu ⋮ ou appui long)
- ✅ Supprimer avec confirmation
- ✅ Toutes les fonctionnalités visiteur

### 🎨 UI/UX
- ✅ Mode Sombre / Clair avec toggle
- ✅ Design violet professionnel (Material Design 3)
- ✅ Animations fluides (FAB, dialogs, transitions)
- ✅ Images Unsplash dynamiques par catégorie
- ✅ Cards avec gradient et ombres
- ✅ Navigation bottom bar arrondie

---

##  Architecture
MVVM (Model — View — ViewModel)
├── Data Layer
│   ├── Room Database (SQLite local)
│   ├── DAO (Data Access Object)
│   ├── Repository Pattern
│   └── Entity / Domain Models
├── Domain Layer
│   └── UseCases (GetEvents, Add, Update, Delete)
└── Presentation Layer
├── ViewModel + StateFlow
└── Composable UI Screens

### Flux de données
UI (Compose) ←→ ViewModel (StateFlow) ←→ UseCase ←→ Repository ←→ Room DB

---

## 🛠️ Technologies

| Technologie | Version | Usage |
|---|---|---|
| Kotlin | 2.0.21 | Langage principal |
| Jetpack Compose | BOM 2024.06 | UI déclarative |
| Material Design 3 | Latest | Design system |
| Room Database | 2.6.1 | Persistance locale |
| Hilt (Dagger) | 2.51.1 | Injection de dépendances |
| Navigation Compose | 2.7.7 | Navigation entre écrans |
| Coil | 2.6.0 | Chargement d'images |
| Kotlin Coroutines | 1.7.3 | Programmation asynchrone |
| StateFlow | — | Gestion d'état réactif |
| Gradle | 9.5.1 | Build system |
| AGP | 8.8.0 | Android Gradle Plugin |

---

## 📲 Installation

### Prérequis
- Java JDK 17+
- Android SDK (API 26+)
- Gradle 9.5.1+
- ADB (Android Debug Bridge)

### Cloner le projet
```bash
git clone https://github.com/maminiaina34/SemaineGET.git
cd SemaineGET
```

### Compiler
```bash
gradle assembleDebug
```

### Installer sur appareil Android
```bash
# Activez le débogage USB sur votre téléphone
adb devices
adb install app/build/outputs/apk/debug/app-debug.apk
adb shell am start -n com.get.semaine/.MainActivity
```

### Compte administrateur

## 📁 Structure du projet

SemaineGET/
├── app/src/main/java/com/get/semaine/
│   ├── data/
│   │   ├── local/
│   │   │   ├── dao/          # EventDao.kt
│   │   │   ├── database/     # AppDatabase.kt
│   │   │   └── entity/       # EventEntity, ParticipantEntity
│   │   ├── model/            # Event.kt, Participant.kt
│   │   └── repository/       # EventRepository.kt
│   ├── domain/
│   │   └── usecase/          # CRUD UseCases
│   ├── presentation/
│   │   ├── ui/
│   │   │   ├── screen/       # HomeScreen, DetailScreen, LoginScreen
│   │   │   ├── components/   # EventCard, MapPlaceholder, etc.
│   │   │   ├── theme/        # Color, Type, Theme
│   │   │   └── utils/        # EventImages
│   │   └── viewmodel/        # EventViewModel.kt
│   ├── navigation/           # NavGraph, Screen
│   ├── di/                   # AppModule (Hilt)
│   ├── GETApplication.kt
│   └── MainActivity.kt
└── README.md

## 🤝 Auteur

Développé dans le cadre de la **Semaine Thématique GET**
**MANAMPISOA Maminiaina Herizo ** — 2026

---
