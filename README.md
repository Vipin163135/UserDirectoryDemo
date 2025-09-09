# UserDirectoryDemo

# User Directory App

An Android app built with **Kotlin, Jetpack Compose, Hilt, Room, Retrofit** that displays a paginated list of users fetched from the [RandomUser API](https://randomuser.me/).

---

## 🚀 Features
- Paginated user list (infinite scroll)
- Search users by email (local filtering)
- Favorite users stored in Room database
- Detail screen with full profile info
- Modern Android stack: **MVVM + Clean Architecture**

---

## 🛠️ Tech Stack
- **Kotlin**
- **Jetpack Compose** (UI)
- **Hilt** (Dependency Injection)
- **Retrofit + OkHttp** (Networking)
- **Room** (Local DB)
- **StateFlow** (State management)
- **Coil** (Image loading)

---

## 📂 Project Structure

app/
└── src/
├── data/
│ ├── model/ # DTOs
│ └── repository/ # UserRepository
├── database/ # Room database + DAO
├── di/ # Hilt modules
├── ui/
│ ├── activity/ # MainActivity.kt
│ ├── nav/ # Navigation Graph
│ ├── screens/ # List screen + Detail Screen + ViewModel
│ ├── themes/ # UI themes and configs
│ └── components/ # Reusable Composables
└── UserDirectoryApp.kt