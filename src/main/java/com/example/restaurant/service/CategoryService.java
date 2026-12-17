
package com.example.restaurant.service;
import com.example.restaurant.repository.MenuItemRepository;
import com.example.restaurant.exception.ConflictException;
import com.example.restaurant.dto.CategoryResponse;
import com.example.restaurant.dto.MenuItemResponse;
import com.example.restaurant.mapper.MenuItemMapper;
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
    private final MenuItemRepository menuItemRepository;

    public CategoryService(
            CategoryRepository categoryRepository,
            MenuItemRepository menuItemRepository) {

        this.categoryRepository = categoryRepository;
        this.menuItemRepository = menuItemRepository;
        }
    public CategoryResponse getCategoryById(Long id) {

        Category category = categoryRepository.findById(id)
                .orElseThrow(() -> new CategoryNotFoundException(id));

        return CategoryMapper.toResponse(category);
    }
    public List<MenuItemResponse> getMenuItemsByCategory(Long id) {

        categoryRepository.findById(id)
                .orElseThrow(() -> new CategoryNotFoundException(id));

        return menuItemRepository.findByCategory_Id(id)
                .stream()
                .map(MenuItemMapper::toResponse)
                .toList();
    }
    public CategoryResponse createCategory(CategoryRequest request) {

        Category category = new Category();
        category.setName(request.name());

        Category savedCategory = categoryRepository.save(category);

        return CategoryMapper.toResponse(savedCategory);
    }
    public CategoryResponse updateCategory(Long id, CategoryRequest request) {

        Category category = categoryRepository.findById(id)
                .orElseThrow(() -> new CategoryNotFoundException(id));

        category.setName(request.name());

        Category updatedCategory = categoryRepository.save(category);

        return CategoryMapper.toResponse(updatedCategory);
    }

    public void deleteCategory(Long id) {

        Category category = categoryRepository.findById(id)
                .orElseThrow(() -> new CategoryNotFoundException(id));

        if (menuItemRepository.existsByCategory_Id(id)) {
            throw new ConflictException(
                    "Cannot delete category because it has menu items"
            );
        }

        categoryRepository.delete(category);
    }
    public List<CategoryResponse> getAllCategories() {

        List<Category> categories = categoryRepository.findAll();

        return categories.stream()
                .map(CategoryMapper::toResponse)
                .toList();
    }

}
