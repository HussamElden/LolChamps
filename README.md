# LOLChamps

LOLChamps is a League of Legends champion browser built with Kotlin Multiplatform (Android + iOS), using Riot's [Data Dragon](https://developer.riotgames.com/docs/lol#data-dragon) CDN as its data source.

## Features

- Champion list: browse all champions with their portrait image and name.
- Champion details: name, title, splash art, lore, roles, stats, passive, and Q/W/E/R abilities.
- Tapping a champion in the list navigates to its details screen.
- Local search by champion name (domain logic in place, not yet wired to the UI).

## Architecture

The project follows a Clean Architecture-style module split, with each feature's `data` and `presentation` layers depending only on its `domain` layer (never on each other):

```
:androidApp ──────► :shared
:shared     ──────► feature presentation + data
:feature:champions:presentation ──► :feature:champions:domain
:feature:champions:data         ──► :feature:champions:domain
```

- **`:feature:champions:domain`** — pure Kotlin, zero framework dependencies. Domain models, repository interface, and use cases (`GetChampionListUseCase`, `GetChampionDetailsUseCase`, `SearchChampionListUseCase`).
- **`:feature:champions:data`** — Ktor client talking to Data Dragon, DTOs, and mappers from DTO → domain model. The champion list's image URL is built here, not in the domain layer.
- **`:feature:champions:presentation`** — Compose Multiplatform UI, ViewModels, UI state/models, UI mappers from domain → UI model, and this feature's own navigation routes/graph (`ChampionRoutes.kt`, `ChampionNavGraph.kt`). A feature module owns its own routes and destinations; it only exposes a `NavGraphBuilder` extension function for the app shell to compose in.
- **`:shared`** — the umbrella module consumed by `:androidApp` (and iOS). Hosts cross-feature, app-wide setup: Koin's DI graph, Coil's `SingletonImageLoader`, and the top-level `NavHost` that composes each feature's nav graph together (see below).

## Tech stack

- **Kotlin Multiplatform** — shared business logic and UI across Android/iOS.
- **Compose Multiplatform** — UI, including Material3.
- **Ktor** — multiplatform HTTP client for Data Dragon (`OkHttp` engine on Android, `Darwin` on iOS); never Retrofit, since Retrofit isn't multiplatform.
- **Koin** — dependency injection. Chosen over Hilt because Hilt is Android-only and can't be used in `commonMain`/`iosMain`.
- **Coil 3** — async image loading for champion portraits/splash art/ability icons, using its Ktor network fetcher (`coil-network-ktor3`) so it reuses the same per-platform Ktor engines as the rest of the app. Registered once in `:shared` via `initCoil()`, so every feature module gets it for free.
- **Compose Navigation** (`navigation-compose`) — type-safe navigation between the champion list and details screens, using `@Serializable` route objects (`toRoute<T>()`).
- **kotlinx.serialization** — JSON (de)serialization for Data Dragon responses, and for Compose Navigation's type-safe routes.
- **ktlint** — code style enforcement (`./gradlew ktlintCheck` / `ktlintFormat`).

## Data source

Champion data comes from Riot's public Data Dragon CDN:

- `https://ddragon.leagueoflegends.com/api/versions.json` — latest game version.
- `https://ddragon.leagueoflegends.com/cdn/{version}/data/en_US/champion.json` — champion list.
- `https://ddragon.leagueoflegends.com/cdn/{version}/data/en_US/champion/{championId}.json` — champion details.
- `https://ddragon.leagueoflegends.com/cdn/{version}/img/champion/{image}` — champion portrait images.
- `https://ddragon.leagueoflegends.com/cdn/img/champion/splash/{championId}_0.jpg` — champion splash art. Unlike the other image endpoints, this one is unversioned and keyed by champion ID + skin number, not `image.full`.
- `https://ddragon.leagueoflegends.com/cdn/{version}/img/spell/{image}` — ability (Q/W/E/R) icons.
- `https://ddragon.leagueoflegends.com/cdn/{version}/img/passive/{image}` — passive icon.

## Project layout

* [/iosApp](./iosApp/iosApp) — the iOS app entry point (SwiftUI shell hosting the Compose Multiplatform UI).
* [/shared](./shared/src) — app-wide shared code (`commonMain`, plus `androidMain`/`iosMain` for platform-specific wiring).
* [/feature/champions](./feature/champions) — the champions feature, split into `domain`, `data`, and `presentation`.

### Running the apps

Use the run configurations provided by the run widget in your IDE's toolbar. You can also use these commands and options:

- Android app: `./gradlew :androidApp:assembleDebug`
- iOS app: open the [/iosApp](./iosApp) directory in Xcode and run it from there.

### Running tests

Use the run button in your IDE's editor gutter, or run tests using Gradle tasks:

- Android tests: `./gradlew :shared:testAndroidHostTest`
- iOS tests: `./gradlew :shared:iosSimulatorArm64Test`

### Linting

- Check style: `./gradlew ktlintCheck`
- Auto-fix: `./gradlew ktlintFormat`

---

Learn more about [Kotlin Multiplatform](https://www.jetbrains.com/help/kotlin-multiplatform-dev/get-started.html)…
