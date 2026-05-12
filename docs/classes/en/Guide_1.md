# Class Description: Guide_1

## 1. General Information
*   **Class Name:** `Guide_1`
*   **Type:** Activity
*   **Purpose:** Displays the guide text in a list format. This is the first version of the guide's interface implementation.
*   **Interaction:** Uses `Guide1Adapter` to populate the list with data and `RecyclerView` to display it.

## 2. Variables (Class Fields)
There are no global class fields in this class; all objects are created locally within methods.

## 3. Methods
### Method Name: `onCreate`
*   **Method Type:** `protected`
*   **Return Value:** `void`
*   **Parameters:** `Bundle savedInstanceState`
*   **Logic Description:**
    1.  Sets the layout to `activity_guide1.xml`.
    2.  Locates the `RecyclerView` component (a smart list).
    3.  Sets a `LinearLayoutManager`, which tells the list: "Arrange items one under another vertically."
    4.  Creates a `Guide1Adapter` object (the intermediary between data and screen).
    5.  Links the adapter to the list.
*   **When called:** When the user opens the screen.

## 4. Lifecycle
*   **`onCreate()`**: The main configuration point. Here, the list is created and configured.

## 5. Interface Interaction (UI)
*   Uses `RecyclerView` — a special component for displaying large lists that saves memory by reusing created elements.
*   Connected via `findViewById(R.id.guide_recycler_view)`.

## 6. Interaction with other components
*   Instantiates `Guide1Adapter`, passing the current context to it.

## 7. General Logic
The class prepares the "canvas" (RecyclerView) and hires an "artist" (Adapter) to paint the parts of the guide on this canvas.

## 8. Simplified Explanation
**In simple words:**
This is like an **empty bookshelf** (`RecyclerView`). The `Guide_1` activity itself only places this shelf in the room. To make books with text appear on the shelf, it calls an assistant (`Adapter`), who brings books from the storage room and arranges them in order.
