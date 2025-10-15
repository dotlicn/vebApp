package org.example.projekatvebserver.service;

import org.example.projekatvebserver.entities.Category;
import org.example.projekatvebserver.repository.category.CategoryRepository;

import javax.inject.Inject;
import java.util.List;

public class CategoryService {
    @Inject
    private CategoryRepository categoryRepository;

    public Category addCategory(Category category) {
        return categoryRepository.addCategory(category);
    }

    public Category updateCategory(Category category) {
        return categoryRepository.updateCategory(category);
    }

    public void deleteCategory(Integer id) {
        this.categoryRepository.deleteCategory(id);
    }
    public List<Category> find10Categories(int page) {
        return this.categoryRepository.find10Categories(page);

    }

    public List<Category> findAllCategories() {
        return categoryRepository.findAllCategories();
    }
    public Category findCategoryById(Integer id) {
        return categoryRepository.findCategoryById(id);
    }
}
