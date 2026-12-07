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
