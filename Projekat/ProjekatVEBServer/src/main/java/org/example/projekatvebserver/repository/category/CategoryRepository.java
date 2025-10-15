package org.example.projekatvebserver.repository.category;

import org.example.projekatvebserver.entities.Category;

import java.util.List;

public  interface CategoryRepository {

     Category addCategory(Category category);
     void deleteCategory(Integer id);
     List<Category> findAllCategories();
     Category updateCategory(Category category);
     Category findCategoryById(Integer id);
     List<Category> find10Categories(int page);
}
