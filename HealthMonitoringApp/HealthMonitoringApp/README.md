# Health Monitoring App (Android)

A beginner-friendly Android project for keeping a personal daily wellness log. Users can save water intake, step count, sleep duration and a short mood/note entry, then review past entries.

## Features
- Three screens: Dashboard, Add Health Record, Health History
- Activity navigation using Android Intents
- Local SQLite database persistence
- RecyclerView history list
- Input validation and save confirmation
- Day/Night theme support through Material Components theme

## Tech stack
- Java, XML layouts, Android SDK
- SQLiteOpenHelper
- RecyclerView, AppCompat, Material Components
- Minimum Android version: API 23

## Run in Android Studio
1. Extract the ZIP file.
2. Open the `HealthMonitoringApp` folder in Android Studio.
3. Allow Gradle sync to finish.
4. Run the app on an emulator or Android device.

## Project structure
- `MainActivity.java` — dashboard and navigation
- `AddRecordActivity.java` — input form and validation
- `HistoryActivity.java` — saved records screen
- `DBHelper.java` — SQLite create/insert/read operations
- `RecordAdapter.java` — RecyclerView adapter
- `res/layout/` — XML screen layouts

## GitHub upload
Create a new GitHub repository and upload the extracted project folder. Keep the README.md at the repository root.

## Academic note / limitations
This is a self-tracking and educational app, not a medical device. It does not diagnose conditions, measure vital signs, or replace professional medical advice. Data is stored locally on the device; there is no cloud backup, account login, wearable integration, or automatic step counting in this starter version.

## Lab requirements mapping
- 3 Activities: MainActivity, AddRecordActivity, HistoryActivity
- Navigation: explicit Intents
- Storage: SQLite
- List: RecyclerView
- Forms and buttons: Add Health Record screen
- Advanced component: local database-backed personal wellness history
