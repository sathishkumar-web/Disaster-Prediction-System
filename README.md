# 🌊 Flood Prediction System - Android App
### Mini Project | Disaster Prediction System

---

## 📱 Features
- **Risk Level Display** — Shows LOW / MEDIUM / HIGH flood risk with color indicators
- **Alert Notifications** — Push notifications triggered automatically on high risk
- **Safety Tips** — Before, During, After flood guidance + Emergency kit checklist
- **Emergency Contacts** — One-tap call to NDRF, Police, Ambulance, Fire, Coast Guard
- **Location Detection** — GPS-based location display
- **Live Sensor Data** — Simulated rainfall (mm) and water level (cm) readings

---

## 🗂️ Project Structure

```
FloodPredictionApp/
├── app/
│   ├── src/main/
│   │   ├── java/com/floodpredict/
│   │   │   ├── MainActivity.java           ← Main screen (Risk + Sensors)
│   │   │   ├── SafetyTipsActivity.java     ← Safety guidelines screen
│   │   │   └── EmergencyContactsActivity.java  ← Emergency call buttons
│   │   ├── res/
│   │   │   ├── layout/
│   │   │   │   ├── activity_main.xml
│   │   │   │   ├── activity_safety_tips.xml
│   │   │   │   └── activity_emergency_contacts.xml
│   │   │   └── values/
│   │   │       ├── colors.xml
│   │   │       ├── strings.xml
│   │   │       └── themes.xml
│   │   └── AndroidManifest.xml
│   └── build.gradle
```

---

## 🚀 How to Set Up in Android Studio

### Step 1 — Create New Project
1. Open **Android Studio**
2. Click **New Project** → **Empty Views Activity**
3. Set:
   - **Name:** Flood Prediction System
   - **Package:** `com.floodpredict`
   - **Language:** Java
   - **Min SDK:** API 21

### Step 2 — Copy the Files
Copy each file from this project into the corresponding folder in Android Studio.

### Step 3 — Update build.gradle
Replace your `app/build.gradle` with the one provided. Then click **Sync Now**.

### Step 4 — Run the App
- Connect an Android phone via USB (enable Developer Mode + USB Debugging), OR
- Use the built-in **Android Emulator** (AVD Manager)
- Click ▶ **Run**

---

## 🔬 How the Flood Prediction Works

The app uses a **rule-based prediction model**:

| Rainfall (mm) | Water Level (cm) | Risk Level |
|---------------|-----------------|------------|
| > 150 OR      | > 200           | 🔴 HIGH    |
| 80–150 OR     | 100–200         | 🟡 MEDIUM  |
| < 80 AND      | < 100           | 🟢 LOW     |

> In a real system, replace `simulateFloodData()` in MainActivity.java with:
> - Weather API (e.g., OpenWeatherMap)
> - IoT sensor readings via MQTT/HTTP
> - Government flood data APIs (IMD, CWC)

---

## 📊 Screens Overview

| Screen | Description |
|--------|-------------|
| Main Screen | Risk badge, sensor data, 4 action buttons |
| Safety Tips | Scrollable guide: Before/During/After flood |
| Emergency Contacts | 6 call buttons with Indian helpline numbers |

---

## 🛠️ Technologies Used
- **Language:** Java
- **UI:** XML Layouts with CardView & Material Design
- **Notifications:** NotificationCompat (Android 8+)
- **Location:** LocationManager GPS
- **Min SDK:** API 21 (Android 5.0+)

---

## 📝 Notes for Viva / Demo
- The app **simulates** sensor data using random values — explain this and mention how it would be replaced with real APIs
- Notification fires automatically when risk is HIGH
- Location permission is requested at runtime (Android 6+)
- Emergency calls use Android's built-in phone dialer (safe, no CALL_PHONE permission abuse)

---

*Built for Mini Project — Disaster Prediction System*
