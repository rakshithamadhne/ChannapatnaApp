# Channapatna – Namma Pride 🪀
### Android App – VTU MindMatrix Internship Project

---

## Project Overview
An Android app to verify authenticity of Channapatna wooden toys (GI-Tagged Karnataka heritage product) and connect buyers with artisans.

**Features:**
- 🔍 **Verify My Toy** – Enter 6-digit ID to check authenticity
- 🎨 **How It's Made** – Step-by-step lac dye process
- 🧑‍🎨 **Meet The Maker** – Browse artisan profiles
- 🪆 **Toy Catalog** – Grid view of authentic products
- 🔧 **Admin Panel** – Add toys and artisans to Firebase

---

## ⚠️ IMPORTANT: Firebase Setup (REQUIRED to run)

The app uses **Firebase Realtime Database**. You MUST set it up before running.

### Step 1: Create Firebase Project
1. Go to https://console.firebase.google.com
2. Click "Add project" → Name it `channapatna-namma-pride`
3. Disable Google Analytics (optional) → Create project

### Step 2: Add Android App
1. Click the Android icon (⊕ Add app)
2. Package name: `com.channapatna.nammapride`
3. Download `google-services.json`
4. **Replace** the existing `app/google-services.json` with your downloaded file

### Step 3: Enable Realtime Database
1. In Firebase Console → Build → Realtime Database
2. Click "Create Database"
3. Choose region → Start in **test mode** (for development)
4. Rules should be:
```json
{
  "rules": {
    ".read": true,
    ".write": true
  }
}
```

### Step 4: Enable Authentication (for Admin Panel)
1. Firebase Console → Build → Authentication
2. Sign-in method → Email/Password → Enable
3. Users → Add User:
   - Email: `admin@channapatna.com`
   - Password: `admin123`

---

## Running the App

1. Open project in **Android Studio** (Hedgehog or newer)
2. Replace `app/google-services.json` with your Firebase config
3. Sync Gradle (File → Sync Project with Gradle Files)
4. Run on emulator or physical device (API 24+)

**First launch** automatically seeds demo data to Firebase:
- 5 Artisans (A001–A005)
- 8 Toys

---

## Demo Toy IDs to Test
```
101001 – Classic Rocking Horse
102002 – Wooden Elephant
103003 – Traditional Spinning Top
104004 – Baby Rattle Set
105005 – Wooden Kitchen Set
106006 – Nesting Dolls Set
107007 – Wooden Puzzle Board
108008 – Peacock Figurine
```

---

## Tech Stack
| Component | Technology |
|-----------|-----------|
| Language | Kotlin |
| UI | XML Layouts, Material Design 3 |
| Database | Firebase Realtime Database |
| Auth | Firebase Authentication |
| Images | Glide |
| Min SDK | API 24 (Android 7.0) |

---

## Project Structure
```
app/src/main/
├── java/com/channapatna/nammapride/
│   ├── activities/
│   │   ├── SplashActivity.kt
│   │   ├── MainActivity.kt
│   │   ├── VerifyToyActivity.kt
│   │   ├── HowItsMadeActivity.kt
│   │   ├── MeetMakerActivity.kt
│   │   ├── ToyCatalogActivity.kt
│   │   ├── ToyDetailActivity.kt
│   │   ├── ArtisanDetailActivity.kt
│   │   ├── ArtisanProfileActivity.kt
│   │   ├── AdminLoginActivity.kt
│   │   └── AdminPanelActivity.kt
│   ├── adapters/
│   │   ├── ToyAdapter.kt
│   │   └── ArtisanAdapter.kt
│   ├── models/
│   │   ├── Toy.kt
│   │   └── Artisan.kt
│   └── utils/
│       └── FirebaseHelper.kt
└── res/
    ├── layout/ (11 XML layouts)
    └── values/ (colors, strings, themes, dimens)
```

---

## Admin Panel
- URL: App → Scroll down → "Admin Panel" button
- Login: `admin@channapatna.com` / `admin123`
- Add new toy IDs, artisan profiles, update catalog

---
---

# App Screenshots

## Splash Screen
![Splash](screenshots/splash_screen.jpeg)

## Home Screen English
![Home English](screenshots/home_english.jpeg)

## Home Screen Kannada
![Home Kannada](screenshots/home_kannada.jpeg)

## Verify Authentic Toy
![Verify Authentic](screenshots/verify_authentic.jpeg)

## Artisan Profile English
![Artisan English](screenshots/artisan_profile_english.jpeg)

## Artisan Profile Kannada
![Artisan Kannada](screenshots/artisan_profile_kannada.jpeg)

## Verify Fake Toy
![Verify Fake](screenshots/verify_fake.jpeg)

## How It's Made English
![How English](screenshots/how_its_made_english.jpeg)

## How It's Made Kannada
![How Kannada](screenshots/how_its_made_kannada.jpeg)

## Meet The Maker English
![Meet English](screenshots/meet_maker_english.jpeg)

## Meet The Maker Kannada
![Meet Kannada](screenshots/meet_maker_kannada.jpeg)

## Toy Catalog English
![Catalog English](screenshots/toy_catalog_english.jpeg)

## Toy Catalog Kannada
![Catalog Kannada](screenshots/toy_catalog_kannada.jpeg)

## Toy Details
![Toy Details](screenshots/toy_details.jpeg)

## Admin Login
![Admin Login](screenshots/admin_login.jpeg)
*Made for VTU MindMatrix Internship – Domain: Android App Development using GenAI*
*Student: Rakshitha R | Batch: vtu-go-getters-g1*
