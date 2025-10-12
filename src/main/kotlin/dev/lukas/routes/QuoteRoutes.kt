package dev.lukas.routes

import dev.lukas.model.Quote
import dev.lukas.service.QuoteService
import io.ktor.server.application.*
import io.ktor.server.response.*
import io.ktor.server.routing.*
import io.ktor.server.sse.*
import io.ktor.sse.ServerSentEvent
import kotlinx.coroutines.delay
import kotlinx.serialization.json.Json
import kotlin.time.Duration.Companion.seconds

fun Route.quoteRoutes(quoteService: QuoteService) {

    get("/quote/random") {
        call.application.environment.log.info("GET /api/quote/random")
        call.respond(quoteService.random())
    }

    get("/quotes") {
        call.application.environment.log.info("GET /api/quotes")
        call.respond(quoteService.all())
    }

    // SSE stream: pushes a random quote every 5s
    sse("/quotes/stream") {
        heartbeat {
            period = 15.seconds
            event = ServerSentEvent(data = "💓", event = "heartbeat")
        }
        call.application.environment.log.info("SSE client connected")
        try {
            while (true) {
                val q = quoteService.random()
                send(
                    ServerSentEvent(
                        data = kotlinx.serialization.json.Json.encodeToString(q),
                        event = "quote"
                    )
                )
                call.application.environment.log.info("SSE sent: ${q.text}")
                delay(5000)
            }
        } catch (e: io.ktor.utils.io.ClosedWriteChannelException) {
            // normal disconnect, no need to log error
            call.application.environment.log.info("SSE channel closed normally (client disconnected)")
        } catch (e: Exception) {
            // unexpected issue
            call.application.environment.log.error("SSE error", e)
        } finally {
            call.application.environment.log.info("SSE client disconnected")
        }
    }
}