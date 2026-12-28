
# Task 2 – Code Review

After going through the given code, I found four issues that could affect the application's functionality, performance, and security.

### 1. Incorrect State Management

**Issue:** The code uses `mutableListOf()` to store kitchen details. This is a normal Kotlin list, so Jetpack Compose does not automatically detect changes made to it.

**Impact:** Even after adding kitchen data, the UI may not update to display the new information.

**Improvement:** Use `mutableStateListOf()` or `StateFlow` so Compose can observe changes and update the UI.

### 2. List Gets Recreated During Recomposition

**Issue:** The `items` list is created inside the Composable function. When recomposition happens, a new empty list is created.

**Impact:** Previously loaded kitchen data may be lost, and users may see an empty list.

**Improvement:** Keep the kitchen data in a ViewModel or use `remember` to preserve local state across recompositions.

### 3. API Key Exposed in Source Code

**Issue:** The API key is directly written inside the application code. Anyone who gets access to the APK could potentially extract it.

**Impact:** Someone could misuse the API key and make unauthorized requests, which could lead to security problems or unexpected costs.

**Improvement:** Sensitive API keys should be kept on a secure backend server instead of being directly included in the Android application.

### 4. Network Request on the Main Thread

**Issue:** `URL.readText()` performs a blocking network request. Using it inside `LaunchedEffect` does not automatically move the operation to a background thread.

**Impact:** If the network is slow, the application may become unresponsive while waiting for the server.

**Improvement:** Use Kotlin Coroutines with `Dispatchers.IO` to perform network operations without blocking the main thread.

### My Approach to Improving the Code

I would move the data-loading logic into a ViewModel and use a Repository to handle data retrieval. I would expose the kitchen list using `StateFlow` so the UI can observe updates. I would also add loading and error states to give users proper feedback when data is being loaded or when something goes wrong.

This would make the application more reliable, secure, and easier to maintain.
