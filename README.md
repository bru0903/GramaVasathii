# Grama Vasathi — Rural Homestay Android App
## ಗ್ರಾಮ ವಾಸತಿ · Project 34 · GenAI App Development

A Jetpack Compose Android app connecting city guests with authentic rural farm stays across Karnataka.

---

## Project Structure

```
GramaVasathi/
├── app/
│   ├── build.gradle.kts               ← All dependencies
│   └── src/main/
│       ├── AndroidManifest.xml
│       └── java/com/gramavasathi/
│           ├── GramaVasathiApp.kt     ← Firebase init
│           ├── MainActivity.kt        ← Entry point
│           ├── data/
│           │   ├── model/
│           │   │   └── Models.kt      ← FarmStay, Booking, ChecklistItem, etc.
│           │   └── repository/
│           │       └── FarmRepository.kt  ← Firestore + offline fallback
│           ├── viewmodel/
│           │   └── FarmViewModel.kt   ← State + business logic
│           ├── navigation/
│           │   └── NavGraph.kt        ← Bottom nav + screen routing
│           └── ui/
│               ├── theme/
│               │   └── Theme.kt       ← Earthy colour palette
│               ├── components/
│               │   └── CommonComponents.kt ← Shared composables
│               └── screens/
│                   ├── HostTrainingScreen.kt   ← Checklist + Score Ring
│                   ├── FarmStaysScreen.kt      ← Search + Filter + Cards
│                   ├── BookingScreen.kt        ← Calendar + Form + Confirm
│                   └── CultureGuideScreen.kt   ← Phrases + Etiquette
└── README.md
```

---

## Setup Instructions

### 1. Prerequisites
- Android Studio Hedgehog (2023.1.1) or later
- JDK 11+
- Android SDK 24+

### 2. Firebase Setup (Required for Firestore)
1. Go to https://console.firebase.google.com
2. Create a new project called **GramaVasathi**
3. Add an Android app with package name: `com.gramavasathi`
4. Download `google-services.json` and place it at:
   `app/google-services.json`
5. Enable **Cloud Firestore** in the Firebase console
6. Set Firestore rules to allow reads (for testing):
   ```
   rules_version = '2';
   service cloud.firestore {
     match /databases/{database}/documents {
       match /{document=**} { allow read, write: if true; }
     }
   }
   ```

### 3. Firestore Data Schema

**Collection: `farmstays`**
```json
{
  "id": "1",
  "name": "Krishnapur Organic Farm",
  "village": "Sakleshpur",
  "district": "Hassan",
  "description": "...",
  "pricePerNight": 850,
  "readinessScore": 92,
  "isVerified": true,
  "activities": ["Cow Milking", "Local Cooking", "Birdwatching"],
  "rating": 4.8,
  "reviewCount": 34,
  "hostName": "Ramu Gowda",
  "hostPhone": "+91 94480 12345"
}
```

**Collection: `bookings`**
```json
{
  "farmId": "1",
  "farmName": "Krishnapur Organic Farm",
  "guestName": "...",
  "checkInDate": "25 May 2026",
  "checkOutDate": "27 May 2026",
  "guestCount": 2,
  "mealPreference": "Full board",
  "totalPrice": 1700,
  "status": "PENDING"
}
```

### 4. Build & Run
```bash
# Open in Android Studio, then:
./gradlew assembleDebug
# OR hit Run ▶ in Android Studio
```

> **Offline/Demo Mode**: If Firebase is not configured, the app automatically falls back to built-in sample data for all 5 farm stays. The app is fully functional without Firebase for demo purposes.

---

## Features

| Screen | Features |
|---|---|
| **Host Training** | 10-item checklist grouped by category, animated score ring (0–100%), level badge (Beginner → Certified) |
| **Farm Stays** | Search by name/village, filter by 5 activities, verified badge, readiness score, rating |
| **Booking** | Farm summary card, check-in/out date input, guest counter (1–6), meal preference, special requests, Firebase save |
| **Culture Guide** | 4 etiquette cards, 6 Kannada phrases in native script, quick tips for city guests |

---

## Tech Stack

| Layer | Technology |
|---|---|
| UI | Jetpack Compose + Material 3 |
| Navigation | Navigation Compose |
| State | ViewModel + StateFlow |
| Backend | Firebase Firestore |
| Images | Coil |
| Async | Kotlin Coroutines |
| Min SDK | API 24 (Android 7.0) |

---

## Vikshit Bharat Impact Goals
- **Reverse Migration** — makes villages an attractive economic destination
- **Cultural Exchange** — bridges the urban–rural divide through shared living
- **Income Diversification** — non-agri income for farmers in lean seasons

---

## Success Criteria (Per Project Brief)
- [x] Host Readiness Score calculated from checklist
- [x] Search allows filtering by Activities (Birdwatching, etc.)
- [x] UI is warm, welcoming, and "homey" (earthy tones, Kannada script)
