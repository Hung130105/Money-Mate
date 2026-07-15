package com.example.moneymate.controller

import com.example.moneymate.dto.CategoryRequest
import com.example.moneymate.dto.CategoryResponse
import com.example.moneymate.service.CategoryService
import org.springframework.http.ResponseEntity
import org.springframework.web.bind.annotation.*

@RestController
@RequestMapping("/api/categories")
class CategoryController(private val categoryService: CategoryService) {

    @GetMapping
    fun getAllCategories(): ResponseEntity<List<CategoryResponse>> {
        return ResponseEntity.ok(categoryService.getAllCategories())
    }

    @PostMapping
    fun createCategory(@RequestBody request: CategoryRequest): ResponseEntity<CategoryResponse> {
        return ResponseEntity.ok(categoryService.createCategory(request))
    }
}
