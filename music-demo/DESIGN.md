# Design System Document

## 1. Overview & Creative North Star: "The Curated Canvas"

This design system is built to move beyond the transactional nature of music streaming and into the realm of digital editorial. The **Creative North Star** is **"The Curated Canvas"**—a philosophy where the interface acts as a premium, tactile backdrop that recedes to let content shine, yet possesses enough character to feel like a bespoke zine.

We break the "standard template" look by embracing **intentional asymmetry** and **tonal depth**. Instead of rigid, boxy layouts, we utilize overlapping elements, varied typography scales, and a warm, off-white foundation that mimics the texture of fine paper rather than the cold glow of a screen. The goal is a "friendly-premium" experience: approachable enough for daily use, but sophisticated enough to feel curated.

---

## 2. Colors: Tonal Architecture

Our palette is anchored by a sophisticated cream base, punctuated by a vibrant, "living" green.

### The "No-Line" Rule
**Explicit Instruction:** Designers are prohibited from using 1px solid borders for sectioning content. Boundaries must be defined solely through background color shifts. Use `surface-container-low` sections sitting on a `surface` background to create separation.

### Surface Hierarchy & Nesting
We treat the UI as a series of stacked, physical layers. 
- **Base Layer:** `surface` (#f7f7ef) - The master canvas.
- **Sectioning:** `surface-container-low` (#f1f1e9) - For search bars or secondary content blocks.
- **Prominence:** `surface-container-highest` (#dcded4) - For inactive nav items or subtle callouts.

### The "Glass & Gradient" Rule
To elevate beyond flat design, use Glassmorphism for floating elements (e.g., the mini-player) using semi-transparent `surface` colors with a 12px backdrop-blur. For main CTAs, use a subtle linear gradient from `primary` (#006a3b) to `primary-container` (#85f0aa) at a 135-degree angle to provide visual "soul."

### Core Tokens
- **Primary (Vibrant Green):** `#006a3b` - Reserved for active states, playback progress, and primary actions.
- **Secondary (Earthy Orange):** `#874e00` - Used for "Daily 30" and time-sensitive curation.
- **Tertiary (Social Pink):** `#b70049` - Used for social banners and community-driven content.
- **Background:** `#f7f7ef` (Off-white/Cream).

---

## 3. Typography: Editorial Authority

We use a high-contrast pairing of **Plus Jakarta Sans** for structure and **Be Vietnam Pro** for utility.

*   **Display & Headlines (Plus Jakarta Sans):** These are our "editorial" voices. Use `display-md` (2.75rem) for high-impact hero headers. The tight kerning and modern geometric shapes provide an authoritative, premium feel.
*   **Titles & Body (Be Vietnam Pro):** Chosen for its exceptional legibility at small sizes. `title-md` (1.125rem) should be used for track names, while `body-sm` (0.75rem) handles metadata.
*   **Brand Identity through Scale:** We use an aggressive type scale. By placing a `display-sm` headline next to a `label-sm` metadata tag, we create a sense of professional hierarchy found in high-end magazines.

---

## 4. Elevation & Depth: Tonal Layering

We eschew traditional drop shadows in favor of **Tonal Layering**.

*   **The Layering Principle:** Depth is achieved by "stacking." A `surface-container-lowest` (#ffffff) card placed on a `surface-container-low` (#f1f1e9) background creates a soft, natural lift.
*   **Ambient Shadows:** If an element must "float" (like a FAB), use a shadow with a 24px blur, 0px offset, and 6% opacity. The shadow color must be a tinted version of `on-surface` (#2d2f2a), never pure black.
*   **The "Ghost Border" Fallback:** If accessibility requires a border, use `outline-variant` (#adaea6) at **15% opacity**. This creates a suggestion of a container without breaking the "No-Line" rule.
*   **Visual Interest:** Use large-scale "watermark" iconography—like the subtle Owl or Coffee Cup—peeking from behind containers at 5% opacity to add depth and brand personality to the background layer.

---

## 5. Components: Bespoke Modules

### Buttons & Chips
- **Primary Button:** Rounded-full, `primary` background with `on-primary` text. Use the "Signature Texture" gradient for high-priority actions.
- **Selection Chips:** Use `primary-container` for active states. Inactive chips must have no border, using `surface-container-high` as their base.

### Lists & Carousels
- **The "No Divider" Rule:** Forbid the use of divider lines in lists. Use `8px` of vertical white space (from the Spacing Scale) or a subtle background shift between items.
- **Rounded Card Modules:** All cards must use `xl` (1.5rem / 24px) for hero cards and `lg` (1rem / 16px) for standard list items.

### Custom Iconography (Bottom Nav)
Icons are the "personality" of this system. They must be playful and hand-drawn in style.
- **Gramophone (Home):** Thick, organic strokes.
- **Microphone (Live):** Playful, non-symmetrical.
- **Owl (Radar):** Symbolizing wisdom and discovery.
- **Coffee Cup (Social):** Conveying warmth and community.
- **Cat (Profile):** Adding a sense of domestic comfort.

### Input Fields
- **Search Bar:** Use `surface-container-low` (#f1f1e9) with a `full` (9999px) corner radius. No border. Place the custom "Search" icon on the left with 40% opacity.

---

## 6. Do’s and Don’ts

### Do
*   **Do** use asymmetrical margins (e.g., 24px on the left, 16px on the right) for horizontal carousels to signal that more content exists off-screen.
*   **Do** overlap image elements over container edges slightly to break the "grid" feel.
*   **Do** use the `secondary` (orange) and `tertiary` (pink) accents to highlight "New" or "Exclusive" content tags.

### Don’t
*   **Don’t** use pure black (#000000) for text. Use `on-surface` (#2d2f2a) to maintain the warm, organic feel.
*   **Don’t** use 1px dividers to separate songs in a playlist. Use `spacing-3` (0.75rem) of white space instead.
*   **Don’t** use sharp corners. Everything must feel "soft" and "friendly," adhering to the `lg` to `xl` roundedness scale.
*   **Don’t** center-align long blocks of text. Stick to editorial left-alignment to maintain the "Curated Canvas" aesthetic.