package com.filmory.ui.theme

import androidx.compose.ui.graphics.Color

/**
 * Dark Stream Premium Color Palette
 * Inspirado em Netflix/HBO com estética moderna e minimalista
 */

// ========== DARK MODE COLORS ==========
// Cores principais do modo escuro
val BlackDeep = Color(0xFF0D0D0D)           // Preto Profundo - Background principal
val GrayAnthracite = Color(0xFF1A1A1A)     // Cinza Antracito - Cards e superfícies
val GrayMedium = Color(0xFF2E2E2E)         // Cinza Médio - Elementos secundários
val RedHighlight = Color(0xFFE50914)       // Vermelho Destaque - Ações principais
val WhiteIce = Color(0xFFE5E5E5)           // Branco Gelo - Textos principais

// Variações e tonalidades complementares para dark mode
val GrayLight = Color(0xFF3E3E3E)          // Para bordas e divisores
val GrayDark = Color(0xFF141414)           // Para sombras e profundidade
val RedHighlightDark = Color(0xFFB00710)   // Vermelho mais escuro para pressed state
val RedHighlightLight = Color(0xFFFF1F28) // Vermelho mais claro para hover
val WhiteSoft = Color(0xFFB8B8B8)          // Para textos secundários

// ========== LIGHT MODE COLORS ==========
// Cores principais do modo claro (geradas com base no Material 3)
val WhitePure = Color(0xFFFAFAFA)          // Background principal claro
val GrayLightMode = Color(0xFFF0F0F0)      // Cards e superfícies claras
val GrayMediumLight = Color(0xFFD0D0D0)    // Elementos secundários claros
val RedPrimary = Color(0xFFE50914)         // Mantém o vermelho como destaque
val BlackText = Color(0xFF1A1A1A)          // Textos principais no modo claro

// Variações para light mode
val GrayBorder = Color(0xFFE0E0E0)         // Bordas e divisores
val GraySurface = Color(0xFFFEFEFE)        // Superfícies elevadas
val RedPrimaryLight = Color(0xFFFF4D56)    // Vermelho claro para hover
val RedPrimaryDark = Color(0xFFC40812)     // Vermelho escuro para pressed
val BlackSoft = Color(0xFF4A4A4A)          // Textos secundários

// ========== SEMANTIC COLORS ==========
// Cores para estados e feedbacks (funcionam em ambos os modos)
val Success = Color(0xFF4CAF50)            // Verde para sucesso
val SuccessDark = Color(0xFF388E3C)        // Verde escuro
val Warning = Color(0xFFFFC107)            // Amarelo para avisos
val WarningDark = Color(0xFFFFA000)        // Amarelo escuro
val Error = Color(0xFFF44336)              // Vermelho para erros
val ErrorDark = Color(0xFFD32F2F)          // Vermelho erro escuro
val Info = Color(0xFF2196F3)               // Azul para informações
val InfoDark = Color(0xFF1976D2)           // Azul escuro

// ========== GRADIENT COLORS ==========
// Para efeitos de gradiente e glass morphism
val GradientStart = Color(0xFF1A1A1A)
val GradientEnd = Color(0xFF0D0D0D)
val GlassOverlay = Color(0x1AFFFFFF)       // Overlay sutil para efeito glass
val ShadowColor = Color(0x40000000)        // Para sombras suaves

// ========== STREAMING PLATFORM COLORS ==========
// Cores inspiradas em plataformas de streaming para badges
val NetflixRed = Color(0xFFE50914)
val HBOPurple = Color(0xFF7B35C1)
val DisneyBlue = Color(0xFF0063E5)
val PrimeBlue = Color(0xFF00A8E1)
val AppleTVGray = Color(0xFF6E6E73)
