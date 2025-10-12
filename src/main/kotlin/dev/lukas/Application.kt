package dev.lukas

import dev.lukas.routes.quoteRoutes
import dev.lukas.service.QuoteService
import io.ktor.serialization.kotlinx.json.*
import io.ktor.server.application.*
import io.ktor.server.netty.*
import io.ktor.server.plugins.compression.*
import io.ktor.server.plugins.contentnegotiation.*
import io.ktor.server.plugins.statuspages.*
import io.ktor.server.resources.*
import io.ktor.server.routing.*
import io.ktor.server.http.content.staticResources
import io.ktor.server.plugins.calllogging.CallLogging
import io.ktor.server.response.*
import io.ktor.server.sse.SSE

fun main(args: Array<String>): Unit = EngineMain.main(args)

fun Application.module() {
    install(Resources)
    install(SSE)
    install(CallLogging)
    install(Compression) { gzip() }
    install(ContentNegotiation) { json() }
    install(StatusPages) {
        exception<Throwable> { call, cause ->
            call.application.environment.log.error("Unhandled", cause)
            call.respondText("Error: ${cause.message}")
        }
    }

    val quoteService = QuoteService()

    routing {
        // Serve UI from resources/static at the root path
        staticResources("/", "static")  // serves src/main/resources/static/**

        // Put APIs under /api to avoid any collision with static assets
        route("/api") {
            // quick health for sanity checks
            get("/health") {
                call.application.environment.log.info("GET /api/health")
                call.respondText("OK")
            }
            quoteRoutes(quoteService)
        }
    }
}