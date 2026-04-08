package com.ecommerce.inventory.modules.category.service;

import com.ecommerce.inventory.modules.category.model.Category;
import com.ecommerce.inventory.modules.category.repository.CategoryRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

/**
 * @author {USER}
 **/

@Service
public class CategoryService {
    private final CategoryRepository categoryRepository;

    public CategoryService(CategoryRepository categoryRepository) {
        this.categoryRepository = categoryRepository;
    }


    public List<Category> getAllCategories() {
        return (List<Category>) categoryRepository.findAll();
    }

    public Optional<Category> getCategoryById(Long id) {
        return categoryRepository.findById(id);
    }

    public Category createCategory(Category category) {
        if(category.getId() != null){
            Optional<Category> existing = getCategoryById(category.getId());
            if(existing.isPresent()) {
                throw new RuntimeException("this category "+category.getId()+"already exist");
            }
        }
        return categoryRepository.save(category);
    }

    public void deleteCategory(Long id) {
        categoryRepository.deleteById(id);
    }

}
