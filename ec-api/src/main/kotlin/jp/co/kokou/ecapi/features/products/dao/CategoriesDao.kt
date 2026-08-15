package jp.co.kokou.ecapi.features.products.dao

import jp.co.kokou.ecapi.features.products.rows.CategoryWithProductRow
import jp.co.kokou.ecapi.features.products.rows.ExistsCategoryName
import jp.co.kokou.ecapi.shared.extensions.queryRows
import jp.co.kokou.ecapi.shared.sql.SqlLoader
import org.springframework.jdbc.core.simple.JdbcClient
import org.springframework.stereotype.Repository

interface CategoriesDao {
    fun selectAll(): List<CategoryWithProductRow>

    fun existsNames(names: List<String>): List<ExistsCategoryName>
}

@Repository
class JdbcCategoryDao(
    private val client: JdbcClient,
    private val sql: SqlLoader,
) : CategoriesDao {
    override fun selectAll(): List<CategoryWithProductRow> {
        val sqlText = sql.load("categories/with_products/select_all.sql")
        return client.sql(sqlText).queryRows<CategoryWithProductRow>().list()
    }

    override fun existsNames(names: List<String>): List<ExistsCategoryName> {
        val sqlText = sql.load("categories/exists_names.sql")
        val names = Array(names.size) { names[it] }

        return client
            .sql(sqlText)
            .param("names", names)
            .queryRows<ExistsCategoryName>()
            .list()
    }
}
