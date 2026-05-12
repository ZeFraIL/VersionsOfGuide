# Class Description: GuideItem

## 1. General Information
*   **Class Name:** `GuideItem`
*   **Type:** Normal Class (Data Class / Model)
*   **Purpose:** Storing information about a single part of the guide. This class is a "container" that holds the title, content, and the expanded/collapsed state.
*   **Interaction:** Used by adapters (like `Guide5Adapter`) to organize data in lists.

## 2. Variables (Class Fields)
| Name | Type | Purpose | Where is it used |
| :--- | :--- | :--- | :--- |
| `title` | `String` | Section title. | In `getTitle()`. |
| `content` | `String` | Main text of the section. | In `getContent()`. |
| `isExpanded` | `boolean` | Flag: is this section currently expanded? | In `isExpanded()` and `setExpanded()`. |

## 3. Methods
### Method Name: `GuideItem` (Constructor)
*   **Type:** `public`
*   **Parameters:** `String title, String content`
*   **Action:** Creates an object and immediately stores the title and content. By default, the item is collapsed (`isExpanded = false`).

### Method Name: `setExpanded`
*   **Type:** `public`
*   **Parameters:** `boolean expanded`
*   **Action:** Changes the expanded state. If `true` is passed, the item is considered open.

## 7. General Logic
This class doesn't perform calculations. It simply "remembers" data. When the list needs to know what to display, it asks `GuideItem`.

## 8. Simplified Explanation
**In simple words:**
This is like a **library catalog card**. The card has the book title, a short summary, and a mark "checked out" or "in archives." The card doesn't read the book; it just keeps information for the librarian (the adapter).
