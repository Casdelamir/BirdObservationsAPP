# BirdObservations - API-Powered Bird Observations Browser

Kotlin Android app that fetches bird observations data from a API using Retrofit and saving this data in local data base.

## Features
- Fetch and list of bird observations made in Bulgaria from remote API
- Detail view of the observations with name, scientific name, location, date ...
- Search bar that searches in each of the bird observation fields
- QR code scanner that search in the observations list
- Offline mode all observations are saved in local Room DB
- Fetch new data each hour and update local DB (background worker)
- Error/loading handling

## Tech Stack
- **Language**: Kotlin
- **Networking**: Retrofit + converter (Gson)
- **UI**: Jetpack Compose + LazyList
- **Persistence**: Room DB
- **QR scanning**: Zxing library
- **Dependency injection**: Hilt/Dagger

This app is excellent demonstration a moder approach to the android development.

## Screenshots
<p float="left">
    <img src="app/screenshots/List.png" width="421"  alt=""/>
    <img src="app/screenshots/SearchBar.png" width="421"  alt=""/>
    <img src="app/screenshots/QRscanner.png" width="423"  alt=""/>
</p>

## Setup
1. Clone repo
2. Open in Android Studio
3. Sync Gradle -> Run on emulator/device(min SDK 21)
