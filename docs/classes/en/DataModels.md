# Description of Data Model Classes: ChatMessage and IntroSlide

## 1. General Information
*   **Class Names:** `ChatMessage`, `IntroSlide`
*   **Type:** Normal Classes (POJO / Data Models)
*   **Purpose:** Storing simple data for display.
    *   `ChatMessage` stores only the message text.
    *   `IntroSlide` stores the title, description, and image ID for the slider.

## 8. Simplified Explanation
These are **courier envelopes**. Inside `ChatMessage`, there is only a note with text. Inside `IntroSlide`, there is a title, a long letter, and a photograph. These classes don't do anything themselves; they just allow information to be conveniently passed to adapters.
