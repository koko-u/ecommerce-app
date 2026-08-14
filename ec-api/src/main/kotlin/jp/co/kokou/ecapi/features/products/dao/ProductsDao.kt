package jp.co.kokou.ecapi.features.products.dao

import jp.co.kokou.ecapi.features.products.rows.ProductRow
import jp.co.kokou.ecapi.shared.extensions.queryRows
import jp.co.kokou.ecapi.shared.sql.SqlLoader
import org.springframework.jdbc.core.simple.JdbcClient
import org.springframework.stereotype.Repository

@Repository
class ProductsDao(
    val client: JdbcClient,
    val sql: SqlLoader,
) {
    fun selectAll(): List<ProductRow> {
        val sqlText = sql.load("products/select_all.sql")
        return client.sql(sqlText).queryRows<ProductRow>().list()
    }
}
