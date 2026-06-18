package my.customers.ui.theme

import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.Color

private val CustomersColorScheme = lightColorScheme(
    primary = IndigoPrimary,
    onPrimary = Color.White,
    primaryContainer = IndigoLight,
    onPrimaryContainer = IndigoDark,
    secondary = CoralSecondary,
    onSecondary = Color.White,
    secondaryContainer = Color(0xFFF8BBD9),
    onSecondaryContainer = CoralDark,
    tertiary = CyanTertiary,
    onTertiary = Color.White,
    tertiaryContainer = CyanLight,
    onTertiaryContainer = Color(0xFF006064),
    background = BackgroundLight,
    onBackground = Color(0xFF1A1C2E),
    surface = SurfaceLight,
    onSurface = Color(0xFF1A1C2E),
    surfaceVariant = Color(0xFFE8EAF6),
    onSurfaceVariant = OnSurfaceMuted,
    outline = Color(0xFF9FA8DA)
)

@Composable
fun CustomersTheme(content: @Composable () -> Unit) {
    MaterialTheme(
        colorScheme = CustomersColorScheme,
        typography = CustomersTypography,
        content = content
    )
}
