package com.billing.server.controller;

import com.billing.server.io.CategoryRequest;
import com.billing.server.io.CategoryResponse;
import com.billing.server.service.CategoryService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.server.ResponseStatusException;


import java.util.List;

@RestController
@RequestMapping("/categories") // Correct spelling here
@RequiredArgsConstructor
public class CategoryController {

    private final CategoryService categoryService;

    // POST: Add a new category
    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public CategoryResponse addCategory(@RequestBody CategoryRequest request) {
        System.out.println("POST /categories called with: " + request); // Optional logging
        return categoryService.add(request);
    }

    // GET: Optional, just to verify categories exist
    @GetMapping
    public List<CategoryResponse> getAllCategories() {
        System.out.println("GET /categories called");
        return categoryService.getAll(); // Make sure your CategoryService has a getAll() method
    }
    @ResponseStatus(HttpStatus.No_CONTENT)
    @DeleteMapping("/{categoryId}")
    public  void remove(@PathVariable String categoryId) {
        try {
            categoryService.delete(categoryId);
        } catch (Exception e) {
            throw new ResponseStatusException(HttpStatus.NOT_FOUND, e.getMessage());

        }

    }
}
