package com.billing.server.service.impl;

import com.billing.server.entity.CategoryEntity;
import com.billing.server.io.CategoryRequest;
import com.billing.server.io.CategoryResponse;
import com.billing.server.repository.CategoryRepository;
import com.billing.server.service.CategoryService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.UUID;
import java.util.stream.Collectors;

@Service
public class CategoryServiceImpl implements CategoryService {

    @Autowired
    private CategoryRepository categoryRepository;

    @Override
    public CategoryResponse add(CategoryRequest request) {

        CategoryEntity category = CategoryEntity.builder()
                .categoryId(UUID.randomUUID().toString())
                .name(request.getName())
                .description(request.getDescription())
                .bgColor(request.getBgColor())
                //.imgUrl(request.getImgUrl())
                .build();

        CategoryEntity savedCategory = categoryRepository.save(category);

        return mapToResponse(savedCategory);
    }

    @Override
    public List<CategoryResponse> getAll() {

        return categoryRepository.findAll()
                .stream()
                .map(this::mapToResponse)
                .collect(Collectors.toList());
    }

    // ✅ DELETE CATEGORY
    @Override
    public void delete(String categoryId) {

        CategoryEntity category = categoryRepository
                .findByCategoryId(categoryId)
                .orElseThrow(() ->
                        new RuntimeException("Category not found: " + categoryId)
                );

        categoryRepository.delete(category);
    }


    // 🔁 Entity → Response Mapper
    private CategoryResponse mapToResponse(CategoryEntity entity) {

        return CategoryResponse.builder()
                .categoryId(entity.getCategoryId())
                .name(entity.getName())
                .description(entity.getDescription())
                .bgColor(entity.getBgColor())
                .imgUrl(entity.getImgUrl())
                .createdAt(entity.getCreatedAt())
                .updatedAt(entity.getUpdatedAt())
                .build();
    }
}
