import io.ktor.serialization.kotlinx.json.*
import io.ktor.server.application.*
import io.ktor.server.engine.*
import io.ktor.server.netty.*
import io.ktor.server.plugins.contentnegotiation.*

fun main() {
    embeddedServer(Netty, port = 8080, host = "0.0.0.0") {

        // 1. Activamos la "magia" para que la app de Android entienda los datos en formato JSON
        install(ContentNegotiation) {
            json()
        }

        // 2. Cargamos las rutas y datos de los vehículos que hiciste en Routing.kt
        configureRouting()

    }.start(wait = true)
}