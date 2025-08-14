package com.sanat.shortener.service

import com.sanat.shortener.model.UrlMapping
import com.sanat.shortener.repository.UrlMappingRepository
import com.sanat.shortener.util.Base62
import org.springframework.cache.annotation.Cacheable
import org.springframework.stereotype.Service
import org.springframework.transaction.annotation.Transactional
import java.net.URI
import java.time.Instant

@Service
class ShortenerService(
    private val repository: UrlMappingRepository
) {
    @Transactional
    fun shorten(originalUrl: String, alias: String? = null, ttlSeconds: Long? = null): String {
        require(runCatching { URI(originalUrl) }.isSuccess) { "Invalid URL" }
        alias?.let {
            require(!repository.existsByShortCode(it) && !repository.existsByCustomAlias(it)) { "Alias already in use" }
        }
        val expiresAt = ttlSeconds?.let { Instant.now().plusSeconds(it) }
        val saved = repository.save(UrlMapping(originalUrl = originalUrl, customAlias = alias, expiresAt = expiresAt))
        val code = alias ?: Base62.encode(saved.id)
        saved.shortCode = code
        repository.save(saved)
        return code
    }

    @Cacheable(value = ["urlCache"], key = "#shortCode")
    fun resolve(shortCode: String): String {
        val mapping = repository.findByShortCode(shortCode) ?: repository.findByCustomAlias(shortCode)
            ?: throw IllegalArgumentException("Short code not found")
        if (mapping.expiresAt != null && mapping.expiresAt.isBefore(Instant.now())) {
            throw IllegalStateException("Link has expired")
        }
        mapping.clickCount++
        repository.save(mapping)
        return mapping.originalUrl
    }
}
