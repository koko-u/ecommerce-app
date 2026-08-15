package jp.co.kokou.ecapi.features.products.dao

import jp.co.kokou.ecapi.features.products.commands.CreateProductCommand
import jp.co.kokou.ecapi.features.products.commands.UpdateProductCommand
import jp.co.kokou.ecapi.features.products.rows.ProductWithCategoryRow
import jp.co.kokou.ecapi.shared.extensions.queryRows
import jp.co.kokou.ecapi.shared.extensions.queryScalar
import jp.co.kokou.ecapi.shared.sql.SqlLoader
import org.springframework.jdbc.core.simple.JdbcClient
import org.springframework.stereotype.Repository

interface ProductsDao {
    fun selectAll(): List<ProductWithCategoryRow>

    fun selectById(id: Long): List<ProductWithCategoryRow>

    fun existsById(id: Long): Boolean

    fun existsBySku(sku: String): Boolean

    fun insert(createCommand: CreateProductCommand): Long

    fun update(updateCommand: UpdateProductCommand): Int

    fun deleteById(id: Long): Int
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

    override fun existsById(id: Long): Boolean {
        val sqlText = sql.load("products/exists_by_id.sql")
        return client.sql(sqlText).param("id", id).queryScalar<Boolean>()
    }

    override fun existsBySku(sku: String): Boolean {
        val sqlText = sql.load("products/exists_by_sku.sql")
        return client
            .sql(sqlText)
            .param("sku", sku)
            .queryScalar<Boolean>()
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

    override fun update(updateCommand: UpdateProductCommand): Int {
        val sqlText = sql.load("products/update.sql")
        return client
            .sql(sqlText)
            .param("id", updateCommand.id)
            .param("name", updateCommand.name)
            .param("description", updateCommand.description)
            .param("unit_price", updateCommand.unitPrice)
            .param("image_url", updateCommand.imageUrl)
            .param("is_active", updateCommand.isActive)
            .param("units_in_stock", updateCommand.unitsInStock)
            .update()
    }

    override fun deleteById(id: Long): Int {
        val sqlText = sql.load("products/delete_by_id.sql")
        return client.sql(sqlText).param("id", id).update()
    }
}
