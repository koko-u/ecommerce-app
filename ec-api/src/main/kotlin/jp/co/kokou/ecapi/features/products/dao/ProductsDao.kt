package jp.co.kokou.ecapi.features.products.dao

import jp.co.kokou.ecapi.features.products.commands.CreateProductCommand
import jp.co.kokou.ecapi.features.products.rows.ProductRow
import jp.co.kokou.ecapi.features.products.rows.ProductWithCategoryRow
import jp.co.kokou.ecapi.shared.extensions.queryRows
import jp.co.kokou.ecapi.shared.extensions.queryScalar
import jp.co.kokou.ecapi.shared.sql.SqlLoader
import org.springframework.jdbc.core.simple.JdbcClient
import org.springframework.stereotype.Repository

interface ProductsDao {
    fun selectAll(): List<ProductWithCategoryRow>

    fun selectById(id: Long): List<ProductWithCategoryRow>

    fun selectBySku(sku: String): ProductRow?

    fun insert(createCommand: CreateProductCommand): Long
}

@Repository
class JdbcProductsDao(
    private val client: JdbcClient,
    private val sql: SqlLoader,
) : ProductsDao {
    override fun selectAll(): List<ProductWithCategoryRow> {
        val sqlText = sql.load("products/with_categories/select_all.sql")
        return client.sql(sqlText).queryRows<ProductWithCategoryRow>().list()
    }

    override fun selectById(id: Long): List<ProductWithCategoryRow> {
        val sqlText = sql.load("products/with_categories/select_by_id.sql")
        return client
            .sql(sqlText)
            .param("id", id)
            .queryRows<ProductWithCategoryRow>()
            .list()
    }

    override fun selectBySku(sku: String): ProductRow? {
        val sqlText = sql.load("products/select_by_sku.sql")
        return client
            .sql(sqlText)
            .param("sku", sku)
            .queryRows<ProductRow>()
            .list()
            .singleOrNull()
    }

    override fun insert(createCommand: CreateProductCommand): Long {
        val sqlText = sql.load("products/insert.sql")
        return client
            .sql(sqlText)
            .param("sku", createCommand.sku)
            .param("name", createCommand.name)
            .param("description", createCommand.description)
            .param("unit_price", createCommand.unitPrice)
            .param("image_url", createCommand.imageUrl)
            .param("is_active", createCommand.isActive)
            .param("units_in_stock", createCommand.unitsInStock)
            .queryScalar<Long>()
    }
}
