# Rick and Morty Theme Styling - Implementation Plan

Update the application's visual design to match the Rick and Morty animation style, using a custom color palette, stylized components, and background effects.

## User Review Required

> [!IMPORTANT]
> - **Colors:** I will use a palette based on Rick's portal (Green), Rick's hair (Light Blue), and Morty's shirt (Yellow).
> - **Backgrounds:** I will implement a "Portal" gradient effect for the backgrounds of all main screens.
> - **Cards:** Entity items (Characters, Locations, Episodes) will have a stylized border and background.

## Proposed Changes

### 1. Theme and Colors
#### [MODIFY] [Color.kt](file:///C:/Users/jsedu/AndroidStudioProjects/portalrm/app/src/main/java/com/example/portalrm/ui/theme/Color.kt)
- Define Rick and Morty specific colors:
    - `PortalGreen`: #97ce4c
    - `RickBlue`: #a8dadc
    - `MortyYellow`: #fff35c
    - `SpaceBlack`: #24282f
    - `ToxicGreen`: #4dff00

#### [MODIFY] [Theme.kt](file:///C:/Users/jsedu/AndroidStudioProjects/portalrm/app/src/main/java/com/example/portalrm/ui/theme/Theme.kt)
- Update `DarkColorScheme` and `LightColorScheme` to use the new palette.
- Force Dark Theme as the default look for the "Rick and Morty" experience.

### 2. Custom Components
#### [NEW] [PortalBackground.kt](file:///C:/Users/jsedu/AndroidStudioProjects/portalrm/app/src/main/java/com/example/portalrm/ui/components/PortalBackground.kt)
- Create a reusable `Box` wrapper that applies a radial gradient background mimicking the Rick and Morty portal.

### 3. Screen Updates
#### [MODIFY] [LoginScreen.kt](file:///C:/Users/jsedu/AndroidStudioProjects/portalrm/app/src/main/java/com/example/portalrm/ui/theme/login/LoginScreen.kt)
- Apply the `PortalBackground`.
- Stylize buttons and text fields to match the futuristic/sci-fi theme.

#### [MODIFY] List Screens ([CharacterScreen.kt](file:///C:/Users/jsedu/AndroidStudioProjects/portalrm/app/src/main/java/com/example/portalrm/ui/theme/character/CharacterScreen.kt), etc.)
- Use the stylized cards with `ToxicGreen` borders.
- Apply a dark translucent background to the lists to let the portal effect show through.

#### [MODIFY] [MyPortalScreen.kt](file:///C:/Users/jsedu/AndroidStudioProjects/portalrm/app/src/main/java/com/example/portalrm/ui/theme/portal/MyPortalScreen.kt)
- Enhance the UI with a more "dashboard" look, using portal-inspired iconography and colors.

## Verification Plan

### Manual Verification
1. **Visual Check:** Deploy to a device and verify the colors and background effects across all screens.
2. **Contrast Check:** Ensure text remains readable against the new background and colors.
3. **Consistency:** Verify that the bottom navigation bar and detail screens follow the same theme.
