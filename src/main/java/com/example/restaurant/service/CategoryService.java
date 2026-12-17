
package com.example.restaurant.service;

import com.example.restaurant.dto.CategoryResponse;
import com.example.restaurant.entity.Category;
import com.example.restaurant.mapper.CategoryMapper;
import com.example.restaurant.repository.CategoryRepository;
import org.springframework.stereotype.Service;
import com.example.restaurant.exception.CategoryNotFoundException;
import com.example.restaurant.dto.CategoryRequest;
import java.util.List;

@Service
public class CategoryService {

    private final CategoryRepository categoryRepository;

    public CategoryService(CategoryRepository categoryRepository) {
        this.categoryRepository = categoryRepository;
    }
    public CategoryResponse getCategoryById(Long id) {

        Category category = categoryRepository.findById(id)
                .orElseThrow(() -> new CategoryNotFoundException(id));

        return CategoryMapper.toResponse(category);
    }

    public CategoryResponse createCategory(CategoryRequest request) {

        Category category = new Category();
        category.setName(request.name());

        Category savedCategory = categoryRepository.save(category);

        return CategoryMapper.toResponse(savedCategory);
    }

    public List<CategoryResponse> getAllCategories() {

        List<Category> categories = categoryRepository.findAll();

        return categories.stream()
                .map(CategoryMapper::toResponse)
                .toList();
    }
}
