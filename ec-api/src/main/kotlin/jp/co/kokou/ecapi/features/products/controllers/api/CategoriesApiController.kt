package jp.co.kokou.ecapi.features.products.controllers.api

import io.swagger.v3.oas.annotations.tags.Tag
import jp.co.kokou.ecapi.features.products.dao.CategoriesDao
import jp.co.kokou.ecapi.features.products.mappers.toCategories
import jp.co.kokou.ecapi.features.products.models.Category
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
    fun getCategories(): List<Category> = dao.selectAll().toCategories()
}
