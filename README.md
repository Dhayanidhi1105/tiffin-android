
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



---

# Task 3 – Release Notes

## Tiffin Android App – Release Notes

### 1. Testing Performed

I tested the application on a Pixel 8 Android emulator and a physical Redmi device to check how the application works in different environments.

During testing, I verified the following:

- Checked whether all 12 kitchens were displayed correctly.
- Opened kitchen details and verified the weekly menu.
- Checked whether the Paywall appeared on the third app launch.
- Verified that clicking the Subscribe button opened the Paywall.
- Completed the simulated ₹1 trial purchase and checked whether the paid status was saved.
- Tested the application after screen rotation.
- Force-stopped and reopened the application to verify that the subscription status was retained.
- Checked analytics events in Android Studio Logcat.

### 2. Handling a Production Issue

If a critical issue occurs after release, especially at 11 PM, I would first check the application logs and crash reports to understand what went wrong.

For example, if users are unable to complete the subscription process, I would try to reproduce the issue and identify its root cause.

If the issue affects many users and cannot be fixed immediately, I would inform the team and recommend rolling back to the previous stable version. After identifying and fixing the problem, I would test the changes before releasing an updated version.

### 3. Next Three Features

**1. Real Payment Integration**

I would integrate a secure payment solution so users can purchase subscriptions and manage their payments.

**2. Delivery Slot Selection**

I would allow subscribed users to choose convenient delivery times for their daily tiffin.

**3. Search and Filters**

I would add search and filter options to help users find kitchens based on cuisine, price, rating, and food preference.

These features would improve the application's usability and make the ordering experience more convenient.


# Task 4 – AI Usage Reflection

### 1. How much of the code was AI-assisted?

Approximately 50–70% of the development was AI-assisted. I used AI mainly to understand concepts, get implementation suggestions, debug issues, and improve the code structure. I reviewed the suggestions and tested the implementation before using them in the project.

### 2. What was the most useful prompt you gave AI?

One of my most useful prompts was:

"I am developing an Android application using Kotlin and Jetpack Compose with MVVM architecture. Help me build the application step by step. Before suggesting code, explain the purpose of each component, why it is needed, and how it connects with the other layers. Follow Android development best practices, keep the implementation simple and maintainable, and help me understand the code rather than just providing a solution. Also, review potential issues and suggest improvements where necessary."

This helped me understand how to structure the kitchen list screen, use ViewModel for managing UI data, and connect the UI with the application logic.

### 3. Did AI make any mistakes? How did you identify and fix them?

Yes. During development, AI suggested an implementation that did not properly preserve the selected kitchen when the Activity was recreated.

I noticed the issue while testing screen rotation. I reviewed the state-handling logic and updated it to use `rememberSaveable` for the selected kitchen ID. I then tested the application again to check that the selected kitchen was restored correctly.

### 4. What did you implement or verify yourself?

I personally tested the application on both the Android emulator and a physical Redmi device. I checked the kitchen listing, kitchen details, subscription flow, and application behaviour after screen rotation and reopening.

I also verified the analytics events in Android Studio Logcat to make sure the expected events were being recorded.

Using AI helped me work faster, but testing the application and checking whether the suggested implementation actually worked were my responsibilities.
