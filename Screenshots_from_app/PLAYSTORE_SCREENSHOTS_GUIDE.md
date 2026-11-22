# Play Store Screenshot Production Guide

Style reference: colored background → phone device frame → raw app screenshot inside the frame → bold one-line caption above the phone, centered. Matches the two reference sheets you shared (citizennowapp-style).

**Common specs for every image:**
- Canvas size: 1080×1920 px (portrait, matches Play Store's recommended phone screenshot ratio)
- Background: solid or soft-gradient color, one distinct color per screenshot so the row reads as a rainbow when viewed together (see colors below)
- Phone frame: plain black/dark device frame (Pixel-style, rounded corners, thin bezel) — no need for a notch since these are Android captures
- Caption: bold, dark navy or black text, sans-serif, ~48-56px, centered, max 2 lines, positioned in the top ~20% of the canvas above the phone
- Raw screenshot: placed inside the frame edge-to-edge, not cropped or distorted
- Order matters — first 3 images show in Play Store search results before a user taps in, so lead with your strongest hooks

---

### 1. `01_home_screen.png` → Slide 1
**Caption:** "Everything you need in one place"
**Background color:** Light blue (#BFE3F7 or similar soft sky blue)
**Why this screen:** First impression — shows the countdown, all 4 study modes, and question count at a glance. Strong opener.

### 2. `02_flashcards_answer.png` → Slide 2
**Caption:** "Master every question with Flashcards"
**Background color:** Mint green (#B9F0D1)
**Why this screen:** Shows the newly-fixed bold green answer text ("Republic") — the core flip-card interaction, and the fix makes the answer pop nicely against a matching green background.

### 3. `03_recall_mode_feedback.png` → Slide 3
**Caption:** "Practice typing or speaking your answers"
**Background color:** Coral/orange (#FFCDB6)
**Why this screen:** Demonstrates the unique Recall Mode (voice + typed answers) that most competitor apps don't have — a key differentiator, worth featuring early.

### 4. `04_all_questions_expanded.png` → Slide 4
**Caption:** "Browse all 128 official questions"
**Background color:** Soft yellow (#FDEFA8)
**Why this screen:** Shows breadth of content plus the tab filters (All/Government/History/Integrated Civics) and an expanded bold-green answer.

### 5. `05_progress_screen.png` → Slide 5
**Caption:** "Track your mastery as you learn"
**Background color:** Lavender/purple (#DCCFF5) — matches your in-app walkthrough purple
**Why this screen:** Shows concrete progress stats (New/Learning/Familiar/Mastered + per-mode percentages) — proves the app delivers value over time.

### 6. `06_settings_screen_STALE_RETAKE.png` → Slide 6 — ⚠️ RETAKE FIRST
**Caption:** "Set reminders and make it yours"
**Background color:** Pale pink (#F9D5E5)
**Action needed:** This screenshot was captured *before* the date-format fix — it still shows "2026-09-19" under "Officials data last updated" instead of the corrected "09/19/2026". Re-open Settings in the emulator and retake before using it.

### 7. `07_profile_screen.png` → Slide 7
**Caption:** "Get answers personalized to your state"
**Background color:** Light teal (#B8E8E0)
**Why this screen:** Shows personalization (state + representative) and confirms the MM/DD/YYYY date fix is visible ("11/18/2026", "09/03/2026").

### 8. `08_review_missed.png` → Slide 8
**Caption:** "Review the questions you've missed"
**Background color:** Peach (#FFE0C2)
**Why this screen:** Shows the spaced-repetition "weighted toward your most-missed" feature — a smart-study hook not every competitor has.

---

### Bonus / optional (not required, swap in if you want a 9th-10th slide)
- `09_bonus_state_picker.png` — "Search and select your state in seconds" — shows the searchable picker, reinforces personalization
- `10_bonus_representative_picker.png` — pairs with the above, probably redundant if slide 7 already covers personalization — skip unless you want more slides

---

## Build checklist per image
1. Open the raw screenshot in your design tool (Figma/Canva)
2. Drop a Pixel-style phone frame asset around it (search "Android phone mockup frame" if you don't have one — Canva has free ones built in)
3. Set canvas background to the assigned color
4. Add the caption text at the top, bold, centered
5. Export as PNG, 1080×1920, no transparency
6. Repeat for all 8, keep the same frame style/caption font across all of them for consistency

## Still outstanding before upload
- Retake `06_settings_screen_STALE_RETAKE.png` to show the fixed date format
- Decide if you want 8 or want to trim to 6 (minimum required is 2, Play Store allows up to 8 per device type)
