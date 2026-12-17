package ui.screens
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.Button
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.semantics.contentDescription
import androidx.compose.ui.semantics.semantics
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.compose.foundation.layout.widthIn
import androidx.compose.ui.Alignment

@Composable
fun WelcomeScreen(
    usuario: String,
    onCerrarSesion: () -> Unit
) {
    var mostrarModalConfirmacion by remember { mutableStateOf(false) }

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
                text = "Bienvenido, $usuario",
                fontSize = 28.sp,
                modifier = Modifier.semantics {
                    contentDescription = "tvBienvenida"
                }
            )

            Button(
                onClick = { mostrarModalConfirmacion = true },
                modifier = Modifier
                    .fillMaxWidth()
                    .semantics {
                        contentDescription = "btnCerrarSesion"
                    }
            ) {
                Text("Cerrar sesión")
            }
        }
    }

    if (mostrarModalConfirmacion) {
        AlertDialog(
            onDismissRequest = { mostrarModalConfirmacion = false },
            title = {
                Text(
                    text = "Confirmar salida",
                    modifier = Modifier.semantics {
                        contentDescription = "modalTituloCerrarSesion"
                    }
                )
            },
            text = {
                Text(
                    text = "¿Desea retornar al login o permanecer en la misma pantalla?",
                    modifier = Modifier.semantics {
                        contentDescription = "modalMensajeCerrarSesion"
                    }
                )
            },
            confirmButton = {
                TextButton(
                    onClick = {
                        mostrarModalConfirmacion = false
                        onCerrarSesion()
                    },
                    modifier = Modifier.semantics {
                        contentDescription = "btnConfirmarCerrarSesion"
                    }
                ) {
                    Text("Volver al login")
                }
            },
            dismissButton = {
                TextButton(
                    onClick = { mostrarModalConfirmacion = false },
                    modifier = Modifier.semantics {
                        contentDescription = "btnCancelarCerrarSesion"
                    }
                ) {
                    Text("Permanecer aquí")
                }
            }
        )
    }
}
