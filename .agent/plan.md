# Project Plan

Lab12_Networking: An Android application written in Java that fetches data from a REST API (JSONPlaceholder) using HttpURLConnection, parses the JSON response, and displays the title of the first post.

## Project Brief

# Project Brief: Lab12_Networking

## Features
- **REST API Integration:** Performs a network GET request to the JSONPlaceholder API using `HttpURLConnection` to fetch remote post data.
- **Manual JSON Parsing:** Processes the raw API response using the `org.json` library (`JSONObject` and `JSONArray`) to extract the title of the first post.
- **Asynchronous Execution:** Utilizes background threading (e.g., `ExecutorService`) to handle network operations without blocking the UI thread.
- **Dynamic View Update:** Programmatically updates an XML-defined `TextView` with the fetched data once the network operation is complete.

## High-Level Technical Stack
- **Language:** Java
- **UI Framework:** Android View System (XML Layouts)
- **Networking:** `HttpURLConnection`
- **JSON Processing:** `org.json` (Standard Java/Android JSON library)
- **Concurrency:** `ExecutorService` and `Handler` (for background tasks and UI thread communication)

## Implementation Steps
**Total Duration:** 18m 14s

### Task_1_Setup_Layout_Permissions: Configure AndroidManifest.xml for internet access and create the activity_main.xml layout with a TextView to display the post title and a ProgressBar.
- **Status:** COMPLETED
- **Updates:** Successfully added INTERNET permission to AndroidManifest.xml. Created activity_main.xml with a TextView (post_title_text) and a ProgressBar (loading_progress). Migrated the project from Kotlin/Compose to Java/View-based system, including updating build.gradle.kts and creating MainActivity.java. The project builds successfully.
- **Acceptance Criteria:**
  - INTERNET permission added to manifest
  - activity_main.xml created with TextView and ProgressBar
  - Project builds successfully
- **Duration:** 10m 2s

### Task_2_Networking_And_Parsing: Implement a Java utility class to fetch data from 'https://jsonplaceholder.typicode.com/posts' using HttpURLConnection and parse the JSON response to extract the title of the first post using org.json.
- **Status:** COMPLETED
- **Updates:** Successfully implemented NetworkUtils.java with fetchFirstPostTitle() method using HttpURLConnection and org.json. Added necessary imports and error handling for IOException and JSONException. Verified that the class compiles and is designed to be called from a background thread. Project builds successfully.
- **Acceptance Criteria:**
  - Java networking logic implemented
  - JSON parsing correctly extracts the first post title
- **Duration:** 24s

### Task_3_MainActivity_Integration: Replace/Implement MainActivity.java to trigger the networking task using ExecutorService and update the UI TextView with the result via a Handler on the UI thread.
- **Status:** COMPLETED
- **Updates:** Successfully implemented MainActivity.java to trigger the networking task using ExecutorService and updated the UI TextView with the result via a Handler on the UI thread. Managed loading state with a ProgressBar and included error handling for network/parsing issues. The project builds successfully.
- **Acceptance Criteria:**
  - MainActivity uses ExecutorService for background work
  - UI is updated on the main thread using Handler
  - App displays the fetched title on startup
- **Duration:** 23s

### Task_4_M3_Styling_And_EdgeToEdge: Refine the UI by applying a Material Design 3 theme, enabling Edge-to-Edge display, and implementing a vibrant, energetic color scheme.
- **Status:** COMPLETED
- **Updates:** Successfully refined the UI by applying a Material Design 3 theme, enabling Edge-to-Edge display, and implementing a vibrant, energetic color scheme. Defined a comprehensive color scheme in colors.xml for light and dark modes. Updated themes.xml to use Theme.Material3.DayNight.NoActionBar. Updated activity_main.xml with Material 3 components (MaterialToolbar, MaterialCardView, MaterialTextView, CircularProgressIndicator, ExtendedFloatingActionButton). Enabled Edge-to-Edge display in MainActivity and handled system bar insets. Project builds successfully.
- **Acceptance Criteria:**
  - App uses Material 3 theme and components
  - Edge-to-Edge display is enabled
  - Color scheme matches vibrant/energetic requirements
- **Duration:** 5m 25s

### Task_5_Run_And_Verify: Build and run the application to verify stability and requirement alignment. Ensure the API data is correctly displayed and the app follows M3 guidelines.
- **Status:** COMPLETED
- **Updates:** Successfully verified the application for stability and requirement alignment. The app correctly fetches the first post title from the JSONPlaceholder API using HttpURLConnection and parses it using org.json. Asynchronous execution is handled via ExecutorService and Handler. The UI follows Material Design 3 guidelines, implements Full Edge-to-Edge display, and uses a vibrant color scheme for light and dark modes. Verified that the app builds and runs without crashes. Final summary report generated.
- **Acceptance Criteria:**
  - App does not crash
  - API data (first post title) is displayed correctly
  - Build passes and all requirements met
- **Duration:** 2m

