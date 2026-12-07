<div align="center">

# Food Passport

**Track every country you've eaten your way through, one dish at a time.**

CSC207 Fall 2026 · Group 12

[Specification](#specification) · [User Stories](#user-stories) · [Use Cases](#use-cases) · [Screenshots](#screenshots) · [API Usage](#api-usage) · [Clean Architecture](#clean-architecture) · [SOLID Principles](#solid-principles) · [Design Patterns](#design-patterns) · [Data Persistence](#data-persistence) · [Running the App](#running-the-app) · [Code Quality](#code-quality) · [Team](#team) · [Acknowledgements](#acknowledgements)

</div>

---

## <a name="specification"></a>Specification

Food Passport is a desktop app for people who want to explore the world through food. Each time a user eats a dish, whether at a restaurant, at a friend's place, or while travelling, they log it as a **dish stamp**: the dish, the country it comes from, where and when they had it, a rating, and notes.

Countries are never stamped directly. A country counts as "tried" when the user has at least one dish stamp from it.

The app has four main features:
- **World map:** every country is coloured by how many dish stamps it has, and clicking a country shows those dishes.
- **Discover and bucket list:** the user can browse dishes by country or dish name and save the ones they want to try to a bucket list.
- **Find restaurants nearby:** the user can look for restaurants near an address or near their current location that serve a country's cuisine.
- **Profile:** it shows world and continent coverage, a ranking of the countries tried by rating, and a log of every stamp, with an exportable stats card to share.

Each user has their own account, so every passport is private to its owner.

### Domain
Food & lifestyle / personal data tracking

---

## <a name="user-stories"></a>User Stories

| # | User story | Owner |
|---|---|---|
| 1 | **Account and profile.** As a user, I want my own account (sign up, log in, log out, and manage my username, password, or account) and a profile page with my stats, so that my passport is private to me, I can see my coverage of the world and of each continent, how I've rated each country, and every dish I've stamped (with the option to delete a stamp), and I can export a summary to share with friends. | Arnab Karmokar ([@arnabkk](https://github.com/arnabkk)) |
| 2 | **Stamp a dish.** As a food lover, I want to log a dish I've eaten (country, date, place, rating, notes) so that it's added to my passport. | Brian Chang ([@bchang-7](https://github.com/bchang-7)) |
| 3 | **World map.** As a food lover, I want to see a world map coloured by how many dishes I've tried from each country, and click a country to see those dishes, so that I can see my food journey at a glance. | Whole team |
| 4 | **Discover dishes and bucket list.** As a curious eater, I want to browse dishes from a country I haven't tried and add them to a bucket list so that I know what to order next. | Siyuan (Andy) Chen ([@SiyuanChen0709](https://github.com/SiyuanChen0709)) |
| 5 | **Find it nearby.** As a student, I want to find restaurants near me (by address or from my current location) that serve a country's food so that I can actually go and try a dish on my bucket list. | Annie Shen ([@annie-yts](https://github.com/annie-yts)) |

<details>
<summary><b>Stretch stories</b> (not in the MVP)</summary>

- **Badges:** As a user, I want to unlock badges (e.g. "Tried 5 countries in Southeast Asia") so that exploring feels rewarding.
- **Recommend my next country:** As a user, I want the app to suggest a country I haven't tried, based on what I rated highly, so that I'm likely to enjoy it.

</details>
---

## <a name="use-cases"></a>Use Cases

After the user logs in, the Home screen offers **Add Stamp**, **World Map**, **Discover**, **Profile** and **Log Out**.

<details>
<summary><b>Use Case 1: Account and Profile</b> (Arnab Karmokar)</summary>
<br>

**Sign up and log in**

1. The app opens on **Log In**. A new user selects **Go to Sign Up**, enters a username and password, and repeats the password in **Confirm Password**. The system creates an account with a permanent user ID and an empty passport.
2. The user logs in with their username and password by clicking **Log In** or pressing Return. The Home screen shows who is logged in.
3. The user can select **Log Out** from Home to return to **Log In**.

**View, share and manage the passport**

1. The user opens **Profile** from Home. The profile shows their username, countries tried out of the total, coverage by continent and stamps by month. **Your ratings** ranks countries by average rating and shows how many stamps each has.
2. Under **Your stamps**, the user expands a country and selects a stamp to see its dish, date, place, restaurant, rating and notes. To remove it, the user selects **Delete stamp** and confirms. The profile refreshes. If it was the country's only stamp, that country no longer counts as tried.
3. The user selects **Export** and chooses where to save a PNG. The card shows their username, world and continent coverage, up to three top-rated countries, stamps over the last five months and their latest new country.

**Manage account settings**

- From **Account Settings** on the profile, the user can choose a new username. The passport stays linked to their permanent ID.
- To change their password, the user enters their current password and the new password twice.
- To delete the account, the user enters their username and password and confirms “Are you sure you want to delete your account? This can't be undone.” The system removes the account and its passport file, then returns to **Log In**.

**Alternative flows**

- A required field is empty: the system names the missing fields, for example, “Username and Password cannot be empty.”
- The two new passwords differ during sign-up or a password change: “Passwords don't match.”
- The requested username is taken: “Username is already taken.”
- Login fails: “Username does not exist.” or “Incorrect password.”
- Account settings credentials are incorrect: “Incorrect current password.” for a password change, or “Incorrect username or password.” for account deletion.
- The user cancels either deletion confirmation: the stamp or account is kept.
- The passport is empty: “No stamps yet. Stamp your first dish with Add Stamp on the Home screen!” **Export** is disabled.
- The PNG cannot be saved: “Couldn't save the image. Try a different folder.” The profile stays open.

</details>

<details>
<summary><b>Use Case 2: Stamp a Dish</b> (Brian Chang)</summary>
<br>

This is the only use case that creates stamps.

**Find a dish**

1. The user opens **Add Stamp**. The summary at the top shows their totals, for example, “Passport: 3 stamps · 2 countries”.
2. Under **Find your dish**, the search box reads “Search for your dish, e.g. poutine”. Suggestions appear after the user pauses typing at least two characters. The user can also press Enter or select **Search**.
3. The user selects a suggestion to use its dish name and country. If the suggestion says “pick a country”, the user chooses the country from the list.

**Enter a dish manually**

1. The user ticks **Enter manually**, types the **Dish Name** and picks a **Country**.
2. The same stamp details are available for a suggested dish and a manually entered one.

**Fill in the stamp and save**

1. **Date (YYYY-MM-DD)** starts with today's date. The user can change it to the day they ate the dish.
2. The user chooses **Home**, **Restaurant**, **Travel** or **Other** under **Place**. Choosing **Restaurant** reveals the **Restaurant Name** field. The user picks a rating from 1 to 5 stars and can add **Notes**.
3. The user selects **Save Stamp**. For the first stamp from a country, the system shows its name, for example, “New country: Ethiopia!” For a country already tried, it shows the dish name, for example, “Stamped Poutine.”
4. The passport totals update and the form clears for the next entry, with today's date, Home and five stars selected.

**Alternative flows**

- No matches: for a search such as poutine, the message is “No matches for 'poutine'. Keep typing, or tick Enter manually.”
- The recipe service is unavailable: “Couldn't reach TheMealDB. Enter the dish manually.” An unexpected search failure shows “Something went wrong with the search. Please try again.”
- No suggestion selected: `Pick a dish from the list, or tick "Enter manually".`
- Missing dish name: “Enter a dish name.” Missing or unrecognised country: “Pick a country.”
- Rating outside 1–5: “Invalid rating. Rating must be between 1 and 5.”
- Invalid date: “Invalid date. Date must be in format yyyy-mm-dd.” A future date gives “Invalid date. Date can't be in the future.”
- Invalid place: “Pick where you ate it.”
- The user selects **Back** with a dish selected, manual entry enabled or text in the search, dish name, restaurant or notes fields. The system asks “Leave without saving? Your stamp won't be saved.” **Stay** keeps the form open. **Leave** returns to Home.

</details>

<details>
<summary><b>Use Case 3: View World Map</b> (Whole team)</summary>
<br>

**Read the map**

1. The user opens **World Map** from Home. The **Dish stamps per country** legend shows how many dishes the user has stamped in each country: grey for **0**, light blue for **1**, medium blue for **2–4** and dark blue for **5+**.
2. The side panel initially says “Select a country on the map.” Clicking a country shows its name, flag, region when available and **Dish stamps** count.
3. For a tried country, the panel also shows **Average rating**, **First tried** and **Last tried**. Below the summary, each entry shows the dish name, date, rating and place, plus the restaurant name and notes when recorded.

**Continue from the map**

- **Discover Dishes** opens Discover with the selected country already picked if it appears in the country list. With no selection or no matching country, the picker is empty and the user can choose one.
- **Back to Home** returns to Home.

**Alternative flows**

- Clicking the ocean leaves the current selection unchanged.
- A country with zero stamps shows “Not tried yet”. The user can still select **Discover Dishes**.
- If the flag image is missing, the panel shows “Flag unavailable”.

</details>

<details>
<summary><b>Use Case 4: Discover Dishes and Manage Bucket List</b> (Siyuan (Andy) Chen)</summary>
<br>

**Search, browse and read a recipe**

1. The user opens **Discover** from Home or **Discover Dishes** from the world map. They choose **Pick a Country** or type a name in **Dish**, then click **Search** or press Enter.
2. Each page shows up to six dishes, with the dish name, country and a photo when available. **Prev** and **Next** move one page at a time. To jump to a page, the user enters its number and clicks **Apply**.
3. **Recipe** opens a **Dish Details** window with the name, country, instructions and an optional photo.

**Save dishes and find places to try them**

1. The user clicks a card's empty star (☆) to save the dish. Its filled star (★) removes it. Each saved dish appears once.
2. **View My Bucket List** opens the saved dishes. Each card shows a **Saved on** date, a **Recipe** button and a star to remove it.
3. **Find Restaurants Nearby** opens the restaurant search with the selected country, or the country of the first dish on the displayed page after a dish-name search, when available. To record eating a dish, the user returns to Home and opens **Add Stamp**.

**Alternative flows**

- No matching dishes: “No Dish Found!”
- The requested page is past the last page: the system reports the total, for example, “Out of scope! The overall pages are 2” for two pages.
- The dish search cannot reach the service: “Network error!”
- The list has no saved dishes: “Your bucket list is empty.”
- A change to the list cannot be saved: “Could not save your bucket list. Please try again.”
- The saved list cannot be opened: “Could not open your bucket list.”

</details>

<details>
<summary><b>Use Case 5: Find Restaurants Nearby</b> (Annie Shen)</summary>
<br>

**Search for places serving a country's cuisine**

1. The user opens **Find Restaurants Nearby** from Discover and checks the country. A country search carries over the selected country. A dish-name search carries over the first displayed dish's country when available.
2. The user enters an address, neighbourhood or building name and a radius in kilometres, then selects **Search**. Alternatively, they enter a radius and select **Use my location**.
3. The system finds the search centre and looks for restaurants tagged with the selected country's cuisine. For example, Japan matches Japanese cuisine, sushi and ramen. Results appear nearest first, with each restaurant's name, address, matching tags and distance in kilometres.

**Alternative flows**

- Typed search with a blank address: “Address cannot be empty.”
- Invalid radius: “Radius must be a number.” for non-numeric input, “Radius must be greater than 0.” for zero or a negative value, or “Radius cannot be more than 50 km.” above the limit.
- The address cannot be located: “Address not found.”
- Current location cannot be determined: “Couldn't determine your location. Try typing an address instead.”
- No cuisine tags for the country: “Nearby search isn't available for this country.”
- No results below the maximum radius: “No matching restaurants found. Try increasing the radius.”
- No results at 50 km: “No matching restaurants found within 50 km. Try a different address or country.”
- A request times out (up to 60 seconds for the restaurant search or 8 seconds for location lookup): “The search took too long. Please try again.”
- The service is busy: “The restaurant server is busy right now. Please try again in a minute.”
- The map service cannot be reached: “Couldn't reach the map service. Please try again later.”

**Notes**

- Results are cached for the session, so repeating the same search is faster.
- **Use my location** uses the user's IP address. The location is approximate (city-level) and can be wrong on a VPN or campus network.
- The country sets the cuisine, and the address sets the search area. Choosing Japan and entering a Toronto address finds Japanese restaurants in Toronto.

*This use case is for discovery only. It never creates stamps.*

</details>

### Complexity

What makes each use case more than a simple form:

| Use case | Complexity |
|---|---|
| UC1 · Account and Profile | **Keeping a passport linked to its owner.** A permanent user ID identifies the passport file, so changing a username preserves every stamp and deleting an account removes the correct file. The profile and exported card both use `ProfileStats`. The Java2D exporter measures text and shortens long names to fit the card. |
| UC2 · Stamp a Dish | **Searching while the user types.** Each keystroke restarts a 300 ms timer. When typing pauses, a `SwingWorker` looks up suggestions in the background so the form stays responsive. If the user keeps typing during a request, only the latest pending query runs next. |
| UC3 · View World Map | **Making each country clickable.** The app reads GeoJSON boundaries and projects them onto the screen, keeping the separate pieces of a `MultiPolygon` together as one country. It shades the shape by stamp count and uses `Path2D.contains` to identify a click. If the map data marks the two-letter flag code as missing, the app uses the Natural Earth identifier to look up the flag. |
| UC4 · Discover Dishes and Manage Bucket List | **Matching recipes to countries.** TheMealDB can label a dish with an area shared by several countries. Discover uses the dish's country name when supplied and accepts an area alone only if it maps to one country. Nearby restaurant search reuses the same mapping table to turn a country's area into OpenStreetMap cuisine tags. |
| UC5 · Find Restaurants Nearby | **Handling unreliable map services.** The app gives different messages when the restaurant service is busy (HTTP 429, 503 or 504), a request times out, or a service cannot be reached. It caches restaurant results for repeat searches and sorts matches by straight-line distance using the haversine formula. **Use my location** estimates the search centre from the user's IP address. |

---

## <a name="screenshots"></a>Screenshots

| **Log In** | **Home** | **Add Stamp** |
|:---:|:---:|:---:|
| <img src="docs/screenshots/login.png" alt="Log In with username and password fields" width="280"> | <img src="docs/screenshots/home.png" alt="Home screen after login with navigation to the passport features" width="280"> | <img src="docs/screenshots/add-stamp.png" alt="Poutine selected for a Canadian dish stamp with a five-star rating" width="280"> |
| **World Map** | **Discover Dishes** | **Bucket List** |
| <img src="docs/screenshots/world-map.png" alt="World map with Canada selected and four dish stamps in the side panel" width="280"> | <img src="docs/screenshots/discover.png" alt="Six Thai dishes shown in the Discover results" width="280"> | <img src="docs/screenshots/bucket-list.png" alt="Saved dishes with recipe buttons and the dates they were added" width="280"> |
| **Find Restaurants Nearby** | **Profile** | **Exported Stats Card** |
| <img src="docs/screenshots/find-restaurants.png" alt="Thai restaurants near Toronto listed by distance" width="280"> | <img src="docs/screenshots/profile.png" alt="Profile statistics and an expanded stamp list with Chicken Fried Rice selected" width="280"> | <img src="docs/screenshots/stats-card.png" alt="Exported passport card showing eight countries tried and sixteen dish stamps" width="280"> |

---

## <a name="api-usage"></a>API Usage

| API | Used for | Key | Called successfully |
|---|---|---|---|
| [TheMealDB](https://www.themealdb.com/api.php) | Add Stamp and Discover search by dish name with `search.php?s=` (UC2 and UC4). For a country search, Discover sends the country name to `filter.php?a=`, then fetches each recipe by ID with `lookup.php?i=` (UC4). | Free test key `1` | Yes |
| [Nominatim](https://nominatim.org/release-docs/latest/api/Search/) | Converts the address entered in Find Restaurants Nearby into coordinates (UC5). | None | Yes |
| [Overpass API](https://wiki.openstreetmap.org/wiki/Overpass_API) | Searches OpenStreetMap for restaurants within the chosen radius whose cuisine tags match the selected country (UC5). | None | Yes |
| [ip-api.com](https://ip-api.com/docs/api:json) | Estimates the search centre from the user's IP address when they select **Use my location** (UC5). | None | Yes |

**Bundled data (works offline)**

- [Country mapping](src/main/resources/country_mapping.json) lists 194 countries by three-letter code, with a display name, region and TheMealDB area label for each.
- [World map](src/main/resources/worldmap.geojson) contains the country boundaries drawn on the map. Its dataset name is `ne_110m_admin_0_countries` (Natural Earth's 1:110 million country boundaries).
- [Country flags](src/main/resources/flags/) are bundled PNGs. The two-letter files come from Flagpedia's public-domain 40 px set. The Somaliland and Northern Cyprus images come from Wikimedia Commons, with individual credits and licences in [SOURCES.txt](src/main/resources/flags/SOURCES.txt).

### The country mapping table

TheMealDB describes recipes by country or area, while OpenStreetMap restaurants use free-form cuisine tags. The country code connects the two. For example, selecting Italy in Discover searches for `Italy` and keeps recipes mapped to `ITA`. Selecting Italy in Find Restaurants Nearby searches for any of the three tags in its row below.

| Country | TheMealDB area | OpenStreetMap cuisine tags |
|---|---|---|
| Japan (`JPN`) | `Japanese` | `japanese`, `sushi`, `ramen` |
| Italy (`ITA`) | `Italian` | `italian`, `pizza`, `pasta` |
| Mexico (`MEX`) | `Mexican` | `mexican`, `tacos` |

- **Recipe matching.** Dish search uses the recipe's country name when supplied. If the name is blank, its area must identify exactly one country. Recipes without a match are skipped.
- **Cuisine tags.** The main tag is the area label in lowercase, with spaces replaced by underscores. The three areas above have extra tags, as does `Chinese`, which adds `dim_sum`. A blank or `unknown` area produces no tags.
- **Restaurant matching.** A restaurant can list several cuisines in one value. The app splits `italian;pizza` at the semicolon and checks each tag. Generic tags such as `burger` and broad regional tags such as `asian` do not identify a country in the mapping.
- **Continent coverage.** The profile and exported stats card use each country's region to count how many countries the user has tried out of the total for each continent.

---

## <a name="clean-architecture"></a>Clean Architecture

The use cases follow the same layering: dependencies point inward from the Swing screens and data adapters to interfaces owned by the use-case layer.

```mermaid
flowchart LR
    View --> Controller
    Controller -->|calls| Input["Input Boundary"]
    Interactor -. implements .-> Input
    Interactor -->|calls| Output["Output Boundary"]
    Presenter -. implements .-> Output
    Presenter -->|updates| VM["View Model"]
    View -->|observes| VM
    Interactor -->|uses| Port["Data Access Interface"]
    Data["Data Access (JSON files, APIs)"] -. implements .-> Port
    Interactor --> Entities
```

- Each use case defines the interfaces it needs. For example, `FilePassportDataAccessObject` implements eight use-case interfaces backed by the same per-user passport file.
- Interactors work with entities and use-case data. Swing widgets belong to the views, and the outer data adapters handle HTTP requests and JSON parsing.
- Running `cave verify` with [CAVE 1.1.0](https://www.npmjs.com/package/clean-architecture-visualizer) marked 16 of 17 modules as passing. It flagged three dependencies in `find_restaurants`: `presenter → entities`, `viewModel → entities` and `useCaseInteractor → dataAccess`.

---

## <a name="solid-principles"></a>SOLID Principles

| Principle | Where you can see it |
|---|---|
| Single responsibility (SRP) | `ProfileStats` calculates the figures used by both the profile and the exported card. `PngStatsExporter` handles the card layout and draws the PNG. |
| Open/closed (OCP) | To add caching, `AppBuilder` wraps `OverpassPlacesGateway` in `CachingPlacesGateway`. Both implement `PlacesGateway`, so the restaurant search and the Overpass query logic can stay the same. |
| Liskov substitution (LSP) | `LoginInteractorTest` supplies `InMemoryUserDataAccessObject` in place of the file-backed user store. The same login interactor checks credentials through `LoginUserDataAccessInterface` with either implementation. |
| Interface segregation (ISP) | `OpenProfileDataAccessInterface` exposes only `getPassport`, while `DeleteAccountPassportDataAccessInterface` exposes only `deletePassport`. Both are implemented by the same file store. |
| Dependency inversion (DIP) | `DiscoverDishesInteractor` depends on `DiscoverDishesDataAccessInterface`. The outer adapter `TheMealDbClient` implements that interface and handles the recipe service's HTTP and JSON details. |

---

## <a name="design-patterns"></a>Design Patterns

- **Adapter.** `TheMealDbClient` turns recipe responses into `Dish` objects. For nearby searches, `NominatimGeocodingGateway` turns address-search results into `Coordinates`, and `OverpassPlacesGateway` turns matching OpenStreetMap features into `Restaurant` objects.
- **Decorator.** `CachingPlacesGateway` wraps another `PlacesGateway`. It delegates the first search and reuses the results for the same location, radius and cuisine tags during the session.
- **Observer.** `LoginView` registers as a listener on `LoginViewModel`. When login fails, the presenter sets the error and the model notifies the view to display it. `ViewManager` listens to `ViewManagerModel` in the same way to switch screens.
- **Factory.** Sign-up calls `UserFactory` to create a user with a fresh ID. `TheMealDbClient` calls `DishFactory` to build a dish from the recipe fields and the mapped country code.

---

## <a name="data-persistence"></a>Data Persistence

| Local file | Contents |
|---|---|
| `data/users.json` | The permanent ID, username and password for each account on this computer. |
| `data/passports/{userId}.json` | One user's dish stamps and bucket list, including the date each dish was saved. |

Several people can share one installation. Signing in opens only that user's passport through the app. The filename uses a permanent ID, so changing a username preserves the stamps and saved dishes.

**Limitations**

Passwords are stored in plain text, so use a password you do not use elsewhere. Accounts and passports stay on the local computer. The app has no cross-device login or sync.

---

## <a name="running-the-app"></a>Running the App

Install a JDK (Java 11 or later) and Maven.

1. Clone the repository with `git clone https://github.com/annie-yts/food-passport.git`.
2. Open the cloned folder in IntelliJ IDEA as a Maven project. Select your JDK as the project SDK and let Maven download the dependencies in [pom.xml](pom.xml).
3. Run the `main` method in [app.Main](src/main/java/app/Main.java) with the project root as the working directory.
4. The app opens on **Log In**. On your first visit, click **Go to Sign Up** to create an account, then log in.

To run the test suite, open a terminal in the project root and run `mvn test`.

---

## <a name="code-quality"></a>Code Quality

- **Tests.** The project has 244 JUnit tests in [src/test/java](src/test/java/). Interactor tests use in-memory data access objects for accounts and fake services for restaurant searches, so those tests can run without network access.
- **Checkstyle.** The [team configuration](checkstyle.xml) uses the course's Google Checks with four-space indentation. A scan of production and test sources with Checkstyle 14.1.0 reported five import-order warnings in [PassportTest.java](src/test/java/entities/PassportTest.java).
- **Javadoc.** Public classes and methods use Javadoc to describe responsibilities, inputs and results. For example, the [dish search input boundary](src/main/java/use_case/discover_dishes/DiscoverDishesInputBoundary.java) documents what a caller supplies to request a page of recipes.
- **Pull requests.** Work starts from the latest `main` on a feature branch. The author makes small commits, resolves conflicts locally and opens a pull request. At least one teammate reviews it before merge, with feedback and decisions recorded on the PR. [Team Contract](TeamContract.md#git-workflow)

---

## <a name="team"></a>Team

| Member | GitHub | MVP use case |
|---|---|---|
| Arnab Karmokar | [@arnabkk](https://github.com/arnabkk) | UC1: Account and Profile |
| Brian Chang | [@bchang-7](https://github.com/bchang-7) | UC2: Stamp a Dish |
| Siyuan (Andy) Chen | [@SiyuanChen0709](https://github.com/SiyuanChen0709) | UC4: Discover Dishes and Manage Bucket List |
| Annie Shen | [@annie-yts](https://github.com/annie-yts) | UC5: Find Restaurants Nearby |
| All members | | UC3: World Map (shared) |

<details>
<summary><b>Design decisions</b></summary>

**Stamps and scope**

- A stamp records a dish from one country. A country counts as tried once the user has at least one stamp from it. UC2 creates stamps. UC5 helps users find places to try dishes.
- The team shares the world map, with contributions tracked through branches and pull requests. Dish stamping, discovery and nearby search share the country mapping table.
- UC1 groups login, account settings, profile statistics and export because they belong to the same account. Users share a PNG stats card through **Export**, replacing the earlier passport-comparison and export stretch stories.
- Badges remain a stretch goal.

**Storage and users**

- Local JSON files let several users share a computer while keeping separate passports linked to their permanent IDs.
- Cross-device login and sync are outside the MVP. Cloud authentication and remote storage remain possible future enhancements.

</details>

---

## <a name="acknowledgements"></a>Acknowledgements

Use Case 1's sign up, log in and log out are based on the CSC207 [ca-login example](https://github.com/annie-yts/ca-login). Source file headers identify the original work and describe the adaptations.

<details>
<summary><b>Files copied or adapted from ca-login</b></summary>

**Copied unchanged**

- `interface_adapter`: `ViewManagerModel`, `ViewManagerModelListener`
- `interface_adapter.login`: `LoginState`, `LoginViewModel`, `LoginViewModelListener`
- `interface_adapter.signup`: `SignupController`, `SignupState`, `SignupViewModelListener`
- `use_case.login`: `LoginInputData`, `LoginOutputData`
- `use_case.logout`: `LogoutInputBoundary`, `LogoutOutputBoundary`, `LogoutOutputData`, `LogoutUserDataAccessInterface`
- `use_case.signup`: `SignupInputBoundary`, `SignupInputData`, `SignupOutputBoundary`, `SignupOutputData`
- `view`: `ViewManager`

**Adapted**

- `entities`: `User` (added `userId` and setters), `UserFactory` (generates the `userId`)
- `app`: `AppBuilder`, `Main` (Home and Profile screens, `data/users.json`, opens on Log In)
- `data_access`: `FileUserDataAccessObject` (saves JSON instead of CSV, with a `userId`), `InMemoryUserDataAccessObject`
- `interface_adapter.login`: `LoginController`, `LoginPresenter` (go to Home; Go to Sign Up)
- `interface_adapter.logout`: `LogoutController`, `LogoutPresenter` (completed the lab's TODOs; clears the login screen)
- `interface_adapter.profile`: `ProfileState`, `ProfileViewModel`, `ProfileViewModelListener` (from `LoggedIn…`)
- `interface_adapter.signup`: `SignupPresenter` (clears the screen after sign up), `SignupViewModel` (labels, removed Cancel)
- `use_case.login`: `LoginInputBoundary`, `LoginOutputBoundary`, `LoginInteractor` (names empty fields; separate unknown-username and wrong-password messages), `LoginUserDataAccessInterface`
- `use_case.logout`: `LogoutInteractor`
- `use_case.signup`: `SignupInteractor` (names every empty field), `SignupUserDataAccessInterface`
- `view`: `LoginView`, `SignupView` (Enter key, popups, button changes, screens clear), `ProfileView` (from `LoggedInView`)

</details>

Map boundaries by [Natural Earth](https://www.naturalearthdata.com/). Flags from Flagpedia and Wikimedia Commons, with individual credits and licences in [flag sources](src/main/resources/flags/SOURCES.txt). Restaurant and address data [© OpenStreetMap contributors](https://www.openstreetmap.org/copyright).
