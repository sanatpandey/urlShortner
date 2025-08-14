package com.sanat.shortener.controller

import com.sanat.shortener.service.ShortenerService
import jakarta.servlet.http.HttpServletResponse
import org.springframework.web.bind.annotation.*

data class ShortenRequest(
    val url: String,
    val alias: String? = null,
    val ttlSeconds: Long? = null
)

@RestController
@RequestMapping("/api/v1/urls")
class ShortenerController(
    private val service: ShortenerService
) {
    @PostMapping
    fun shorten(@RequestBody req: ShortenRequest): Map<String, String> {
        val code = service.shorten(req.url, req.alias, req.ttlSeconds)
        return mapOf("shortCode" to code, "shortUrl" to "/$code")
    }

    @GetMapping("/{code}")
    fun redirect(@PathVariable code: String, response: HttpServletResponse) {
        val original = service.resolve(code)
        response.setHeader("Location", original)
        response.status = 302
    }
}
