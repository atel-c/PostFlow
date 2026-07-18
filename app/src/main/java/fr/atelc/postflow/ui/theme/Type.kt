package fr.atelc.postflow.ui.theme

import androidx.compose.material3.Typography
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.googlefonts.Font
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.googlefonts.GoogleFont
import androidx.compose.ui.unit.sp
import fr.atelc.postflow.R

private val provider = GoogleFont.Provider(
    providerAuthority = "com.google.android.gms.fonts",
    providerPackage = "com.google.android.gms",
    certificates = R.array.com_google_android_gms_fonts_certs
    )

private val Newsreader = GoogleFont("Newsreader")
private val Manrope = GoogleFont("Manrope")
private val SpaceMono = GoogleFont("Space Mono")

// Serif éditorial — titres des posts
private val DisplayFontFamily = FontFamily(
    Font(
        googleFont = Newsreader,
        fontProvider = provider,
        weight = FontWeight.Medium
    ),
    Font(
        googleFont = Newsreader,
        fontProvider = provider,
        weight = FontWeight.SemiBold
    )
)

// Sans — corps des articles
private val BodyFontFamily = FontFamily(
    Font(
        googleFont = Manrope,
        fontProvider = provider,
        weight = FontWeight.Normal
    ),
     Font(
         googleFont = Manrope,
         fontProvider = provider,
         weight = FontWeight.Medium
     ),
    Font(
        googleFont = Manrope,
        fontProvider = provider,
        weight = FontWeight.Bold
    )
)

// Monospace — métadonnées (auteur, identifiant...)
private val MonoFontFamily = FontFamily(
     Font(
         googleFont = SpaceMono,
         fontProvider = provider,
         weight = FontWeight.Normal
     ),
    Font(
        googleFont = SpaceMono,
        fontProvider = provider,
        weight = FontWeight.Bold
    )
)

// Typographie globale de l'application.
// Chaque style est ensuite utilisé via MaterialTheme.typography.
val Typography = Typography(
    headlineSmall = TextStyle(
        fontFamily = DisplayFontFamily,
        fontWeight = FontWeight.SemiBold,
        fontSize = 26.sp,
        lineHeight = 32.sp,
        letterSpacing = 0.sp
    ),
    titleMedium = TextStyle(
        fontFamily = DisplayFontFamily,
        fontWeight = FontWeight.SemiBold,
        fontSize = 19.sp,
        lineHeight = 26.sp,
        letterSpacing = 0.sp
    ),
    bodyLarge = TextStyle(
        fontFamily = BodyFontFamily,
        fontWeight = FontWeight.Normal,
        fontSize = 16.sp,
        lineHeight = 24.sp,
        letterSpacing = 0.15.sp
    ),
    bodyMedium = TextStyle(
        fontFamily = BodyFontFamily,
        fontWeight = FontWeight.Normal,
        fontSize = 14.sp,
        lineHeight = 20.sp,
        letterSpacing = 0.15.sp
    ),
    labelMedium = TextStyle(
        fontFamily = MonoFontFamily,
        fontWeight = FontWeight.Bold,
        fontSize = 12.sp,
        lineHeight = 16.sp,
        letterSpacing = 0.5.sp
    )
)
