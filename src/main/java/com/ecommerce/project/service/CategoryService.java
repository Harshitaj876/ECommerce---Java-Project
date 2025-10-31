package com.ecommerce.project.service;

import com.ecommerce.project.payload.CategoryDTO;
import com.ecommerce.project.payload.CategoryResponse;

public interface CategoryService {
    CategoryResponse GetAllCategories(Integer pageNumber, Integer pageSize, String sortBy, String sortOrder);
    CategoryDTO CreateCategory(CategoryDTO categoryDTO);
    CategoryDTO DeleteCategory(Long categoryId);
    CategoryDTO UpdateCategory(CategoryDTO categoryDTO, Long categoryId);
}
