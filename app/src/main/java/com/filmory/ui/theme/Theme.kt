package com.filmory.ui.theme

import android.app.Activity
import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.runtime.SideEffect
import androidx.compose.ui.graphics.toArgb
import androidx.compose.ui.platform.LocalView
import androidx.core.view.WindowCompat

/**
 * Dark Color Scheme - Dark Stream Premium
 * Paleta escura inspirada em Netflix/HBO
 */
private val DarkColorScheme = darkColorScheme(
    // Cores primárias
    primary = RedHighlight,
    onPrimary = WhiteIce,
    primaryContainer = RedHighlightDark,
    onPrimaryContainer = WhiteIce,

    // Cores secundárias
    secondary = GrayMedium,
    onSecondary = WhiteIce,
    secondaryContainer = GrayAnthracite,
    onSecondaryContainer = WhiteSoft,

    // Cores terciárias
    tertiary = GrayLight,
    onTertiary = WhiteIce,
    tertiaryContainer = GrayDark,
    onTertiaryContainer = WhiteSoft,

    // Background e superfícies
    background = BlackDeep,
    onBackground = WhiteIce,
    surface = GrayAnthracite,
    onSurface = WhiteIce,
    surfaceVariant = GrayMedium,
    onSurfaceVariant = WhiteSoft,

    // Outros
    error = Error,
    onError = WhiteIce,
    errorContainer = ErrorDark,
    onErrorContainer = WhiteIce,
    outline = GrayLight,
    outlineVariant = GrayDark,
    scrim = ShadowColor,
    inverseSurface = WhiteIce,
    inverseOnSurface = BlackDeep,
    inversePrimary = RedHighlightLight,
    surfaceTint = RedHighlight
)

/**
 * Light Color Scheme - Dark Stream Premium (Light Mode)
 * Versão clara mantendo a identidade visual
 */
private val LightColorScheme = lightColorScheme(
    // Cores primárias
    primary = RedPrimary,
    onPrimary = WhitePure,
    primaryContainer = RedPrimaryLight,
    onPrimaryContainer = BlackText,

    // Cores secundárias
    secondary = GrayMediumLight,
    onSecondary = BlackText,
    secondaryContainer = GrayLightMode,
    onSecondaryContainer = BlackSoft,

    // Cores terciárias
    tertiary = GrayBorder,
    onTertiary = BlackText,
    tertiaryContainer = GraySurface,
    onTertiaryContainer = BlackSoft,

    // Background e superfícies
    background = WhitePure,
    onBackground = BlackText,
    surface = GraySurface,
    onSurface = BlackText,
    surfaceVariant = GrayLightMode,
    onSurfaceVariant = BlackSoft,

    // Outros
    error = Error,
    onError = WhitePure,
    errorContainer = ErrorDark,
    onErrorContainer = WhitePure,
    outline = GrayBorder,
    outlineVariant = GrayMediumLight,
    scrim = ShadowColor,
    inverseSurface = BlackText,
    inverseOnSurface = WhitePure,
    inversePrimary = RedPrimaryDark,
    surfaceTint = RedPrimary
)

/**
 * Tema principal do Filmory
 * Suporte completo a Dark Mode e Light Mode
 *
 * @param darkTheme Define se deve usar o tema escuro (padrão: seguir sistema)
 * @param dynamicColor Define se deve usar cores dinâmicas do Android 12+ (desabilitado para manter identidade)
 * @param content Conteúdo da aplicação
 */
@Composable
fun FilmoryTheme(
    darkTheme: Boolean = isSystemInDarkTheme(),
    dynamicColor: Boolean = false, // Desabilitado para manter nossa paleta Dark Stream
    content: @Composable () -> Unit
) {
    val colorScheme = when {
        // Desabilitamos cores dinâmicas para manter a identidade visual Dark Stream
        darkTheme -> DarkColorScheme
        else -> LightColorScheme
    }

    // Configura a cor da status bar e navigation bar
    val view = LocalView.current
    if (!view.isInEditMode) {
        SideEffect {
            val window = (view.context as Activity).window
            window.statusBarColor = colorScheme.background.toArgb()
            window.navigationBarColor = colorScheme.background.toArgb()
            
            WindowCompat.getInsetsController(window, view).apply {
                isAppearanceLightStatusBars = !darkTheme
                isAppearanceLightNavigationBars = !darkTheme
            }
        }
    }

    MaterialTheme(
        colorScheme = colorScheme,
        typography = FilmoryTypography,
        content = content
    )
}
