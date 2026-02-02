package com.billing.server.service;

import com.billing.server.io.CategoryRequest;
import com.billing.server.io.CategoryResponse;

import java.util.List;

public interface CategoryService {

    CategoryResponse add(CategoryRequest request);

    List<CategoryResponse> getAll();

    void delete(String CategoryId);
}
