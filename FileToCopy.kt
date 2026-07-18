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
