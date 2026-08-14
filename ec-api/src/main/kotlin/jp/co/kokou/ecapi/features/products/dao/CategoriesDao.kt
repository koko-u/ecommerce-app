package jp.co.kokou.ecapi.features.products.dao

import jp.co.kokou.ecapi.features.products.rows.CategoryRow
import jp.co.kokou.ecapi.shared.extensions.queryRows
import jp.co.kokou.ecapi.shared.sql.SqlLoader
import org.springframework.jdbc.core.simple.JdbcClient
import org.springframework.stereotype.Repository

interface CategoriesDao {
    fun selectAll(): List<CategoryRow>
}

@Repository
class JdbcCategoryDao(
    private val client: JdbcClient,
    private val sql: SqlLoader,
) : CategoriesDao {
    override fun selectAll(): List<CategoryRow> {
        val sqlText = sql.load("categories/select_all.sql")
        return client.sql(sqlText).queryRows<CategoryRow>().list()
    }
}
