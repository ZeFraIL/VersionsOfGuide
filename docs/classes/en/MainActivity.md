# Class Description: MainActivity

## 1. General Information
*   **Class Name:** `MainActivity`
*   **Type:** Activity
*   **Purpose:** The main entry point of the application. it acts as a "control panel" or menu from which the user can navigate to different versions of the guides.
*   **Interaction:** Starts other Activities (from `Guide_1` to `Guide_10`) using the `Intent` mechanism.

## 2. Variables (Class Fields)
| Name | Type | Purpose | Where is it used |
| :--- | :--- | :--- | :--- |
| `guide_1` ... `guide_10` | `Button` | Buttons to navigate to the corresponding guide screens. | In `onCreate` to find them in the layout and set listeners. |
| `context` | `Context` | Holds information about the application environment. | Used to create `Intent` objects. |

## 3. Methods
### Method Name: `onCreate`
*   **Method Type:** `protected`
*   **Return Value:** `void`
*   **Parameters:**
    | Name | Type | Description |
    | :--- | :--- | :--- |
    | `savedInstanceState` | `Bundle` | Saved state of the screen (for restoration after rotation, etc.). |
*   **Logic Description:**
    1.  Calls the parent class's `onCreate`.
    2.  Enables "Edge-to-Edge" mode (full-screen design).
    3.  Sets the visual layout to `activity_main.xml`.
    4.  Configures padding for system bars (status bar, navigation).
    5.  Initializes the `context` variable.
    6.  Locates all buttons by their IDs and attaches `OnClickListener` to them.
*   **When called:** When the application is first launched or the screen is created.
*   **Important to understand:** This is where the buttons are "brought to life." If `setOnClickListener` is missed, the button will be just a static image.

## 4. Lifecycle (Activity)
*   **`onCreate()`**: Called during creation. This is where we link code to XML and set up the logic.
*   **`onStart()`, `onResume()`**: (Standard versions used) The screen becomes visible and active.

## 5. Interface Interaction (UI)
*   Uses `Button` elements.
*   Connected via `findViewById(R.id.name)`.
*   Handles Click events (`setOnClickListener`).

## 6. Interaction with other components
*   Uses `Intent` — a special message to the system requesting to open another screen. Example: `new Intent(context, Guide_1.class)`.

## 7. General Logic
The user sees a list of buttons. Upon clicking any button, `MainActivity` identifies which class (screen) needs to be opened and instructs the system to start it.

## 8. Simplified Explanation
**In simple words:**
Imagine this is the **main lobby of a hotel**. In the lobby, there are many doors (buttons), each labeled "Tour 1," "Tour 2," and so on. `MainActivity` is the concierge standing in the lobby. When you walk up and press the "Tour 1" button, the concierge opens the correct door and sends you to the corresponding room (`Guide_1`).
