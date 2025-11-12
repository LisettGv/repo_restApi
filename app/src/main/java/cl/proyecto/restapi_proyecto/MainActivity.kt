package cl.proyecto.restapi_proyecto


import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import cl.proyecto.restapi_proyecto.ui.theme.screen.UsuarioScreen

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            UsuarioScreen()
        }
    }
}