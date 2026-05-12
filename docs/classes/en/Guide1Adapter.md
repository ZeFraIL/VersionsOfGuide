# Class Description: Guide1Adapter

## 1. General Information
*   **Class Name:** `Guide1Adapter`
*   **Type:** Adapter (Adapter for RecyclerView)
*   **Purpose:** Transforms text data from files into visual list elements. It is responsible for the appearance of each guide card and how it reacts to font size changes.
*   **Interaction:** Works inside `Guide_1`, takes data from `raw` resources, and populates the `Guide1ViewHolder`.

## 2. Variables (Class Fields)
| Name | Type | Purpose | Where is it used |
| :--- | :--- | :--- | :--- |
| `context` | `Context` | To access system resources and files. | In `loadGuideParts` and `onCreateViewHolder`. |
| `guideParts` | `List<String>` | A list of strings storing the text for each part of the guide. | In `onBindViewHolder` and `getItemCount`. |
| `initialFontSize` | `float` | The initial font size (16sp). | In `onBindViewHolder` as a reference point. |

## 3. Methods
### Method Name: `loadGuideParts`
*   **Method Type:** `private`
*   **Return Value:** `List<String>` (List of strings containing text)
*   **Logic Description:** Loops from 1 to 5, finds files named `guide_part_1` ... `guide_part_5` in the `raw` folder, reads their content line by line, and adds them to the list.
*   **Important to understand:** Uses `StringBuilder` for efficient text concatenation.

### Method Name: `onBindViewHolder`
*   **Method Type:** `public`
*   **Parameters:** `Guide1ViewHolder holder`, `int position`
*   **Logic Description:** 
    1.  Retrieves text from the list by position.
    2.  Sets the text into the `TextView`.
    3.  Attaches a listener to the `SeekBar` (slider). When the slider is moved, a new font size is calculated, and the text scales instantly.
*   **When called:** When a list item becomes visible on the screen.

## 4. Lifecycle
The adapter does not have an Activity lifecycle; it exists as long as the `RecyclerView` does.

## 5. Interface Interaction (UI)
*   `TextView` (guide_number, guide_text) — Data display.
*   `SeekBar` (font_size_seekbar) — Interactive text size control.

## 6. Interaction with other components
Reads files directly from application resources (`context.getResources().openRawResource`).

## 7. General Logic
The adapter is a "factory." It takes raw materials (text files), packs them into attractive boxes (ViewHolder), and delivers the finished product to the screen. A special feature is the ability to change the font size directly within the list.

## 8. Simplified Explanation
**In simple words:**
Imagine you are a **waiter**. The chef (files in `raw`) has prepared 5 dishes. You take each dish, place it on a tray (`ViewHolder`), and carry it to the customer. But you aren't just a waiter; you are a wizard: if the customer waves a magic wand (`SeekBar`) on the tray, the food portion (text) will grow 4 times larger right before their eyes!
