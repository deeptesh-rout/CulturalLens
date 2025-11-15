# CulturalLens

CulturalLens is a Compose Multiplatform experience that turns any photo into a concise cultural narrative. Built as an entry for the **Kotlin Multiplatform Mobile Contest**, it demonstrates how a single Kotlin codebase can blend AI inference, polished design, and multiplatform reach. Snap or pick an image and Gemini 2.5 Pro explains what you’re looking at—covering symbolism, region, era, and materials—in under 180 friendly words. The same Kotlin codebase powers rich Material 3 UI on Android and Swift-friendly screens on iOS.

## 🌍 Why CulturalLens?
Traditional travel guides give historical facts, but they rarely connect what’s in front of you to the stories that shaped it. CulturalLens acts like a pocket historian: take a quick photo of a monument, textile, or street mural and instantly understand why it matters. The core idea is to shorten the gap between curiosity and context so travelers, museum-goers, and students can immerse themselves in local culture without flipping through books or tour apps. Over time, the plan is to layer in community-contributed insights, localized recommendations, and offline packs so CulturalLens becomes a living archive of material culture wherever you wander.

## ✨ Features
- AI-powered cultural insights with structured headline + narrative output.
- Image picker & capture flow optimized for travelers, museum-goers, and students.
- Elegant loading treatment with animated status ticker and hero glow.
- Tags derived from Gemini safety ratings give a quick view of sensitive categories.
- Shared domain + presentation logic via Compose Multiplatform for Android/iOS parity.

## 🧱 Tech Stack
- Kotlin Multiplatform + Compose Multiplatform
- Material 3 design system + custom motion
- Gemini 2.5 Pro via `dev.shreyaspatil` Generative AI client
- Kotlin Coroutines & Flow-based state handling

## 📁 Project Structure
```
composeApp/
 ├── src/commonMain/...   # shared UI, data, domain layers
 ├── src/androidMain/...  # Android entry points + platform key provider
 └── src/iosMain/...      # iOS view controller + Info.plist key provider
iosApp/                   # SwiftUI host app & Xcode project
```

## 🚀 Getting Started
### Prerequisites
- JDK 17+
- Android Studio Ladybug or newer (with Kotlin Multiplatform plugin)
- Xcode 15+ for iOS builds
- A Gemini API key from [Google AI Studio](https://aistudio.google.com/)

### Clone
```bash
git clone https://github.com/<your-account>/CulturalLens.git
cd CulturalLens
```

### Configure the Gemini API Key
| Target  | Where to set it | Notes |
|---------|-----------------|-------|
| Android | `composeApp/src/androidMain/kotlin/com/qamar/culturallens/ai/GeminiKeyProvider.android.kt` | Replace the placeholder `storedApiKey` string. Prefer loading from encrypted storage before shipping. |
| iOS     | `iosApp/iosApp/Info.plist` | Add `GEMINI_API_KEY` to the Info.plist. The iOS `GeminiKeyProvider` reads it at runtime. |

Never commit real keys. Use `.gitignore`/`xcconfig` for production secrets.

## 🧪 Running the App
### Android
```bash
./gradlew :composeApp:assembleDebug   # or use Android Studio Run
```

### iOS
1. Open `iosApp/iosApp.xcodeproj` in Xcode.
2. Select a simulator or device.
3. Build & Run (⌘R).

## 📱 Using CulturalLens
1. Launch the app and choose “Pick from gallery” or “Capture with camera.”
2. Confirm the preview, then let Gemini analyze.
3. Read the headline + narrative and review safety tags for context.
4. Retry or jump back to the home screen to try another artifact.

## 🗺️ Roadmap Ideas
- Offline cache of recent analyses.
- Share/export cards with headline + narrative.
- Additional platforms (Desktop/Web) once Compose MPP stabilizes.

## 🤝 Contributing
Issues and PRs are welcome! Please open an issue first if you plan a larger change so we can align on scope and platform nuances.

## 📄 License
Specify your license of choice (e.g., MIT) here so others know how they can use the project.