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

### Use Case 1: Account and Profile
This use case covers everything tied to the user's account: authentication, account settings, and the profile page with stats.

**Main flow: sign up and log in**
1. On launch, the user sees the Log In screen, with a **Go to Sign Up** button.
2. To sign up, the user enters a username, a password, and the password again (Confirm Password). The system checks that every field is filled in, the passwords match, and the username is free, then creates a `User` with a new user ID. Their passport starts empty and is saved the first time they stamp a dish.
3. To log in, the user enters their username and password (pressing Return also logs in). The system checks the password and opens the Home screen, which shows who is logged in and has buttons for **Add Stamp**, **World Map**, **Discover**, **Profile** and **Log Out**.
4. The user clicks **Log Out** on the Home screen to return to the Log In screen.

**Main flow: profile and stats**
1. From the Home screen, the user opens their Profile.
2. The system shows their username and calculates: countries tried / total, % per continent, dish stamps per month, and **Your ratings**: every tried country ranked by average rating, with how many stamps each has.
3. The system shows **Your stamps**: each tried country, expandable to its stamps (e.g. "Biryani · Nov 3"). Selecting a stamp shows its details (date, place, restaurant, rating, notes) next to the tree.
4. To delete a stamp, the user selects it and clicks **Delete stamp**, then confirms in a popup. The system removes the stamp from the passport and refreshes the profile. If it was the country's only stamp, the country no longer counts as tried.
5. The user clicks **Export**. The system generates a stats card (username, countries tried and % of the world, continent coverage, top 3 rated countries, stamps over the last 5 months, latest new country) and saves it as a new PNG image the user can send to friends.

**Main flow: account settings** (from the Profile)
- **Change username:** user enters a new username. The system checks it's free and saves it. The user ID stays the same, so the passport is unaffected.
- **Change password:** user enters their current password and a new one (twice). The system verifies the current password, then saves the new password.
- **Delete account:** a note warns that all data, including the passport, is permanently deleted. The user types their username and password, then confirms in an "Are you sure?" popup. The system deletes the user from `data/users.json`, deletes their passport file, and returns to the Log In screen.

**Alternative flows**
- Any field left empty (sign up, log in or account settings) → a popup names every empty field, e.g. "Username and Password cannot be empty.", and nothing is saved.
- Passwords don't match (sign up) → "Passwords don't match." is shown and nothing is saved.
- Username already taken (sign up or change username) → "Username is already taken." is shown and nothing is saved.
- Unknown username at log in → "Username does not exist." is shown.
- Wrong password at log in → "Incorrect password." is shown.
- Wrong current password (change password) or wrong username/password (delete account) → error is shown and nothing changes.
- User says No to the "Are you sure?" popup → nothing is deleted.
- User cancels the "Delete this stamp?" popup → the stamp is kept.
- New user with no stamps → the profile shows an empty state with a prompt to stamp a first dish. Export is disabled.
- Image can't be saved (e.g. no write permission) → error is shown and the profile stays open.

### Use Case 2: Stamp a Dish
**Main flow**
1. User opens "Add Stamp" and types a dish name.
2. System searches TheMealDB and suggests matching dishes, each with its country (from the dish's area, via the mapping table).
3. User picks a suggestion, then enters date, place type (home / restaurant / travel / other), rating (1–5), and notes. When the place is **Restaurant**, a **Restaurant Name** field appears.
4. System saves a dish stamp and updates the passport.
5. If this is the user's first dish from that country, the system shows "New country: Ethiopia!".

**Alternative flows**
- Dish not found → user enters the dish name themselves and picks its country from a list.
- Dish's area doesn't map to a country → user picks the country from a list.
- Missing or invalid fields (no country, rating out of range, future date) → error is shown and nothing is saved.
- API unavailable → user can still stamp a dish they type in, with a manually picked country.

*This is the only use case that creates stamps.*

### Use Case 3: View World Map
**Main flow**
1. User opens the Map view.
2. System draws world country borders and shades each country by number of dish stamps (0, 1, 2–4, 5+).
3. User clicks a country.
4. System shows a side panel with the flag, name, region, number of dishes tried, average rating, first-tried date, last-tried date, and the list of dish stamps.
5. Click **Discover Dishes** next to **Back to Home** to open the Discover Dishes use case with the input country setting as what user selects in the WorldMap.

**Alternative flows**
- Click lands on ocean → nothing happens.
- Country with no stamps → the panel shows "Not tried yet".

### Use Case 4: Discover Dishes and Manage Bucket List
**Main flow**
1. From Home, open **Discover**, or choose **Discover Dishes** on the world map. Select a country or enter a dish name, then click **Search**.
2. Discover shows up to six matching dishes per page. Each card displays the dish name, country and photo when available.
3. Choose **Recipe** to read the instructions, or click the star to save the dish.
4. Open **View My Bucket List** to see saved dishes and the date each was added. Each saved card offers the recipe and a star to remove it.
5. To record a dish you have eaten, return to Home and open **Add Stamp**.

From the Discover screen, choose **Find Restaurants Nearby** to open Use Case 5.

**Alternative flows**
- If a country or dish-name search returns no matching dishes, Discover shows **No Dish Found!**
- An empty star (☆) saves the dish. Each saved dish appears once in the list. Click its filled star (★) to remove it.

### Use Case 5: Find Restaurants Nearby
**Main flow**
1. Open **Find Restaurants Nearby** from Discover. A country search carries over the selected country. A dish-name search carries over the country of the first dish shown, if available. Confirm or change the country, then either:
    - enter an address/neighbourhood/building name and a radius in km and click **Search**, or
    - enter a radius and click **Use my location** to search near the user's approximate current location.
2. System finds the search centre. For a typed address, it geocodes the address (Nominatim).
3. System uses the mapping table to get the OSM cuisine tags for that country (e.g. Japan → `japanese`, `sushi`, `ramen`), then queries OpenStreetMap (Overpass) for restaurants with any of those tags.
4. System lists results sorted by distance, with name, address, matching tags, and distance in km.

**Note**
Searches wait up to 60 seconds for Overpass. Results are cached in memory for the session, so repeating the same search (same location, radius, and country) is faster. **Use my location** is based on the user's IP address, so it is only approximate (city-level) and can be wrong on a VPN or a campus network. The country dropdown still sets the cuisine, so choosing Japan near Toronto finds Japanese restaurants in Toronto.

**Alternative flows**
- Address left empty (typed search) → "Address cannot be empty." This does not apply to **Use my location**.
- Radius is not a number → "Radius must be a number."
- Radius is not a positive number → "Radius must be greater than 0."
- Radius over 50 km → "Radius cannot be more than 50 km."
- Address not found (typed search) → "Address not found."
- Current location can't be determined (**Use my location**) → "Couldn't determine your location. Try typing an address instead."
- No matching results in range (radius under 50 km) → "No matching restaurants found. Try increasing the radius."
- No matching restaurants at the 50 km maximum → "No matching restaurants found within 50 km. Try a different address or country."
- Country has no mapped OSM tags → system says nearby search isn't available for that country.
- Overpass or the location service takes too long (over about 60 seconds, about 8 seconds for the location lookup) → "The search took too long. Please try again."
- Overpass or the location service is busy (HTTP 429, 503, or 504) → "The restaurant server is busy right now. Please try again in a minute."
- Nominatim, Overpass, or the location service can't be reached for any other reason → "Couldn't reach the map service. Please try again later."

*This use case is for discovery only. It never creates stamps.*

---

## <a name="screenshots"></a>Screenshots

<!-- To be filled in a later step. -->

---

## <a name="api-usage"></a>API Usage

| API                 | Docs                                                  | Used for                                                               | Key? | Called successfully? |
|---------------------|-------------------------------------------------------|------------------------------------------------------------------------|---|---|
| TheMealDB           | https://www.themealdb.com/api.php                     | Dish-name search (UC2 and UC4), country filter and recipe lookup (UC4) | Free test key `1` (education use) | ✓ |
| Nominatim (OSM)     | https://nominatim.org/release-docs/latest/api/Search/ | Address → coordinates (UC5)                                            | None (read its usage policy) | ✓ |
| Overpass API (OSM)  | https://wiki.openstreetmap.org/wiki/Overpass_API      | Nearby restaurants with matching `cuisine=*` tags (UC5)                | None | ✓ |
| ip-api.com          | https://ip-api.com/docs/api:json                      | Approximate current location from IP address (UC5)                     | None | ✓ |

**Notes**
- TheMealDB's multi-ingredient filter and some listings are premium-only; we only use free endpoints.
- World borders are drawn from a bundled GeoJSON file (e.g. Natural Earth, public domain) using Java2D.
- Country names and regions come from the bundled `src/main/resources/country_mapping.json`, and country flags are bundled images in `src/main/resources/flags` (their sources are listed in `flags/SOURCES.txt`). No API is called for them.

### Country Mapping Table

Our two food data sources classify food differently. TheMealDB labels each dish with an *area* (e.g. `Japanese`, `Mexican`). OpenStreetMap labels each restaurant with free-form *cuisine tags* (e.g. `sushi`, `italian;pizza`, `ice_cream`). Neither source knows about the other, so we use our own **country mapping table** to translate both into one shared list of countries. Tags we can't map confidently to a country (e.g. `ice_cream`, `burger`) are excluded.

The app loads `src/main/resources/country_mapping.json` once at startup, so the country lists work offline. Use Cases 1, 2, 4 and 5 share it: Use Case 1 reads each country's region for continent coverage (profile and export), Use Case 2 uses it for the country list and to turn a dish's area into a country, Use Case 4 uses it for the country picker and dish search, and Use Case 5 uses it for the country dropdown and the cuisine tags. Use Case 3 (the world map) does not use it.

In Use Case 4, the picker displays country names and passes ISO 3166-1 alpha-3 codes to dish search. For a country search, the adapter sends the country name to `filter.php?a=` (for example, `Italy` for `ITA`), looks up each matching recipe by ID, and keeps recipes mapped to the requested country. Update the bundled file when TheMealDB adds countries. [TheMealDB area list](https://www.themealdb.com/api/json/v1/1/list.php?a=list)

Nearby restaurant search (Use Case 5) builds the OSM cuisine tags for a country like this. The main tag is the country's TheMealDB area from `country_mapping.json`, lowercased, with spaces replaced by underscores (`Japanese` becomes `japanese`). A few areas also get extra hard-coded tags: `japanese` adds `sushi` and `ramen`, `italian` adds `pizza` and `pasta`, `chinese` adds `dim_sum`, and `mexican` adds `tacos`. A country whose area is blank or `unknown` gets no tags, so nearby search isn't available for it. The table below shows some examples.

| Country | TheMealDB area | OSM cuisine tags |
|---|---|---|
| JPN (Japan) | `Japanese` | `japanese`, `sushi`, `ramen` |
| MEX (Mexico) | `Mexican` | `mexican`, `tacos` |
| ITA (Italy) | `Italian` | `italian`, `pizza`, `pasta` |
| … | … | … |

**Rules**
- Several countries can share a TheMealDB area label. Dish search uses the meal's country name when present. An area label alone identifies a country only if the mapping is unique. UC4 skips dishes without a mapped country.
- An OSM tag maps to a country only if it clearly belongs to that country's food. Generic tags (`burger`, `ice_cream`, `coffee_shop`) and broad regional ones (`asian`, `middle_eastern`) are left out.
- OSM tags can list several values (`italian;pizza`). We split them and match each value.

---

## <a name="clean-architecture"></a>Clean Architecture

- Each external API sits behind an interface in the use-case layer. TheMealDB is reached through `DiscoverDishesDataAccessInterface` (Use Case 4) and `SearchDishApiAccessInterface` (Use Case 2), both implemented by `TheMealDbClient`. Use Case 5 uses `GeocodingGateway`, `PlacesGateway` and `LocationGateway` for the three map services, and `CountryMappingGateway` for the country mapping table. Interactors never see HTTP or JSON.
- Persistence goes through data access interfaces defined in the use-case layer, with separate ones for each use case (for example `StampDishDataAccessInterface`, `OpenProfileDataAccessInterface` and `BucketListDataAccessInterface`). `FilePassportDataAccessObject` implements 8 of these interfaces and saves each passport as a local JSON file. User accounts and passport data are stored locally, with each user's passport associated with a unique user ID. This follows the Dependency Inversion Principle, allowing the storage implementation to be replaced in the future without modifying the core use cases.

### Hard parts we chose on purpose (where the rigour is)
<!-- To be replaced by the Complexity table in a later step. -->
1. **Connecting two classification systems:** TheMealDB areas and OSM cuisine tags have no common key. The mapping table and its rules (what to include, what to exclude, splitting multi-value tags) are our own design, and they're what link UC2, UC4 and UC5.
2. **Map rendering:** parsing GeoJSON, projecting it onto the screen, colouring countries, and detecting which country was clicked (`Path2D.contains`).
3. **Statistics:** coverage per continent, rating aggregates, and the country → dish tree. Regions come from `country_mapping.json`.
4. **Testability:** every interactor can be unit-tested with fake gateways and an in-memory DAO, with no network needed.

---

## <a name="solid-principles"></a>SOLID Principles

<!-- To be filled in a later step. -->

---

## <a name="design-patterns"></a>Design Patterns

- **Adapter:** each gateway translates an external API's format (TheMealDB areas, OSM `cuisine` tags) into our own `Dish` and `Restaurant` Entities, using the mapping table.
- In Use Case 5, NominatimGeocodingGateway, IpLocationGateway, and OverpassPlacesGateway implement GeocodingGateway, LocationGateway, and PlacesGateway. FindRestaurantsInteractor depends only on those interfaces, so it is tested with fake gateways and no network.
- **Decorator:** `CachingPlacesGateway` wraps `OverpassPlacesGateway` and remembers results in memory for the current session, so repeating the same search doesn't call Overpass again. This cuts API calls and respects OSM usage limits. The cache is cleared when the app closes.
- **Observer:** each screen registers as a listener on its view model (for example `LoginViewModelListener` and `ProfileViewModelListener`) and redraws when the presenter updates the state. `ViewManager` listens to `ViewManagerModel` in the same way to switch screens, and `WorldMapView` registers a listener on `WorldMapViewModel`. The world map and the profile don't listen for new stamps: they reload from the passport each time they are opened.
- **Strategy (stretch):** each badge rule is its own class, so adding a badge doesn't touch existing code.

---

## <a name="data-persistence"></a>Data Persistence

Food Passport uses local JSON files for user authentication and passport data storage.

The application supports multiple independent users on a single shared computer. Each user can sign up, log in, and access their own passport, dish stamps, and bucket list (see Use Case 1).

- `data/users.json`: Stores user IDs, usernames, and passwords.
- `data/passports/{userId}.json`: Stores each user's dish stamps and bucket-list items.
- Each user's data is associated with a unique user ID.
- Users can only access their own passport through the application.

**Limitations**

- User accounts and passport data are stored locally.
- Passwords are stored in plain text, so users shouldn't reuse a password from another account.
- Cross-device login and data synchronization are not supported in the MVP.
- Cloud-based authentication and remote data storage may be considered in future development.

---

## <a name="running-the-app"></a>Running the App

<!-- To be filled in a later step. -->

---

## <a name="code-quality"></a>Code Quality

<!-- To be filled in a later step. -->

---

## <a name="team"></a>Team

### Team Members
- Arnab Karmokar
- Brian Chang
- Annie Shen
- Siyuan (Andy) Chen

### Minimal Viable Product (MVP)

| Team Member | MVP Use Case |
|-------------|--------------|
| Arnab Karmokar | Use Case 1: Account and Profile |
| Brian Chang | Use Case 2: Stamp a Dish |
| Siyuan (Andy) Chen | Use Case 4: Discover Dishes and Bucket List |
| Annie Shen | Use Case 5: Find Restaurants Nearby |
| All members (shared) | Use Case 3: View World Map |

*Use Case 3 has no single lead. The whole team builds it together, and each contribution is tracked through its own branch and PR.*

*Use Case 1 is the largest, since it owns login (adapted from the course's `ca-login` example), account settings, the profile, and stats. The country mapping table is shared, since Use Cases 2, 4 and 5 all depend on it.*

### Design decisions

*Stamps and scope*
- Stamps are **dish stamps**. A country is "tried" if it has at least one dish stamp.
- Each dish belongs to exactly one country, via the mapping table.
- Only Use Case 2 creates stamps. Use Case 5 is discovery only.
- Badges moved to stretch goals to keep the MVP realistic.
- Login, account settings, the profile, stats and export are all one use case (Use Case 1), since they're all account information.
- Sharing is the profile's Export option (a stats card saved as a PNG), replacing the earlier "compare passports" and "export" stretch stories.

*Storage and users*
- Local JSON is used for both user authentication and passport persistence.
- The application supports multiple users on a single shared computer, each with an independent passport linked by their unique user ID.
- Cross-device login and data synchronization are outside the scope of the MVP. Cloud-based authentication and a remote database may be considered as future enhancements.

---

## <a name="acknowledgements"></a>Acknowledgements

Use Case 1's sign up, log in and log out are based on the CSC207 **ca-login** example (https://github.com/annie-yts/ca-login). Each file says at the top whether it was copied or adapted, and what changed.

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