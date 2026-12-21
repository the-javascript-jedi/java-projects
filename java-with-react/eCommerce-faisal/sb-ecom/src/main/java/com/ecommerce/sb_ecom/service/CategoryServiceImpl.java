package com.ecommerce.sb_ecom.service;

import com.ecommerce.sb_ecom.exceptions.APIException;
import com.ecommerce.sb_ecom.exceptions.ResourceNotFoundException;
import com.ecommerce.sb_ecom.model.Category;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

import com.ecommerce.sb_ecom.payload.CategoryDTO;
import com.ecommerce.sb_ecom.payload.CategoryResponse;
import com.ecommerce.sb_ecom.repositories.CategoryRepository;
import org.modelmapper.ModelMapper;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

// @Service registers this class as a Spring bean. Without it, Spring wouldn't know
// this class exists and couldn't inject it into the controller (that was the
// "required a bean of type CategoryService that could not be found" error).
@Service
public class CategoryServiceImpl implements CategoryService{

    // Temporary in-memory "database". The data is lost when the app restarts.
    // Declared as List (interface), created as ArrayList (implementation).
//    private List<Category> categories=new ArrayList<>();

    // final = must be set once in the constructor and can never be reassigned (so it can't be null later).
    private final CategoryRepository categoryRepository;
    private ModelMapper modelMapper;

    // Spring sees the single constructor and automatically passes in both beans
    // (CategoryRepository from Spring Data JPA, and ModelMapper from AppConfig).
    // No @Autowired needed when there's only one constructor.
    public CategoryServiceImpl(CategoryRepository categoryRepository, ModelMapper modelMapper) {
        this.categoryRepository = categoryRepository;
        this.modelMapper=modelMapper;
    }

    @Override
    public CategoryResponse getAllCategories(Integer pageNumber,Integer pageSize,String sortBy,String sortOrder) {
        // Build the requested sort rule; any order other than "asc" is treated as descending.
        Sort sortByAndOrder = sortOrder.equalsIgnoreCase("asc")
                ? Sort.by(sortBy).ascending()
                : Sort.by(sortBy).descending();

        // Ask the repository for only the requested page, sorted by the chosen field.
        Pageable pageDetails= PageRequest.of(pageNumber,pageSize,sortByAndOrder );
        Page<Category> categoryPage = categoryRepository.findAll(pageDetails);
        // Convert the categories on this page to DTOs for the API response.
        List<Category> categories=categoryPage.getContent();
        if(categories.isEmpty()){
            throw new APIException("No Category created till now.");
        }

        List<CategoryDTO> categoryDTOS=categories.stream().map(category->modelMapper.map(category,CategoryDTO.class)).toList();

        // Include the page's results and pagination details so clients can navigate pages.
        CategoryResponse categoryResponse=new CategoryResponse();
        categoryResponse.setContent(categoryDTOS);
        categoryResponse.setPageNumber(categoryPage.getNumber());
        categoryResponse.setPageSize(categoryPage.getSize());
        categoryResponse.setTotalElements(categoryPage.getTotalElements());
        categoryResponse.setTotalPages(categoryPage.getTotalPages());
        categoryResponse.setLastPage(categoryPage.isLast());
        return categoryResponse;
    }

    @Override
    public CategoryDTO createCategory(CategoryDTO categoryDTO) {
        // Convert the request DTO to the entity used by the repository.
        Category categoryEntity = modelMapper.map(categoryDTO, Category.class);

        // Reject the request if a category with this name is already stored.
        Category existingCategory = categoryRepository.findByCategoryName(categoryEntity.getCategoryName());
        if (existingCategory != null) {
            throw new APIException("Category with the name " + existingCategory.getCategoryName() + " already exists!");
        }

        // Save the new entity, then return the persisted values as a DTO.
        Category savedCategory = categoryRepository.save(categoryEntity);
        return modelMapper.map(savedCategory, CategoryDTO.class);
    }

    @Override
    public CategoryDTO deleteCategory(Long categoryId) {
        // Step 1: fetch just this one row by primary key (SELECT ... WHERE category_id = ?).
        // findById returns an Optional (a box that may be empty).
        // orElseThrow -> if empty, throw a 404 error; otherwise unwrap and give us the Category.
        Category category=categoryRepository.findById(categoryId).orElseThrow(()->new ResourceNotFoundException("Category", "categoryId", categoryId.toString()));

        // Step 2: delete that row (DELETE FROM categories WHERE category_id = ?).
        categoryRepository.delete(category);

        // Step 3: return a success message to the controller (and then to the client).
        return modelMapper.map(category, CategoryDTO.class);
    }

    @Override
    public CategoryDTO updateCategory(CategoryDTO categoryDTO, Long categoryId) {
        // Step 1: Find the row identified by the ID in the URL.
        // findById returns an Optional because that row might not exist.
        // If it is missing, throw ResourceNotFoundException; otherwise keep the entity
        // so we can update the existing database row instead of creating a new one.
        Category existingCategory = categoryRepository.findById(categoryId)
                .orElseThrow(() -> new ResourceNotFoundException("Category", "categoryId", categoryId.toString()));

        // Step 2: Use the URL ID as the source of truth. The client may send an ID
        // in the JSON body, but it must not change which category this request updates.
        categoryDTO.setCategoryId(categoryId);

        // Step 3: Copy matching fields (categoryId and categoryName) from the DTO
        // onto the entity we fetched. ModelMapper does this field-to-field conversion.
        modelMapper.map(categoryDTO, existingCategory);

        // Step 4: Save the changed entity. Because it has an existing ID, JPA updates
        // that row. Then convert the saved entity back to a DTO for the API response.
        Category updatedCategory = categoryRepository.save(existingCategory);
        return modelMapper.map(updatedCategory, CategoryDTO.class);
    }
}

