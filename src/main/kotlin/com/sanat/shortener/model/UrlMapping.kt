package com.sanat.shortener.model

import jakarta.persistence.*
import java.time.Instant

@Entity
@Table(name = "url_mapping", indexes = [Index(name = "idx_short_code", columnList = "shortCode", unique = true)])
data class UrlMapping(
    @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
    val id: Long = 0,

    @Column(nullable = false, length = 2048)
    val originalUrl: String,

    @Column(unique = true, length = 32)
    var customAlias: String? = null,

    @Column(nullable = false, unique = true, length = 16)
    var shortCode: String? = null,

    val createdAt: Instant = Instant.now(),
    val expiresAt: Instant? = null,
    var clickCount: Long = 0
)
