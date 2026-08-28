---
name: Precision Field Monitor
colors:
  surface: '#FFFFFF'
  surface-dim: '#dadadc'
  surface-bright: '#f9f9fc'
  surface-container-lowest: '#ffffff'
  surface-container-low: '#f3f3f6'
  surface-container: '#eeeef0'
  surface-container-high: '#e8e8ea'
  surface-container-highest: '#e2e2e5'
  on-surface: '#1a1c1e'
  on-surface-variant: '#3f4a3b'
  inverse-surface: '#2f3133'
  inverse-on-surface: '#f0f0f3'
  outline: '#6f7a6a'
  outline-variant: '#becab7'
  surface-tint: '#006e0c'
  primary: '#006c0c'
  on-primary: '#ffffff'
  primary-container: '#1c871e'
  on-primary-container: '#f8fff0'
  inverse-primary: '#77dd6a'
  secondary: '#006c4d'
  on-secondary: '#ffffff'
  secondary-container: '#86f8c8'
  on-secondary-container: '#007352'
  tertiary: '#a52a66'
  on-tertiary: '#ffffff'
  tertiary-container: '#c5447f'
  on-tertiary-container: '#fffbff'
  error: '#ba1a1a'
  on-error: '#ffffff'
  error-container: '#ffdad6'
  on-error-container: '#93000a'
  primary-fixed: '#92fa83'
  primary-fixed-dim: '#77dd6a'
  on-primary-fixed: '#002201'
  on-primary-fixed-variant: '#005307'
  secondary-fixed: '#86f8c8'
  secondary-fixed-dim: '#69dbad'
  on-secondary-fixed: '#002115'
  on-secondary-fixed-variant: '#005139'
  tertiary-fixed: '#ffd9e4'
  tertiary-fixed-dim: '#ffb0cc'
  on-tertiary-fixed: '#3e0020'
  on-tertiary-fixed-variant: '#890f50'
  background: '#f9f9fc'
  on-background: '#1a1c1e'
  surface-variant: '#F8F9FA'
  critical: '#D32F2F'
  warning: '#F57C00'
  safety: '#228B22'
  mint-accent: '#E8F5E9'
typography:
  display-lg:
    fontFamily: Space Grotesk
    fontSize: 48px
    fontWeight: '700'
    lineHeight: '1.1'
    letterSpacing: -0.02em
  headline-lg:
    fontFamily: Space Grotesk
    fontSize: 32px
    fontWeight: '600'
    lineHeight: '1.2'
  headline-md:
    fontFamily: Space Grotesk
    fontSize: 24px
    fontWeight: '600'
    lineHeight: '1.3'
  body-lg:
    fontFamily: Inter
    fontSize: 16px
    fontWeight: '400'
    lineHeight: '1.6'
  body-md:
    fontFamily: Inter
    fontSize: 14px
    fontWeight: '400'
    lineHeight: '1.5'
  label-sm:
    fontFamily: Inter
    fontSize: 12px
    fontWeight: '600'
    lineHeight: '1'
    letterSpacing: 0.05em
  data-mono:
    fontFamily: Inter
    fontSize: 14px
    fontWeight: '500'
    lineHeight: '1'
    letterSpacing: 0.02em
rounded:
  sm: 0.125rem
  DEFAULT: 0.25rem
  md: 0.375rem
  lg: 0.5rem
  xl: 0.75rem
  full: 9999px
spacing:
  base: 4px
  xs: 8px
  sm: 12px
  md: 16px
  lg: 24px
  xl: 32px
  gutter: 16px
  margin-mobile: 16px
  margin-desktop: 32px
---

## Brand & Style

The design system is a high-fidelity monitoring interface that translates complex geospatial data into actionable clarity. It targets professionals and field responders who require a tool that is both technically authoritative and cognitively light. The brand personality is rooted in reliability and environmental stewardship, moving away from the "night-ops" intensity of dark modes toward a clean, professional "Daylight Command" aesthetic.

The visual style is **Corporate / Modern** with a **Minimalist** edge. It utilizes generous whitespace and a systematic application of color to reduce the mental load during high-stakes monitoring. By replacing the previous dark surfaces with a crisp, light-grey environment, the system emphasizes "Air" and "Space," ensuring that critical status changes are immediately perceptible. The aesthetic retains its technical precision through geometric typography and structured grid alignment, creating a sense of a high-end, reliable instrument.

## Colors

The palette is anchored by "Safe" and "Action" greens, set against a pristine white and light-grey background. This transition to Light Mode ensures maximum readability in daylight field conditions and reduces the "glow" fatigue associated with dark interfaces.

- **Primary & Secondary:** Forest Green (`#228B22`) is the primary driver for "Safe" states and primary actions. Mint Green (`#3EB489`) acts as a secondary accent for data visualization and interactive sub-elements, providing a refreshed, modern feel.
- **Surface & Neutrals:** The base surface is pure white (`#FFFFFF`), while containers and secondary modules use a light-grey (`#F8F9FA`). Text is strictly high-contrast Charcoal (`#1A1C1E`) to ensure accessibility.
- **Functional Pop:** Critical Red and Warning Orange are retained but calibrated for light backgrounds. They are used sparingly to signal urgency, ensuring they "pop" against the otherwise calm, green-and-grey environment.

## Typography

This system uses a tiered typographic approach to separate high-level status from granular data.

- **Headlines:** `Space Grotesk` is the display face. Its geometric construction provides a technical, futuristic character that serves as a hallmark of the system's high-fidelity feel. It is used for page titles, card headers, and critical numeric alerts.
- **Body & Labels:** `Inter` replaces the previous monospaced body text to enhance general readability in a light environment. As a highly legible neo-grotesque, it ensures that long-form reports or multi-line alerts are easy to scan.
- **Numeric Data:** For coordinates and telemetry, `Inter` is used with tabular figures enabled to maintain vertical alignment in data grids, preserving the technical utility without the visual "noise" of a full monospace font.

## Layout & Spacing

The layout philosophy follows a **Fixed Grid** within a fluid container, prioritizing structural stability for dashboard environments. 

- **Grid Model:** A 12-column grid is used for desktop views to allow for complex side-by-side data visualization. On mobile, this collapses to a single-column layout with 16px side margins.
- **Rhythm:** An 8px linear scale (derived from the 4px base unit) governs all padding and margin decisions.
- **Information Density:** While the "Light Mode" encourages more whitespace, the system maintains a high information density by using thin dividers (`1px`) in Light Grey instead of large gaps. This allows more map or chart area to remain visible at all times.

## Elevation & Depth

Elevation in this light-themed system is conveyed through **Tonal Layers** and **Ambient Shadows**. 

- **Surface Tiering:** The background layer is the `surface-variant` (#F8F9FA). Interactive cards and primary content containers are elevated using the pure `surface` (#FFFFFF).
- **Shadow Profile:** Shadows are extremely subtle and diffused (Soft-Light). A "Low" elevation uses a 4px blur with 5% opacity charcoal tint, while "High" elevation (for modals or floating action buttons) uses a 12px blur with 8% opacity.
- **Functional Outlines:** To maintain a "Technical" feel, elevated elements are often paired with a subtle `1px` border in a slightly darker grey to define the geometry clearly against the white background.

## Shapes

The shape language is **Soft (1)**, balancing professional rigidity with modern approachability.

- **Core Elements:** Buttons, input fields, and standard cards use a `0.25rem` (4px) corner radius. This keeps the technical "precision" feel while preventing the UI from feeling dangerously sharp.
- **Larger Containers:** Dashboard panels and map overlays use `rounded-lg` (8px) to soften the overall layout and create a distinct visual hierarchy for parent containers.
- **Status Indicators:** Small chips and "live" badges may use pill-shaping to distinguish them as non-interactive status markers.

## Components

### Buttons
Primary buttons use a solid Forest Green (`#228B22`) fill with white `Inter` text. Secondary buttons use a "Ghost" style: a Forest Green outline with no fill. For high-urgency actions (e.g., *Deploy Alert*), a solid Critical Red fill is used.

### Cards & Containers
Cards are white with a very soft ambient shadow and a 1px `#E0E0E0` border. To signify risk levels, a 4px solid vertical accent bar is placed on the left edge of the card (Red, Orange, or Green).

### Chips & Badges
Chips are used for map filtering and status. They utilize the `mint-accent` (`#E8F5E9`) for the background and Forest Green for the text, creating a "Safety First" visual hierarchy.

### Input Fields
Inputs use a `surface-variant` background with a bottom-only border or a light-grey outline. On focus, the border transitions to Forest Green. Placeholders are rendered in a medium-grey to ensure they don't compete with user-entered data.

### Progress & Gauges
Data gauges use a light-grey track with a Forest Green or Warning Orange indicator stroke. The central value is rendered in `Space Grotesk` to give it a technical, high-fidelity prominence.