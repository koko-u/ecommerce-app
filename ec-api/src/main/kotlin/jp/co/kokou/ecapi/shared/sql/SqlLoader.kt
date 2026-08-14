package jp.co.kokou.ecapi.shared.sql

import org.checkerframework.checker.tainting.qual.Untainted
import org.springframework.core.io.ResourceLoader
import org.springframework.stereotype.Component
import java.io.IOException
import java.io.UncheckedIOException
import java.nio.charset.StandardCharsets
import java.util.concurrent.ConcurrentHashMap
import java.util.concurrent.ConcurrentMap

@Component
class SqlLoader(
    val resourceLoader: ResourceLoader,
) {
    private val sqlCache: ConcurrentMap<String, String> = ConcurrentHashMap()

    fun load(sqlPath: String): @Untainted String =
        sqlCache.computeIfAbsent(sqlPath) {
            loadResource(it)
        }

    private fun loadResource(sqlPath: String): String =
        try {
            resourceLoader
                .getResource(
                    "${SQL_DIR}/$sqlPath",
                ).getContentAsString(StandardCharsets.UTF_8)
        } catch (e: IOException) {
            throw UncheckedIOException("Failed to load SQL resource: $sqlPath", e)
        }

    companion object {
        private const val SQL_DIR = "classpath:sql"
    }
}
