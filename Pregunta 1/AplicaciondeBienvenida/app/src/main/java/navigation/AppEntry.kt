package navigation
import androidx.compose.runtime.*
import androidx.compose.runtime.Composable
import ui.screens.LoginScreen
import ui.screens.WelcomeScreen

@Composable
fun AppEntry() {
    var isLoggedIn by remember { mutableStateOf(false) }
    var loggedUser by remember { mutableStateOf("") }

    if (isLoggedIn) {
        WelcomeScreen(
            usuario = loggedUser,
            onCerrarSesion = {
                isLoggedIn = false
                loggedUser = ""
            }
        )
    } else {
        LoginScreen(
            onLoginSuccess = { usuario ->
                loggedUser = usuario
                isLoggedIn = true
            }
        )
    }
}
