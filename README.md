# Lahore Museum – Digital Archive (Android)

An Android app that lets visitors explore the Lahore Museum collection: browse artifacts,
search them, read details with images, bookmark favourites, and find the museum on a map.
Built for **CS02310 – Mobile Application Development**, BS Software Engineering, University of Lahore.

## Team

| Name | SAP ID | Section |
|---|---|---|
| Fawad Munir | 70146597 | S |
| Rayyan Muhammad Yousef | 70147629 | S |
| Raees Ali | 70149129 | S |


## Main features
- Animated splash screen and custom launcher icon
- Sign up / login with validation (Firebase Authentication), logout, auto-login on app start
- Bottom navigation: Home, Search, Saved
- Artifact list (RecyclerView + CardView) loaded live from Cloud Firestore
- Search by title or era; bookmarks saved with SharedPreferences
- Artifact detail screen with online images (Glide) and "View on map"
- Settings screen with a saved preference and logout

## Lab coverage

| Lab | Where it is used |
|---|---|
| 1 & 2 | `Artifact` model class (constructor, getters/setters), ArrayList, HashMap |
| 3 | XML layouts, findViewById, setOnClickListener, Toast |
| 4 | Glide images, Intent navigation, lifecycle (onStart/onStop/onResume), wave header |
| 5 | Splash, launcher icon, Sign Up / Sign In, putExtra / getStringExtra |
| 6 | BottomNavigationView with 3 fragments |
| 7 | RecyclerView + CardView, ScrollView on forms |
| 8 | Intent data passing, SharedPreferences (bookmarks, settings) |
| 9 | Realtime Database – *To do* |
| 10 | Firestore read + `addSnapshotListener` live updates |
| 11 | Firebase Authentication, auth-state check, user profile in Firestore |
| 12 | Firestore CRUD with confirmation dialog – *To do* |

## Tools and database
Android Studio, Java, Firebase Authentication, Cloud Firestore, Firebase Realtime Database,
Glide, Material Components, GitHub.

## Database design
`users/{uid}`: name, email, phone
`artifacts/{id}`: title, era, description, imageUrl

## Screenshots

| Splash | Login | Home | Detail | Settings |
|---|---|---|---|---|
| <img src="screenshots/splash.png" width="160"> | <img src="screenshots/login.png" width="160"> | <img src="screenshots/home.png" width="160"> | <img src="screenshots/detail.png" width="160"> | <img src="screenshots/settings.png" width="160"> |

## How to run
1. Clone the repository and open it in Android Studio.
2. `app/google-services.json` is included. To use your own Firebase project, replace it.
3. In Firebase: enable **Authentication → Email/Password**, create **Firestore** and **Realtime Database**.
4. In Firestore, add documents to a collection named `artifacts` with string fields
   `title`, `era`, `description`, `imageUrl`.
5. Sync Gradle, then run on an emulator with Google Play services or a phone.