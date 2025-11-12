package cl.proyecto.restapi_proyecto.data


data class Usuario(
    val id: Int,
    val nombre: String,
    val correo: String,
    val telefono: String,
    val password: String,
    val frase: String? = null,
    val username: String? = null
)