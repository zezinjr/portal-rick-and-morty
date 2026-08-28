# Rick and Morty Portal - Stylized Walkthrough

The application has been fully stylized with a theme inspired by the "Rick and Morty" animation.

## Styling Changes

### 1. Visual Theme
- **Custom Palette:** Implemented colors like `PortalGreen`, `RickBlue`, `MortyYellow`, and `ToxicGreen`.
- **Dark Mode by Default:** The theme is forced to a dark "Space" look to match the sci-fi aesthetic.
- **Radial Portal Background:** Created a custom `PortalBackground` component that adds a radial green gradient, mimicking Rick's portal, to the background of all screens.

### 2. Stylized Components
- **Portal Cards:** Lists (Characters, Locations, Episodes) now use dark semi-translucent cards with `ToxicGreen` borders.
- **Sci-Fi Inputs:** Text fields in the Login screen use outlined styles with the portal green color scheme.
- **Dashboard UI:** The "Meu Portal" screen has a technical dashboard look with clear status indicators and futuristic button colors.

### 3. Screen Enhancements
- **Login:** Features the portal background and a "ENTRAR NO PORTAL" call to action.
- **Lists:** Items are clearly separated and highlight key information using the new color hierarchy.
- **Details:** Detail cards provide a focused view of the entity's data against the portal backdrop.

## Verification Results
- **Build:** Success (`gradle assembleDebug`).
- **Visuals:** Radial gradients and custom borders are correctly applied via Compose Modifiers.
- **Accessibility:** Text contrast was considered by using high-contrast colors (Green/Blue/Yellow) against the dark background.

> [!TIP]
> Navigate through the tabs to see the portal effect follow you. The "Meu Portal" screen now truly feels like a control center for your interdimensional journey.
