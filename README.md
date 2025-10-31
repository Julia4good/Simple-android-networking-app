# Simple-android-networking-app
A sample Android project that implements a client for a REST API. It uses HttpURLConnection for network requests in a background coroutine, org.json for parsing, and Jetpack Compose for the UI, following modern Android architecture with a ViewModel.

# Android Networking Tutorial

This project is a simple Android application that demonstrates how to make network requests and display the data in a Jetpack Compose UI. It's designed to help interns and new developers learn the fundamentals of Android networking.

## Features

- Fetches a list of posts from a public API (`https://jsonplaceholder.typicode.com/posts`).
- Displays the posts in a scrollable list using Jetpack Compose.
- Uses a ViewModel to manage the UI state and handle network requests.
- Shows a loading indicator while the data is being fetched.
- Displays an error message if the network request fails.
- Uses `HttpURLConnection` for making network requests, without any third-party libraries.

## HTTP Request and Data Exchange

The networking process is handled in `MyViewModel.kt` and can be broken down into the following steps:

1.  **Initiating the Request:**
    -   When the `MyViewModel` is initialized, it calls the `fetchPosts()` function.
    -   This function immediately sets the UI state to `Loading` to let the UI know that a network operation has started.

2.  **Background Thread:**
    -   A coroutine is launched using `viewModelScope.launch` to perform the network request on a background thread. This is crucial to avoid blocking the main UI thread.
    -   `withContext(Dispatchers.IO)` is used to switch to an I/O-optimized thread for the network call.

3.  **Making the Connection:**
    -   A `URL` object is created with the API endpoint.
    -   `url.openConnection()` is called to get an `HttpURLConnection` instance.
    -   The request method is set to `GET` to fetch data from the server.

4.  **Receiving the Data:**
    -   An `InputStreamReader` is wrapped in a `BufferedReader` to efficiently read the response from the server.
    -   `reader.readText()` reads the entire response as a single string.

5.  **Parsing the JSON:**
    -   The `parseJson()` function takes the raw JSON string and uses `org.json.JSONArray` to parse it into a list of `Post` data objects.
    -   Each JSON object in the array is manually converted into a `Post` object.

6.  **Updating the UI:**
    -   If the request and parsing are successful, the UI state is updated to `UiState.Success`, containing the list of posts.
    -   If any exception occurs during the process, the state is updated to `UiState.Error` with an error message.

This entire process ensures that the app remains responsive while fetching data and that the UI always reflects the current state of the network operation.

## How to Run the Project

1.  **Clone the Repository:**

    ```bash
    git clone <repository-url>
    ```

2.  **Open in Android Studio:**

    -   Open Android Studio.
    -   Select **File > Open** and navigate to the cloned project directory.

3.  **Run the App:**

    -   Connect an Android device or start an emulator.
    -   Click the **Run** button (or press **Shift + F10**).

## How to Push to GitHub

1.  **Enable Version Control Integration:**

    -   In Android Studio, go to **VCS > Enable Version Control Integration**.
    -   Select **Git** from the dropdown and click **OK**.

2.  **Create a GitHub Repository:**

    -   Go to [GitHub](https://github.com) and create a new repository.

3.  **Add a Remote:**

    -   In Android Studio's terminal, add a remote that points to your new repository:

        ```bash
        git remote add origin <repository-url>
        ```

4.  **Commit and Push:**

    -   Open the **Commit** tool window (**View > Tool Windows > Commit**).
    -   Select the files you want to commit, add a commit message, and click **Commit**.
    -   Push your changes to the remote repository:

        ```bash
        git push -u origin main
        ```
