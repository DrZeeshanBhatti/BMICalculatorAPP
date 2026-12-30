# BMICalculatorAPP

Developed by Dr. Zeeshan Bhatti

## Overview
`BMICalculatorAPP` (app name: `BMI Calculator APP`, package: `com.bsit.bmicalculatorapp`) is an Android Studio Java educational app that calculates Body Mass Index (BMI) from weight and height inputs (height entered in feet and converted to meters) and integrates an adaptive AdMob banner using Google's official **sample test IDs**.

> **Note:** Production AdMob App ID and Banner Ad Unit ID were replaced with Google's official test IDs (`ca-app-pub-3940256099942544~3347511713` and `ca-app-pub-3940256099942544/6300978111`) in this public repository.

## Learning Objectives
- Reading numeric input from `EditText` views and converting strings to `Double`.
- Performing unit conversion (feet to meters) and BMI calculation with rounded output.
- Using conditional branching (`if`/`else if`/`else`) to categorize calculated results.
- Initializing the Google Mobile Ads SDK (`MobileAds.initialize`) and loading an adaptive `AdView` banner.
- Properly destroying `AdView` resources inside `onDestroy()`.

## Technologies Used
- **Language:** Java (Java 11)
- **UI & Layouts:** XML, `ConstraintLayout`, `FrameLayout` (for banner ad container)
- **AndroidX Libraries:** `appcompat` (1.7.1), `activity` (1.10.1), `constraintlayout` (2.2.1)
- **Design:** Material Components (`com.google.android.material:material` 1.12.0)
- **Ads SDK:** Google Mobile Ads SDK (`com.google.android.gms:play-services-ads:24.6.0`, configured with sample test IDs)
- **Build System:** Gradle 8.13 (Kotlin DSL) with Android Gradle Plugin 8.11.2
- **Testing Dependencies:** JUnit 4, AndroidX JUnit, Espresso

## Project Features
- Accepts weight (`txtWeight`) and height in feet (`txtHeight`).
- Converts height to meters (`height * 0.3048`) and computes rounded BMI: `Math.round(weight / (heightInMeter * heightInMeter))`.
- Classifies results as `Underweight`, `Normal weight`, `Overweight`, or `Obese`.
- Displays the calculated BMI score and category in `txtResult`.
- Includes Google Mobile Ads adaptive banner integration using sample test IDs and cleans up `adView` in `onDestroy()`.

## Project Structure
```text
BMICalculatorAPP/
├── app/
│   ├── build.gradle.kts
│   └── src/main/
│       ├── AndroidManifest.xml
│       ├── java/com/bsit/bmicalculatorapp/
│       │   └── MainActivity.java
│       └── res/
│           ├── drawable/
│           ├── layout/activity_main.xml
│           └── values/strings.xml
├── gradle/
│   ├── libs.versions.toml
│   └── wrapper/
├── build.gradle.kts
├── settings.gradle.kts
├── gradle.properties
├── gradlew
└── gradlew.bat
```

## Requirements
- **Android Studio:** Compatible with AGP 8.11.2 (exact version Not specified in project files)
- **JDK:** Java 11 (`sourceCompatibility` / `targetCompatibility` = `JavaVersion.VERSION_11`)
- **Gradle:** 8.13 (configured via Gradle Wrapper)
- **Android SDK:** `minSdk 24`, `compileSdk 36`, `targetSdk 36`

## How to Run
1. Clone or download this repository.
2. Open **Android Studio** and select **Open**.
3. Choose the `BMICalculatorAPP` folder.
4. Wait for Gradle Sync to complete (Android Studio will generate `local.properties`).
5. Select an emulator or Android device (API 24+) and click **Run**.

## Educational Purpose
This project is an educational example demonstrating basic Android form input, arithmetic calculations, and Google Mobile Ads banner integration.

## Author
Dr. Zeeshan Bhatti

GitHub:
https://github.com/DrZeeshanBhatti
