package com.portfolio.billingsoftware.service;

import com.portfolio.billingsoftware.io.CategoryRequest;
import com.portfolio.billingsoftware.io.CategoryResponse;
import java.util.List;

public interface CategoryService {
    CategoryResponse add(CategoryRequest request);
    List<CategoryResponse> read();
    void delete(String categoryId);
}
