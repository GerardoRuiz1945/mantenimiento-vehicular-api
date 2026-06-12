
import kotlinx.serialization.Serializable

@Serializable
data class Vehiculo(
    val id: String,
    val tipo: String,
    val marca: String,
    val modelo: String,
    val kilometrajeActual: Int
)

@Serializable
data class Mantenimiento(
    val id: String,
    val vehiculoId: String,
    val tipoServicio: String,
    val fecha: String,
    val kilometrajeEnServicio: Int,
    val costo: Double
)