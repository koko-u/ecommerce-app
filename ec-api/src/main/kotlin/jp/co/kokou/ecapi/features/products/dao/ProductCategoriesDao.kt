package jp.co.kokou.ecapi.features.products.dao

import jp.co.kokou.ecapi.shared.sql.SqlLoader
import org.springframework.jdbc.core.simple.JdbcClient
import org.springframework.stereotype.Repository

interface ProductCategoriesDao {
    fun insertNames(
        productId: Long,
        categoryNames: List<String>,
    )

    fun clearNames(productId: Long)
}

@Repository
class JdbcProductCategoriesDao(
    private val client: JdbcClient,
    private val sql: SqlLoader,
) : ProductCategoriesDao {
    override fun insertNames(
        productId: Long,
        categoryNames: List<String>,
    ) {
        val sqlText = sql.load("product_categories/insert_names.sql")
        val categoryNames = categoryNames.toTypedArray()

        client
            .sql(sqlText)
            .param("productId", productId)
            .param("categoryNames", categoryNames)
            .update()
    }

    override fun clearNames(productId: Long) {
        val sqlText = sql.load("product_categories/clear_names.sql")
        client
            .sql(sqlText)
            .param("productId", productId)
            .update()
    }
}
