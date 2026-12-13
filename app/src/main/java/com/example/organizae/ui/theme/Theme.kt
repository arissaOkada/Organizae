
package com.example.organizae.ui.theme

import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.Color

private val LightColorScheme = lightColorScheme(
    primary = AzulPrincipal,
    onPrimary = Branco,
    secondary = AzulClaro,
    onSecondary = TextoPrincipal,
    tertiary = AzulEscuro,
    onTertiary = Branco,
    background = FundoClaro,
    onBackground = TextoPrincipal,
    surface = Branco,
    onSurface = TextoPrincipal,
    error = VermelhoExcluir
)

private val DarkColorScheme = darkColorScheme(
    primary = AzulClaro,
    onPrimary = TextoPrincipal,
    secondary = AzulEscuro,
    onSecondary = Branco,
    tertiary = AzulPrincipal,
    onTertiary = Branco,
    background = Color(0xFF121212),
    onBackground = Branco,
    surface = Color(0xFF1E1E1E),
    onSurface = Branco,
    error = VermelhoExcluir
)

@Composable
fun OrganizaeTheme(
    darkTheme: Boolean = isSystemInDarkTheme(),
    content: @Composable () -> Unit
) {
    val colorScheme = if (darkTheme) {
        DarkColorScheme
    } else {
        LightColorScheme
    }

    MaterialTheme(
        colorScheme = colorScheme,
        typography = Typography,
        content = content
    )
}
