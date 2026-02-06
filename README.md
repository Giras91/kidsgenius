# 🇲🇾 Kid's Genius

> **Empowering Malaysian primary students with interactive, offline-first learning.**

**Kid's Genius** is a tablet-optimized Android application designed to support Malaysian primary school students (Standard 1-6). It provides a fun, safe, and interactive environment for mastering core subjects compliant with the KSSR curriculum.

Currently, the content focuses on **Primary 1-3**.

---

## 📚 Syllabus & Subjects

The app covers the following core subjects:
* **Bahasa Melayu**
* **English**
* **Mathematics**
* **Science**
* **History** (Sejarah)
* **Moral Education** (Pendidikan Moral)
* **Basic Chinese**

## 🌟 Key Features

* **Interactive Learning:** Engaging video lessons (powered by ExoPlayer) and gamified quizzes.
* **Offline-First:** Built with **Room Database** to ensure learning continues without an internet connection.
* **Parental Controls:** PIN-protected settings to manage screen time limits and monitor activity.
* **Progress Tracking:** Visual breakdowns of quiz scores and lesson completion.
* **Tablet Optimized:** UI designed specifically for landscape mode on tablets for an immersive experience.
* **Backup & Sync:** (In Progress) Cloud backup via Google Drive/Firebase.

---

## 🛠️ Technology Stack

* **Language:** Kotlin
* **UI Toolkit:** Jetpack Compose (Material Design 3)
* **Architecture:** MVVM (Model-View-ViewModel)
* **Local Storage:** Room Database
* **Media:** ExoPlayer
* **Testing:** JUnit 4 (Unit Tests)

---

## 🚀 Getting Started

To get a local copy up and running, follow these steps.

### Prerequisites

* **Android Studio Ladybug** (or newer)
* **JDK 17**
* **Android Device/Emulator** (Tablet profile recommended)

### Installation

1.  **Clone the repository**
    ```bash
    git clone [https://github.com/Giras91/kidsgenius.git](https://github.com/Giras91/kidsgenius.git)
    ```

2.  **Open in Android Studio**
    * Open Android Studio and select "Open an Existing Project".
    * Navigate to the cloned `kidsgenius` folder.

3.  **Sync Gradle**
    * Allow Gradle to download dependencies and sync the project.

4.  **Run the App**
    * Select a Tablet Emulator (e.g., Pixel C API 33) or connect a physical tablet.
    * Press **Run** (Shift + F10).

---

## 🚧 Development Status

* **Current Build:** Compiles successfully (72 files).
* **Active Development:**
    * Refining `ParentalSettingsScreen.kt` for time limit persistence.
    * Integrating `ParentalControlManager` for saving settings.
    * Expanding content library for Primary 4-6.

## 🤝 Contributing

Contributions are welcome! Please follow these steps:

1.  Fork the Project.
2.  Create your Feature Branch (`git checkout -b feature/NewSubject`).
3.  Commit your Changes (`git commit -m 'Add Science Quiz Module'`).
4.  Push to the Branch (`git push origin feature/NewSubject`).
5.  Open a Pull Request.

## 📄 License

Distributed under the MIT License. See `LICENSE` for more information.
