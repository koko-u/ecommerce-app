package jp.co.kokou.ecapi.features.products.controllers.api

import io.swagger.v3.oas.annotations.tags.Tag
import jp.co.kokou.ecapi.features.products.dao.CategoriesDao
import jp.co.kokou.ecapi.features.products.mappers.toCategoryWithProducts
import jp.co.kokou.ecapi.features.products.models.CategoryWithProducts
import org.springframework.web.bind.annotation.GetMapping
import org.springframework.web.bind.annotation.RequestMapping
import org.springframework.web.bind.annotation.RestController

@RestController
@RequestMapping("/categories")
@Tag(name = "Categories")
class CategoriesApiController(
    private val dao: CategoriesDao,
) {
    @GetMapping
    fun getCategories(): List<CategoryWithProducts> = dao.selectAll().toCategoryWithProducts()
}
