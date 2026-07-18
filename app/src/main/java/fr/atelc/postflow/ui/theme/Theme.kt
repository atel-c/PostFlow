package fr.atelc.postflow.ui.theme

import android.os.Build
import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.dynamicDarkColorScheme
import androidx.compose.material3.dynamicLightColorScheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext

private val LightColorScheme = lightColorScheme(
    primary = Ink,
    onPrimary = Newsprint,
    secondary = Slate,
    onSecondary = Color.White,
    tertiary = Rose,
    onTertiary = Color.White,
    background = Newsprint,
    onBackground = Ink,
    surface = NewsprintSurface,
    onSurface = Ink,
    onSurfaceVariant = Slate,
    error = Ember,
    onError = Color.White
)

private val DarkColorScheme = darkColorScheme(
    primary = Signal,
    onPrimary = Ink,
    secondary = SlateLight,
    onSecondary = Ink,
    tertiary = Rose,
    onTertiary = Ink,
    background = Ink,
    onBackground = Newsprint,
    surface = InkSurfaceDark,
    onSurface = Newsprint,
    onSurfaceVariant = SlateLight,
    error = EmberDark,
    onError = Ink
)

@Composable
fun PostFlowTheme(
    darkTheme: Boolean = isSystemInDarkTheme(),
    // La couleur dynamique écraserait l'identité de la marque : désactivée par défaut.
    dynamicColor: Boolean = false,
    content: @Composable () -> Unit
    ) {
    val colorScheme = when {
        dynamicColor && Build.VERSION.SDK_INT >= Build.VERSION_CODES.S -> {
            val context = LocalContext.current
            if (darkTheme) dynamicDarkColorScheme(context) else dynamicLightColorScheme(context)
        }
        darkTheme -> DarkColorScheme
        else -> LightColorScheme
    }

    MaterialTheme(
        colorScheme = colorScheme,
        typography = Typography,
        shapes = Shapes,
        content = content
    )
}
