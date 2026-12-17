package ui.screens
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.semantics.contentDescription
import androidx.compose.ui.semantics.semantics
import androidx.compose.ui.text.input.PasswordVisualTransformation
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.compose.runtime.Composable
import androidx.compose.foundation.layout.widthIn
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.TextButton
import androidx.compose.ui.Alignment

@Composable
fun LoginScreen(
    onLoginSuccess: (String) -> Unit
) {
    var usuario by remember { mutableStateOf("") }
    var password by remember { mutableStateOf("") }
    var mostrarModalError by remember { mutableStateOf(false) }

    val usuarioCorrecto = "admin"
    val passwordCorrecto = "123456"

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(24.dp),
        verticalArrangement = Arrangement.Center,
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .widthIn(max = 400.dp),
            verticalArrangement = Arrangement.spacedBy(16.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Text(
                text = "Login",
                fontSize = 28.sp,
                modifier = Modifier.semantics {
                    contentDescription = "tvTituloLogin"
                }
            )

            OutlinedTextField(
                value = usuario,
                onValueChange = { usuario = it },
                label = { Text("Usuario") },
                modifier = Modifier
                    .fillMaxWidth()
                    .semantics {
                        contentDescription = "etUsuario"
                    }
            )

            OutlinedTextField(
                value = password,
                onValueChange = { password = it },
                label = { Text("Contraseña") },
                visualTransformation = PasswordVisualTransformation(),
                modifier = Modifier
                    .fillMaxWidth()
                    .semantics {
                        contentDescription = "etPassword"
                    }
            )

            Button(
                onClick = {
                    if (usuario == usuarioCorrecto && password == passwordCorrecto) {
                        onLoginSuccess(usuario)
                    } else {
                        mostrarModalError = true
                    }
                },
                modifier = Modifier
                    .fillMaxWidth()
                    .semantics {
                        contentDescription = "btnLogin"
                    }
            ) {
                Text("Iniciar sesión")
            }
        }
    }

    if (mostrarModalError) {
        AlertDialog(
            onDismissRequest = { mostrarModalError = false },
            title = {
                Text(
                    text = "Error",
                    modifier = Modifier.semantics {
                        contentDescription = "modalTituloError"
                    }
                )
            },
            text = {
                Text(
                    text = "Usuario o contraseña incorrecto",
                    modifier = Modifier.semantics {
                        contentDescription = "modalMensajeError"
                    }
                )
            },
            confirmButton = {
                TextButton(
                    onClick = { mostrarModalError = false },
                    modifier = Modifier.semantics {
                        contentDescription = "btnAceptarModal"
                    }
                ) {
                    Text("Aceptar")
                }
            }
        )
    }
}
