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
    public CategoryResponse getAllCategories() {
        // Step 1: fetch every row (SELECT * FROM categories).
        // findAll() never returns null; with no rows it returns an empty list.
        List<Category> categories=categoryRepository.findAll();
        if(categories.isEmpty()){
            throw new APIException("No Category created till now.");
        }

        // Step 2: convert each Category entity into a CategoryDTO using ModelMapper,
        // so we only expose the DTO fields to the API instead of the database entity directly.
        List<CategoryDTO> categoryDTOS=categories.stream().map(category->modelMapper.map(category,CategoryDTO.class)).toList();

        // Step 3: wrap the DTO list in CategoryResponse (e.g. { "content": [...] }) and return it.
        CategoryResponse categoryResponse=new CategoryResponse();
        categoryResponse.setContent(categoryDTOS);

        return categoryResponse;
    }

    @Override
    public String createCategory(Category category) {
        // nextId++ uses the current value, then increases it by 1 for next time.
//        category.setCategoryId(nextId++);
//        categories.add(category);
        // Step 1: look up an existing row with the same name.
        // Spring Data builds the query from the method name:
        // SELECT ... FROM categories WHERE category_name = ?
        // It returns null if no row matches.
        Category savedCategory=categoryRepository.findByCategoryName(category.getCategoryName());

        // Step 2: a match means the name is taken, so reject the duplicate with an APIException.
        if(savedCategory!=null){
            throw new APIException("Category with the name "+savedCategory.getCategoryId()+" already exists!");
        }

        // Step 3: the id is null, so save() INSERTs a new row.
        categoryRepository.save(category);

        // Step 4: return a success message to the controller.
        return "Category added Succesfully";
    }

    @Override
    public String deleteCategory(Long categoryId) {
        // Step 1: fetch just this one row by primary key (SELECT ... WHERE category_id = ?).
        // findById returns an Optional (a box that may be empty).
        // orElseThrow -> if empty, throw a 404 error; otherwise unwrap and give us the Category.
        Category category=categoryRepository.findById(categoryId).orElseThrow(()->new ResourceNotFoundException("Category", "categoryId", categoryId.toString()));

        // Step 2: delete that row (DELETE FROM categories WHERE category_id = ?).
        categoryRepository.delete(category);

        // Step 3: return a success message to the controller (and then to the client).
        return "Category with "+categoryId+" deleted succesfully";
    }

    @Override
    public Category updateCategory(Category category, Long categoryId) {
        // Step 1: check the category exists. findById returns an Optional (a box that may be empty).
        // orElseThrow -> if empty, throw a 404 error; otherwise unwrap and give us the Category.
        Category savedCategory= categoryRepository.findById(categoryId).orElseThrow(()->new ResourceNotFoundException("Category", "categoryId", categoryId.toString()));

        // Step 2: copy the id from the URL onto the request-body object.
        // The JSON body usually has no id. save() INSERTS a new row when the id is null,
        // and UPDATES the existing row when the id is set. So this line makes it an update.
        category.setCategoryId(categoryId);

        // Step 3: save() sees the id, runs an UPDATE, and returns the saved entity.
        // NOTE: this replaces the whole row with the request body (like replaceOne in MongoDB),
        // so any field the client leaves out would become null.
        savedCategory=categoryRepository.save(category);


        
        // Step 4: return the updated category (the controller sends it back as JSON).
        return savedCategory;
    }
}

