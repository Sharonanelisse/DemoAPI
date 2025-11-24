package com.smarroquin.conocimientoabiertoapi.controllers;

import com.smarroquin.conocimientoabiertoapi.models.Category;
import com.smarroquin.conocimientoabiertoapi.services.CategoryService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping(value = "/api/v1/categories")
public class CategoryController {

    private CategoryService categoryService;

    public CategoryController(CategoryService categoryService) {
        this.categoryService = categoryService;
    }

    @GetMapping
    public ResponseEntity<List<Category>> getCategories() {
        return ResponseEntity.ok(this.categoryService.getAll());
    }

    @GetMapping(value = "/{id}")
    public ResponseEntity<Category> getCategoryById(@PathVariable Long id) {
        Category category = categoryService.getById(id);

        if (category == null) {
            return ResponseEntity.notFound().build();
        }
        return ResponseEntity.ok(category);
    }

    @PostMapping
    public ResponseEntity<Category> createCategory(@RequestBody Category category) {
        return ResponseEntity.status(HttpStatus.CREATED).body(this.categoryService.save(category));
    }

    @PutMapping(value = "/{id}")
    public ResponseEntity<Category> updateCategory(@PathVariable Long id, @RequestBody Category category) {
        Category categoryDB = this.categoryService.getById(id);

        if (categoryDB == null) {
            return ResponseEntity.notFound().build();
        }

        categoryDB.setName(category.getName());
        categoryDB.setDescription(category.getDescription());
        categoryDB.setActive(category.getActive());

        return ResponseEntity.ok(this.categoryService.save(categoryDB));
    }

    @DeleteMapping(value = "/{id}")
    public ResponseEntity<String> deleteCategory(@PathVariable Long id) {
        Category categoryDB = this.categoryService.getById(id);

        if (categoryDB == null) {
            return ResponseEntity.notFound().build();
        }

        this.categoryService.deleteById(id);
        return ResponseEntity.ok("Category eliminado exitosamente");
    }
}
