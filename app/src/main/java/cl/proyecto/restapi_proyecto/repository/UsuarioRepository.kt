package cl.proyecto.restapi_proyecto.repository


import cl.proyecto.restapi_proyecto.data.Usuario
import cl.proyecto.restapi_proyecto.remote.RetrofitInstance

class UsuarioRepository {
    suspend fun getUsuarios(): List<Usuario> {
        return RetrofitInstance.api.getUsuarios()
    }
}