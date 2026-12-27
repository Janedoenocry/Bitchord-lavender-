package com.music.bitchord.ui.theme

import android.app.Activity
import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.material3.Typography
import androidx.compose.runtime.Composable
import androidx.compose.runtime.SideEffect
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalConfiguration
import androidx.compose.ui.platform.LocalView
import androidx.core.view.WindowCompat
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.Font
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.sp
import com.music.bitchord.R
import com.music.bitchord.data.settings.AppFont
import com.music.bitchord.data.settings.LavenderAura

// Apple Music's signature red. No longer the primary accent, but kept for the
// spots (Replay's rank badge) that want that specific red regardless of theme.
val AccentRed = Color(0xFFFA2D48)

private val DarkColors = darkColorScheme(
    primary = Color.White,
    onPrimary = Color.Black,
    background = Color.Black,
    onBackground = Color.White,
    surface = Color(0xFF0D0D0F),
    onSurface = Color.White,
    surfaceVariant = Color(0xFF1C1C1E),
    onSurfaceVariant = Color(0xFF8E8E93),
    outline = Color(0xFF2C2C2E),
)

// Jane's Lavender Aura palettes (Lavender Mod). Soft is a whisper of lavender,
// Bloom is the signature look, Deep leans all the way in. Each has a dark and a
// light scheme so the aura survives a theme-mode switch.
private val LavenderDarkSoft = darkColorScheme(
    primary = Color(0xFFD8C7FF),
    onPrimary = Color(0xFF2A174D),
    primaryContainer = Color(0xFF3B2A63),
    onPrimaryContainer = Color(0xFFE9E0FF),
    secondary = Color(0xFFBFA8FF),
    tertiary = Color(0xFFE6C7FF),
    background = Color(0xFF121016),
    onBackground = Color(0xFFF1EBFF),
    surface = Color(0xFF1B1724),
    onSurface = Color(0xFFF1EBFF),
    surfaceVariant = Color(0xFF292136),
    onSurfaceVariant = Color(0xFFC9BEDD),
    outline = Color(0xFF443A5C),
    surfaceTint = Color(0xFFBFA8FF),
)

private val LavenderDarkBloom = darkColorScheme(
    primary = Color(0xFFC4A7FF),
    onPrimary = Color(0xFF2A1454),
    primaryContainer = Color(0xFF4A2F85),
    onPrimaryContainer = Color(0xFFF0E6FF),
    secondary = Color(0xFFD0B3FF),
    tertiary = Color(0xFFF0C6FF),
    background = Color(0xFF160F24),
    onBackground = Color(0xFFF3EEFF),
    surface = Color(0xFF211735),
    onSurface = Color(0xFFF3EEFF),
    surfaceVariant = Color(0xFF33234E),
    onSurfaceVariant = Color(0xFFD3C2F2),
    outline = Color(0xFF55407A),
    surfaceTint = Color(0xFFC4A7FF),
)

private val LavenderDarkDeep = darkColorScheme(
    primary = Color(0xFFB18CFF),
    onPrimary = Color(0xFF240B4D),
    primaryContainer = Color(0xFF5B379E),
    onPrimaryContainer = Color(0xFFF3E9FF),
    secondary = Color(0xFFC9A6FF),
    tertiary = Color(0xFFF3B8FF),
    background = Color(0xFF1E0F38),
    onBackground = Color(0xFFF6F0FF),
    surface = Color(0xFF2A1850),
    onSurface = Color(0xFFF6F0FF),
    surfaceVariant = Color(0xFF40256E),
    onSurfaceVariant = Color(0xFFDCCBF7),
    outline = Color(0xFF684A9E),
    surfaceTint = Color(0xFFB18CFF),
)

private val LavenderLightSoft = lightColorScheme(
    primary = Color(0xFF6D4AC8),
    onPrimary = Color.White,
    primaryContainer = Color(0xFFE9E0FF),
    onPrimaryContainer = Color(0xFF35205E),
    secondary = Color(0xFF8A6FE0),
    tertiary = Color(0xFFB06FC8),
    background = Color(0xFFF8F5FF),
    onBackground = Color(0xFF241A38),
    surface = Color(0xFFF3EEFF),
    onSurface = Color(0xFF241A38),
    surfaceVariant = Color(0xFFE9E0FF),
    onSurfaceVariant = Color(0xFF665A7A),
    outline = Color(0xFFD6C8F5),
    surfaceTint = Color(0xFF8A6FE0),
)

private val LavenderLightBloom = lightColorScheme(
    primary = Color(0xFF7A4FE0),
    onPrimary = Color.White,
    primaryContainer = Color(0xFFE2D4FF),
    onPrimaryContainer = Color(0xFF2E1660),
    secondary = Color(0xFF9678E8),
    tertiary = Color(0xFFBE74D9),
    background = Color(0xFFF1EAFE),
    onBackground = Color(0xFF271547),
    surface = Color(0xFFFAF7FF),
    onSurface = Color(0xFF271547),
    surfaceVariant = Color(0xFFE2D4FF),
    onSurfaceVariant = Color(0xFF6B578C),
    outline = Color(0xFFC4AEF2),
    surfaceTint = Color(0xFF9678E8),
)

private val LavenderLightDeep = lightColorScheme(
    primary = Color(0xFF5E35B1),
    onPrimary = Color.White,
    primaryContainer = Color(0xFFD3BFFF),
    onPrimaryContainer = Color(0xFF240B4D),
    secondary = Color(0xFF7E57C2),
    tertiary = Color(0xFFAB47BC),
    background = Color(0xFFE7DBFF),
    onBackground = Color(0xFF241040),
    surface = Color(0xFFF3ECFF),
    onSurface = Color(0xFF241040),
    surfaceVariant = Color(0xFFD3BFFF),
    onSurfaceVariant = Color(0xFF5E4A80),
    outline = Color(0xFFAC8FE8),
    surfaceTint = Color(0xFF7E57C2),
)

private val LightColors = lightColorScheme(
    primary = Color.Black,
    onPrimary = Color.White,
    background = Color.White,
    onBackground = Color.Black,
    surface = Color(0xFFF7F7F9),
    onSurface = Color.Black,
    surfaceVariant = Color(0xFFF2F2F7),
    onSurfaceVariant = Color(0xFF6E6E73),
    outline = Color(0xFFE5E5EA),
)

/**
 * SF Pro Display, the face Apple Music itself is set in, drawn one weight
 * lighter than it is asked for.
 *
 * Measured against Apple Music's own screens, every weight here came out a
 * cut heavier than the same text there: its titles are Semibold where these
 * asked for Bold, its metadata Medium where these asked for Semibold. The
 * shift is made once, in the family, so it reaches the type scale and every
 * weight set in place alike and keeps the steps between them: Heavy draws
 * Bold, Bold draws Semibold, Semibold draws Medium, Medium draws Regular.
 * Regular stays Regular — no lighter cut is bundled, and Apple's body text is
 * Regular too. A FontWeight in this app therefore names the step it sits at in
 * the scale, not the cut it draws.
 *
 * Compose synthesises nothing, so a weight outside these falls back to the
 * nearest one listed.
 */
val SFProDisplay = FontFamily(
    Font(R.font.sf_pro_display_regular, FontWeight.W400),
    Font(R.font.sf_pro_display_regular, FontWeight.W500),
    Font(R.font.sf_pro_display_medium, FontWeight.W600),
    Font(R.font.sf_pro_display_semibold, FontWeight.W700),
    Font(R.font.sf_pro_display_bold, FontWeight.W800),
)

/*
 * Letter spacing measured off Apple Music's own screens: the spacing the
 * bundled Display cut needs, at the weight it draws, to set a line to the
 * width Apple sets it. Apple sets text under 20pt in SF Pro Text, which is
 * spaced looser than Display, so the small sizes open up — about +0.25 to
 * +0.4 at 12 to 14 — and the spacing closes as the size grows, to just under
 * nothing for semibold titles at 18 to 24. The large titles had nothing to
 * measure against and follow the same trend.
 */
private val BitChordTypography = Typography(
    displayLarge = TextStyle(fontWeight = FontWeight.W800, fontSize = 34.sp, letterSpacing = (-0.5).sp),
    headlineLarge = TextStyle(fontWeight = FontWeight.W800, fontSize = 30.sp, letterSpacing = (-0.4).sp),
    headlineMedium = TextStyle(fontWeight = FontWeight.W700, fontSize = 22.sp, letterSpacing = (-0.25).sp),
    titleLarge = TextStyle(fontWeight = FontWeight.W700, fontSize = 20.sp, letterSpacing = (-0.2).sp),
    titleMedium = TextStyle(fontWeight = FontWeight.W600, fontSize = 16.sp, letterSpacing = 0.05.sp),
    bodyLarge = TextStyle(fontWeight = FontWeight.W400, fontSize = 16.sp, letterSpacing = 0.2.sp),
    bodyMedium = TextStyle(fontWeight = FontWeight.W400, fontSize = 14.sp, letterSpacing = 0.3.sp),
    labelMedium = TextStyle(fontWeight = FontWeight.W600, fontSize = 12.sp, letterSpacing = 0.25.sp),
    labelSmall = TextStyle(fontWeight = FontWeight.W600, fontSize = 11.sp, letterSpacing = 0.3.sp),
).withFamily(SFProDisplay)

/**
 * SF Pro Display as the app first shipped it, before [SFProDisplay] moved every
 * weight a cut lighter: each weight draws its own cut, Heavy included. Kept for
 * [AppFont.LEGACY].
 */
val SFProDisplayLegacy = FontFamily(
    Font(R.font.sf_pro_display_regular, FontWeight.W400),
    Font(R.font.sf_pro_display_medium, FontWeight.W500),
    Font(R.font.sf_pro_display_semibold, FontWeight.W600),
    Font(R.font.sf_pro_display_bold, FontWeight.W700),
    Font(R.font.sf_pro_display_heavy, FontWeight.W800),
)

// Heavy, tight typography — the original scale [AppFont.LEGACY] restores.
private val LegacyTypography = Typography(
    displayLarge = TextStyle(fontWeight = FontWeight.W800, fontSize = 34.sp, letterSpacing = (-0.8).sp),
    headlineLarge = TextStyle(fontWeight = FontWeight.W800, fontSize = 30.sp, letterSpacing = (-0.7).sp),
    headlineMedium = TextStyle(fontWeight = FontWeight.W700, fontSize = 22.sp, letterSpacing = (-0.4).sp),
    titleLarge = TextStyle(fontWeight = FontWeight.W700, fontSize = 20.sp, letterSpacing = (-0.3).sp),
    titleMedium = TextStyle(fontWeight = FontWeight.W600, fontSize = 16.sp, letterSpacing = (-0.2).sp),
    bodyLarge = TextStyle(fontWeight = FontWeight.W400, fontSize = 16.sp),
    bodyMedium = TextStyle(fontWeight = FontWeight.W400, fontSize = 14.sp),
    labelMedium = TextStyle(fontWeight = FontWeight.W600, fontSize = 12.sp),
    labelSmall = TextStyle(fontWeight = FontWeight.W600, fontSize = 11.sp),
).withFamily(SFProDisplayLegacy)

/**
 * Vazirmatn for Persian UI, where SF Pro Display lacks Arabic-script glyphs.
 * Letter spacing stays at 0 so cursive Persian letters stay joined cleanly.
 */
val Vazirmatn = FontFamily(
    Font(R.font.vazirmatn_regular, FontWeight.W400),
    Font(R.font.vazirmatn_medium, FontWeight.W500),
    Font(R.font.vazirmatn_semibold, FontWeight.W600),
    Font(R.font.vazirmatn_bold, FontWeight.W700),
    Font(R.font.vazirmatn_extrabold, FontWeight.W800),
)

private val VazirmatnTypography = Typography(
    displayLarge = TextStyle(fontWeight = FontWeight.W800, fontSize = 34.sp),
    headlineLarge = TextStyle(fontWeight = FontWeight.W800, fontSize = 30.sp),
    headlineMedium = TextStyle(fontWeight = FontWeight.W700, fontSize = 22.sp),
    titleLarge = TextStyle(fontWeight = FontWeight.W700, fontSize = 20.sp),
    titleMedium = TextStyle(fontWeight = FontWeight.W600, fontSize = 16.sp),
    bodyLarge = TextStyle(fontWeight = FontWeight.W400, fontSize = 16.sp),
    bodyMedium = TextStyle(fontWeight = FontWeight.W400, fontSize = 14.sp),
    labelMedium = TextStyle(fontWeight = FontWeight.W600, fontSize = 12.sp),
    labelSmall = TextStyle(fontWeight = FontWeight.W600, fontSize = 11.sp),
).withFamily(Vazirmatn)

/** Applies [family] to every style in the scale, so nothing is left on Roboto. */
private fun Typography.withFamily(family: FontFamily) = Typography(
    displayLarge = displayLarge.copy(fontFamily = family),
    displayMedium = displayMedium.copy(fontFamily = family),
    displaySmall = displaySmall.copy(fontFamily = family),
    headlineLarge = headlineLarge.copy(fontFamily = family),
    headlineMedium = headlineMedium.copy(fontFamily = family),
    headlineSmall = headlineSmall.copy(fontFamily = family),
    titleLarge = titleLarge.copy(fontFamily = family),
    titleMedium = titleMedium.copy(fontFamily = family),
    titleSmall = titleSmall.copy(fontFamily = family),
    bodyLarge = bodyLarge.copy(fontFamily = family),
    bodyMedium = bodyMedium.copy(fontFamily = family),
    bodySmall = bodySmall.copy(fontFamily = family),
    labelLarge = labelLarge.copy(fontFamily = family),
    labelMedium = labelMedium.copy(fontFamily = family),
    labelSmall = labelSmall.copy(fontFamily = family),
)

@Composable
fun BitChordTheme(
    darkTheme: Boolean = isSystemInDarkTheme(),
    font: AppFont = AppFont.DEFAULT,
    lavenderAura: LavenderAura = LavenderAura.BLOOM,
    content: @Composable () -> Unit,
) {
    val isPersian = LocalConfiguration.current.locales.get(0)?.language == "fa"
    MaterialTheme(
        colorScheme = when (lavenderAura) {
            LavenderAura.OFF -> if (darkTheme) DarkColors else LightColors
            LavenderAura.SOFT -> if (darkTheme) LavenderDarkSoft else LavenderLightSoft
            LavenderAura.BLOOM -> if (darkTheme) LavenderDarkBloom else LavenderLightBloom
            LavenderAura.DEEP -> if (darkTheme) LavenderDarkDeep else LavenderLightDeep
        },
        typography = when {
            isPersian -> VazirmatnTypography
            font == AppFont.LEGACY -> LegacyTypography
            else -> BitChordTypography
        },
        content = content,
    )
}

/**
 * Draws the status and navigation bar glyphs dark or light.
 *
 * `enableEdgeToEdge()` decides this from the *system* dark-mode setting, which
 * is the wrong input the moment the in-app theme disagrees with it: Light theme
 * on a phone in dark mode left white icons on a white bar, invisible. The bars
 * have to follow the content the app is actually painting. The player supplies
 * its own stable light-icon value and paints contrast behind it; every other
 * surface follows the theme. Hence a parameter rather than reading it here.
 */
@Composable
fun SystemBarIcons(dark: Boolean) {
    val view = LocalView.current
    if (view.isInEditMode) return
    val window = findWindow(view) ?: return
    SideEffect {
        WindowCompat.getInsetsController(window, view).apply {
            isAppearanceLightStatusBars = dark
            isAppearanceLightNavigationBars = dark
        }
    }
}

