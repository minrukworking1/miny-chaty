package com.example.ui.theme

import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.ColorScheme
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Shapes
import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp

enum class HotelColorPalette(
    val displayName: String,
    val tagline: String,
    val swatchPrimary: Color,
    val swatchSecondary: Color,
    val swatchSurface: Color,
    val isDarkPalette: Boolean = false
) {
    EMERALD_GOLD(
        displayName = "Emerald & Gold",
        tagline = "Signature Coastal Grand",
        swatchPrimary = CypressEmerald,
        swatchSecondary = BurnishedGold,
        swatchSurface = AlabasterCanvas
    ),
    OCEAN_RIVIERA(
        displayName = "Ocean Riviera",
        tagline = "Cobalt Sea & Coral",
        swatchPrimary = RivieraCobalt,
        swatchSecondary = CoralSunset,
        swatchSurface = RivieraCanvas
    ),
    TERRACOTTA_SUNSET(
        displayName = "Terracotta Sunset",
        tagline = "Warm Desert Oasis",
        swatchPrimary = DesertTerracotta,
        swatchSecondary = AmberOchre,
        swatchSurface = SunlitSandCanvas
    ),
    ROYAL_AMETHYST(
        displayName = "Royal Amethyst",
        tagline = "Plum & Rose Palace",
        swatchPrimary = AmethystPlum,
        swatchSecondary = RoseChampagne,
        swatchSurface = PearlCanvas
    ),
    BOTANICAL_ROSE(
        displayName = "Botanical Rose",
        tagline = "Olive & Berry Estate",
        swatchPrimary = ForestOlive,
        swatchSecondary = BerryRose,
        swatchSurface = RoseCreamCanvas
    ),
    MIDNIGHT_LUXE(
        displayName = "Midnight Luxe",
        tagline = "Dark Sky & Gold",
        swatchPrimary = SkyElectricBlue,
        swatchSecondary = LuminousGold,
        swatchSurface = MidnightCanvas,
        isDarkPalette = true
    )
}

enum class UiPlatformMode(
    val label: String,
    val shortLabel: String,
    val description: String
) {
    ANDROID(
        label = "Android Mode",
        shortLabel = "Android",
        description = "Material 3 expressive pills, adaptive navigation, and plush cards."
    ),
    IOS(
        label = "iOS Mode",
        shortLabel = "iOS",
        description = "Cupertino-style centered header, crisp hairline cards, and frosted tab bar."
    ),
    WEBSITE(
        label = "Website Mode",
        shortLabel = "Website",
        description = "Live hotel website browser chrome with top menu links and embedded AI concierge."
    )
}

private val EmeraldLightScheme = lightColorScheme(
    primary = CypressEmerald,
    onPrimary = AlabasterCanvas,
    primaryContainer = SageMist,
    onPrimaryContainer = DeepPineInk,
    secondary = BurnishedGold,
    onSecondary = CrispIvory,
    secondaryContainer = ChampagneTint,
    onSecondaryContainer = DeepBronze,
    tertiary = TerracottaClay,
    onTertiary = CrispIvory,
    tertiaryContainer = TerracottaMist,
    onTertiaryContainer = DeepTerracotta,
    background = AlabasterCanvas,
    onBackground = EspressoCharcoal,
    surface = CrispIvory,
    onSurface = EspressoCharcoal,
    surfaceVariant = SoftLinen,
    onSurfaceVariant = WarmSlate,
    surfaceContainerLowest = CrispIvory,
    surfaceContainerLow = AlabasterCanvas,
    surfaceContainer = SoftLinen,
    surfaceContainerHigh = WarmSandContainer,
    surfaceContainerHighest = WarmSandContainer,
    outline = SandOutline,
    outlineVariant = SoftSandOutline,
    error = ErrorCrimson,
    onError = CrispIvory,
    errorContainer = ErrorBlush
)

private val OceanRivieraLightScheme = lightColorScheme(
    primary = RivieraCobalt,
    onPrimary = CrispIvory,
    primaryContainer = RivieraSkyMist,
    onPrimaryContainer = RivieraDeepInk,
    secondary = CoralSunset,
    onSecondary = CrispIvory,
    secondaryContainer = CoralBlushTint,
    onSecondaryContainer = CoralDeep,
    tertiary = TealLagoon,
    onTertiary = CrispIvory,
    tertiaryContainer = TealMist,
    onTertiaryContainer = RivieraDeepInk,
    background = RivieraCanvas,
    onBackground = RivieraDeepInk,
    surface = CrispIvory,
    onSurface = RivieraDeepInk,
    surfaceVariant = RivieraSurfaceVariant,
    onSurfaceVariant = WarmSlate,
    outline = RivieraOutline,
    outlineVariant = RivieraSkyMist,
    error = ErrorCrimson,
    onError = CrispIvory,
    errorContainer = ErrorBlush
)

private val TerracottaSunsetLightScheme = lightColorScheme(
    primary = DesertTerracotta,
    onPrimary = CrispIvory,
    primaryContainer = DesertPeachMist,
    onPrimaryContainer = DesertDeepInk,
    secondary = AmberOchre,
    onSecondary = CrispIvory,
    secondaryContainer = AmberCreamTint,
    onSecondaryContainer = AmberDeep,
    tertiary = CactusSage,
    onTertiary = CrispIvory,
    tertiaryContainer = CactusMist,
    onTertiaryContainer = DeepPineInk,
    background = SunlitSandCanvas,
    onBackground = DesertDeepInk,
    surface = CrispIvory,
    onSurface = DesertDeepInk,
    surfaceVariant = SunlitSandVariant,
    onSurfaceVariant = WarmSlate,
    outline = DesertOutline,
    outlineVariant = DesertPeachMist,
    error = ErrorCrimson,
    onError = CrispIvory,
    errorContainer = ErrorBlush
)

private val RoyalAmethystLightScheme = lightColorScheme(
    primary = AmethystPlum,
    onPrimary = CrispIvory,
    primaryContainer = AmethystLilacMist,
    onPrimaryContainer = AmethystDeepInk,
    secondary = RoseChampagne,
    onSecondary = CrispIvory,
    secondaryContainer = RoseChampagneTint,
    onSecondaryContainer = RoseDeep,
    tertiary = AntiqueBrass,
    onTertiary = CrispIvory,
    tertiaryContainer = BrassMist,
    onTertiaryContainer = DeepBronze,
    background = PearlCanvas,
    onBackground = AmethystDeepInk,
    surface = CrispIvory,
    onSurface = AmethystDeepInk,
    surfaceVariant = PearlVariant,
    onSurfaceVariant = WarmSlate,
    outline = AmethystOutline,
    outlineVariant = AmethystLilacMist,
    error = ErrorCrimson,
    onError = CrispIvory,
    errorContainer = ErrorBlush
)

private val BotanicalRoseLightScheme = lightColorScheme(
    primary = ForestOlive,
    onPrimary = CrispIvory,
    primaryContainer = OliveLeafMist,
    onPrimaryContainer = OliveDeepInk,
    secondary = BerryRose,
    onSecondary = CrispIvory,
    secondaryContainer = BerryBlushTint,
    onSecondaryContainer = BerryDeep,
    tertiary = HoneyGold,
    onTertiary = CrispIvory,
    tertiaryContainer = HoneyMist,
    onTertiaryContainer = DeepBronze,
    background = RoseCreamCanvas,
    onBackground = OliveDeepInk,
    surface = CrispIvory,
    onSurface = OliveDeepInk,
    surfaceVariant = RoseCreamVariant,
    onSurfaceVariant = WarmSlate,
    outline = BotanicalOutline,
    outlineVariant = BerryBlushTint,
    error = ErrorCrimson,
    onError = CrispIvory,
    errorContainer = ErrorBlush
)

private val MidnightLuxeDarkScheme = darkColorScheme(
    primary = SkyElectricBlue,
    onPrimary = MidnightCanvas,
    primaryContainer = MidnightBlueContainer,
    onPrimaryContainer = RivieraSkyMist,
    secondary = LuminousGold,
    onSecondary = DeepBronze,
    secondaryContainer = MidnightGoldContainer,
    onSecondaryContainer = ChampagneTint,
    tertiary = ElectricCoral,
    onTertiary = CoralDeep,
    tertiaryContainer = CoralDeep,
    onTertiaryContainer = CoralBlushTint,
    background = MidnightCanvas,
    onBackground = MidnightIvoryText,
    surface = MidnightSurface,
    onSurface = MidnightIvoryText,
    surfaceVariant = MidnightSurfaceHigh,
    onSurfaceVariant = MidnightMutedText,
    outline = MidnightOutline,
    outlineVariant = MidnightSurfaceHigh,
    error = ErrorBlush,
    onError = ErrorCrimson,
    errorContainer = CoralDeep
)

private val AureliaDefaultDarkScheme = darkColorScheme(
    primary = LuminousSage,
    onPrimary = DeepPineInk,
    primaryContainer = DarkEmeraldContainer,
    onPrimaryContainer = SageMist,
    secondary = WarmBrass,
    onSecondary = DeepBronze,
    secondaryContainer = DarkBrassContainer,
    onSecondaryContainer = ChampagneTint,
    tertiary = WarmTerracottaLight,
    onTertiary = DeepTerracotta,
    tertiaryContainer = DeepTerracotta,
    onTertiaryContainer = TerracottaMist,
    background = DarkCanvas,
    onBackground = DarkIvoryText,
    surface = DarkSurface,
    onSurface = DarkIvoryText,
    surfaceVariant = DarkSurfaceHigh,
    onSurfaceVariant = DarkMutedText,
    outline = DarkOutline,
    outlineVariant = DarkSurfaceHighest,
    error = ErrorBlush,
    onError = ErrorCrimson
)

private val AndroidMaterialShapes = Shapes(
    small = RoundedCornerShape(12.dp),
    medium = RoundedCornerShape(18.dp),
    large = RoundedCornerShape(24.dp),
    extraLarge = RoundedCornerShape(30.dp)
)

private val IosCupertinoShapes = Shapes(
    small = RoundedCornerShape(10.dp),
    medium = RoundedCornerShape(14.dp),
    large = RoundedCornerShape(16.dp),
    extraLarge = RoundedCornerShape(22.dp)
)

private val WebsiteEditorialShapes = Shapes(
    small = RoundedCornerShape(6.dp),
    medium = RoundedCornerShape(10.dp),
    large = RoundedCornerShape(12.dp),
    extraLarge = RoundedCornerShape(16.dp)
)

private fun colorSchemeFor(
    palette: HotelColorPalette,
    systemDarkTheme: Boolean
): ColorScheme {
    return when (palette) {
        HotelColorPalette.EMERALD_GOLD -> if (systemDarkTheme) AureliaDefaultDarkScheme else EmeraldLightScheme
        HotelColorPalette.OCEAN_RIVIERA -> OceanRivieraLightScheme
        HotelColorPalette.TERRACOTTA_SUNSET -> TerracottaSunsetLightScheme
        HotelColorPalette.ROYAL_AMETHYST -> RoyalAmethystLightScheme
        HotelColorPalette.BOTANICAL_ROSE -> BotanicalRoseLightScheme
        HotelColorPalette.MIDNIGHT_LUXE -> MidnightLuxeDarkScheme
    }
}

private fun shapesFor(mode: UiPlatformMode): Shapes = when (mode) {
    UiPlatformMode.ANDROID -> AndroidMaterialShapes
    UiPlatformMode.IOS -> IosCupertinoShapes
    UiPlatformMode.WEBSITE -> WebsiteEditorialShapes
}

@Composable
fun AureliaConciergeTheme(
    palette: HotelColorPalette = HotelColorPalette.EMERALD_GOLD,
    platformMode: UiPlatformMode = UiPlatformMode.ANDROID,
    darkTheme: Boolean = isSystemInDarkTheme(),
    content: @Composable () -> Unit
) {
    val colorScheme = colorSchemeFor(palette = palette, systemDarkTheme = darkTheme)
    val shapes = shapesFor(platformMode)

    MaterialTheme(
        colorScheme = colorScheme,
        typography = AureliaTypography,
        shapes = shapes,
        content = content
    )
}
