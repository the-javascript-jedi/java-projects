package com.ecommerce.sb_ecom.service;

import com.ecommerce.sb_ecom.model.Category;
import com.ecommerce.sb_ecom.payload.CategoryDTO;
import com.ecommerce.sb_ecom.payload.CategoryResponse;

import java.util.List;

// An interface is a contract: it lists WHAT the service can do, not HOW.
// CategoryServiceImpl provides the actual code. The controller only knows this interface.
public interface CategoryService {
// Return every category.
CategoryResponse getAllCategories(Integer pageNumber, Integer pageSize,String sortBy,String sortOrder);
// Add a new category.
CategoryDTO createCategory(CategoryDTO category);
// Delete a category by id and return a message saying what happened.
CategoryDTO deleteCategory(Long categoryId);
// Update the category with this id using the data in `category`; returns the saved result.
CategoryDTO updateCategory(CategoryDTO categoryDTO, Long categoryId);
}
