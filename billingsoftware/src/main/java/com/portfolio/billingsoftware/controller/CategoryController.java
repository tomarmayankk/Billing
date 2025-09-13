package com.portfolio.billingsoftware.controller;

import com.portfolio.billingsoftware.io.CategoryRequest;
import com.portfolio.billingsoftware.io.CategoryResponse;
import com.portfolio.billingsoftware.service.CategoryService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.server.ResponseStatusException;

import java.util.List;

@RestController
@RequestMapping("/categories")
@RequiredArgsConstructor
public class CategoryController {
    private final CategoryService categoryService;
    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public CategoryResponse addCategory(@RequestBody CategoryRequest Request) {
        return categoryService.add(Request);
    }
    @GetMapping
    public List<CategoryResponse> fetchCategories() {
        return  categoryService.read();
    }
    @ResponseStatus(HttpStatus.NO_CONTENT)
    @DeleteMapping("/{categoryId}")
    public void deleteCategory(@PathVariable String categoryId) {
        try {
            categoryService.delete(categoryId);
        }catch(Exception e) {
            throw new ResponseStatusException(HttpStatus.NOT_FOUND, "Category not found: " +  categoryId);
        }
    }
}
