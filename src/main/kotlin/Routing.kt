import io.ktor.http.*
import io.ktor.server.application.*
import io.ktor.server.request.* // Importación clave para poder recibir datos (POST)
import io.ktor.server.response.*
import io.ktor.server.routing.*

// 1. Base de datos simulada en la memoria del servidor
val vehiculosDb = mutableListOf(
    Vehiculo("1", "Automóvil", "Seat", "Ibiza Sport 2.0", 65000),
    Vehiculo("2", "Motocicleta", "Bajaj", "Pulsar NS 125", 8500)
)

val mantenimientosDb = mutableListOf(
    Mantenimiento("m1", "1", "Cambio de aceite sintético y filtro GP-58", "2026-05-15", 64500, 850.0),
    Mantenimiento("m2", "2", "Ajuste de cadena y lavado general", "2026-06-01", 8200, 250.0)
)

fun Application.configureRouting() {
    routing {
        // Ruta raíz para probar en el navegador
        get("/") {
            call.respondText("¡La API de Mantenimiento está encendida y lista!")
        }

        // --- ENDPOINTS QUE CONSUMIRÁ TU APP DE ANDROID ---
        route("/api") {

            // Pantalla 1: Obtener todos los vehículos del garaje
            get("/vehiculos") {
                call.respond(vehiculosDb)
            }

            // Pantalla 2: Obtener los detalles de un vehículo específico por su ID
            get("/vehiculos/{id}") {
                val id = call.parameters["id"]
                val vehiculo = vehiculosDb.find { it.id == id }
                if (vehiculo != null) {
                    call.respond(vehiculo)
                } else {
                    call.respond(HttpStatusCode.NotFound, "Vehículo no encontrado")
                }
            }

            // Pantalla 3: Obtener el historial de servicios de un vehículo
            get("/vehiculos/{id}/mantenimientos") {
                val id = call.parameters["id"]
                val historial = mantenimientosDb.filter { it.vehiculoId == id }
                call.respond(historial)
            }

            // --- NUEVO: Pantalla 4 - Recibir y guardar un nuevo servicio ---
            post("/mantenimientos") {
                try {
                    // Recibe el JSON de la app y lo convierte en un objeto Mantenimiento
                    val nuevo = call.receive<Mantenimiento>()

                    // Lo guarda en nuestra lista (memoria)
                    mantenimientosDb.add(nuevo)

                    // Le avisa a la app que se guardó exitosamente (Código 201 Created)
                    call.respond(HttpStatusCode.Created, nuevo)
                } catch (e: Exception) {
                    call.respond(HttpStatusCode.BadRequest, "Error en el formato de datos")
                }
            }
        }
    }
}