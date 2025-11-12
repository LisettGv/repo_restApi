package cl.proyecto.restapi_proyecto.viewmodel


import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import cl.proyecto.restapi_proyecto.data.Usuario
import cl.proyecto.restapi_proyecto.repository.UsuarioRepository
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.launch

class UsuarioViewModel : ViewModel() {
    private val repository = UsuarioRepository()
    private val _usuarios = MutableStateFlow<List<Usuario>>(emptyList())
    val usuarios: StateFlow<List<Usuario>> = _usuarios

    init {
        fetchUsuarios()
    }

    private fun fetchUsuarios() {
        viewModelScope.launch {
            _usuarios.value = repository.getUsuarios()
        }
    }
}