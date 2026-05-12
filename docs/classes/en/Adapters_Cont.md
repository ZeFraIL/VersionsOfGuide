# Additional Adapters Description: Guide2PageAdapter, Guide3Adapter, Guide4Adapter

## 1. General Information
All these classes are **Adapters**. Their shared task is to take raw data (text files from the `raw` folder) and transform them into visual elements on the screen.

### Guide2PageAdapter
*   **Type:** `RecyclerView.Adapter` (used with `ViewPager2`).
*   **Purpose:** Creates pages for vertical scrolling. Each page is a separate step of the guide.

### Guide3Adapter
*   **Type:** `RecyclerView.Adapter`.
*   **Purpose:** Creates horizontal cards that "snap" to the center of the screen.

### Guide4Adapter
*   **Type:** `BaseExpandableListAdapter`.
*   **Purpose:** A special adapter for a two-level list (group + child content).

## 2. Variables (Class Fields)
| Name | Type | Purpose |
| :--- | :--- | :--- |
| `context` | `Context` | To access resources (`raw` files). |
| `guideParts` | `List<String>` | List of loaded guide texts. |
| `initialFontSize` | `float` | Base font size for display. |

## 3. Key Methods
### `loadGuideParts` (in all adapters)
*   **What it does:** Reads text files from `res/raw` using `InputStream` and `BufferedReader`.
*   **Why:** So that data is not hardcoded but loaded from resources.

### `onBindViewHolder` (Guide2 & Guide3) / `getChildView` (Guide4)
*   **What it does:** Links data to specific UI elements (text fields).
*   **Interactive:** Inside these methods, a `SeekBar` is configured. When the user moves the slider, the `textSize` changes in real-time.

## 7. General Logic
These adapters act as **translators**. The app says: "I have file number 3," and the adapter translates that into: "Okay, I'll create a card, put the text from file 3 in it, and add a slider for font adjustment."

## 8. Simplified Explanation
**In simple words:**
Imagine you have **different sets of picture frames**.
*   `Guide2PageAdapter` represents frames for a large wall calendar flipped top-to-bottom.
*   `Guide3Adapter` represents frames for a photo album flipped sideways.
*   `Guide4Adapter` represents folders in a cabinet: the folder has a label, and inside is a sheet with text.
You are the **decorator** who puts the right text into these frames.
