package jp.co.kokou.ecapi.features.products.dao

import jp.co.kokou.ecapi.features.products.rows.ProductRow
import jp.co.kokou.ecapi.shared.extensions.queryRows
import jp.co.kokou.ecapi.shared.sql.SqlLoader
import org.springframework.jdbc.core.simple.JdbcClient
import org.springframework.stereotype.Repository

interface ProductsDao {
    fun selectAll(): List<ProductRow>

    fun selectById(id: Int): List<ProductRow>
}

@Repository
class JdbcProductsDao(
    private val client: JdbcClient,
    private val sql: SqlLoader,
) : ProductsDao {
    override fun selectAll(): List<ProductRow> {
        val sqlText = sql.load("products/select_all.sql")
        return client.sql(sqlText).queryRows<ProductRow>().list()
    }

    override fun selectById(id: Int): List<ProductRow> {
        val sqlText = sql.load("products/select_by_id.sql")
        return client
            .sql(sqlText)
            .param("id", id)
            .queryRows<ProductRow>()
            .list()
    }
}
