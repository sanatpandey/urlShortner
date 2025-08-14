package com.sanat.shortener.repository

import com.sanat.shortener.model.UrlMapping
import org.springframework.data.jpa.repository.JpaRepository

interface UrlMappingRepository : JpaRepository<UrlMapping, Long> {
    fun findByShortCode(shortCode: String): UrlMapping?
    fun existsByShortCode(shortCode: String): Boolean
    fun findByCustomAlias(alias: String): UrlMapping?
    fun existsByCustomAlias(alias: String): Boolean
}
