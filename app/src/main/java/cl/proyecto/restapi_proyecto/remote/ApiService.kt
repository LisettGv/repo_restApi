package cl.proyecto.restapi_proyecto.remote

import cl.proyecto.restapi_proyecto.data.Usuario
import retrofit2.http.GET

interface ApiService {
    @GET("api.php?endpoint=obtenerUsuarios")
    suspend fun getUsuarios(): List<Usuario>
}