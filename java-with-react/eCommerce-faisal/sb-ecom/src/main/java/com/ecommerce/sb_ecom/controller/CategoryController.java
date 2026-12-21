package com.ecommerce.sb_ecom.controller;

import com.ecommerce.sb_ecom.config.AppConstants;
import com.ecommerce.sb_ecom.model.*;
import com.ecommerce.sb_ecom.payload.CategoryDTO;
import com.ecommerce.sb_ecom.payload.CategoryResponse;
import com.ecommerce.sb_ecom.service.CategoryService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.server.ResponseStatusException;

import java.util.ArrayList;
import java.util.List;


// @RestController = this class handles HTTP requests, and whatever the methods
// return is sent back to the client as JSON (like an Express router returning res.json()).
@RestController
@RequestMapping("/api")
public class CategoryController {

    // Constructor injection: Spring sees this constructor needs a CategoryService,
    // looks for a bean of that type (CategoryServiceImpl, marked with @Service),
    // and passes it in automatically. We never write "new CategoryServiceImpl()" ourselves.
    public CategoryController(CategoryService categoryService) {
        this.categoryService = categoryService;
    }

    // The controller depends on the INTERFACE, not the implementation,
    // so the implementation can be swapped later without touching this class.
    private CategoryService categoryService;

    // GET /api/public/categories -> returns all categories wrapped in CategoryResponse ({ "content": [...] }).
    // The controller only handles the web layer; the actual work is delegated to the service.
    @GetMapping ("/public/categories")
    public ResponseEntity<CategoryResponse> getACategories(
            // Use configured defaults when the client omits paging or sorting options.
            @RequestParam(name="pageNumber", defaultValue = AppConstants.PAGE_NUMBER,required = false) Integer pageNumber,
            @RequestParam(name="pageSize", defaultValue = AppConstants.PAGE_SIZE,required = false) Integer pageSize,
            @RequestParam(name="sortBy",defaultValue = AppConstants.SORT_CATEGORIES_BY,required = false) String sortBy,
            @RequestParam(name="sortOrder",defaultValue = AppConstants.SORT_DIR,required = false) String sortOrder){
        // Pass the client's paging and sorting choices to the service and return its response.
        CategoryResponse categoryResponse=categoryService.getAllCategories(pageNumber,pageSize,sortBy,sortOrder);
       return new ResponseEntity<>(categoryResponse,HttpStatus.OK);
    }

    // Accepts a validated CategoryDTO, delegates creation to the service, and returns
    // the saved DTO with HTTP 201 Created.
    @PostMapping("/public/categories")
    public ResponseEntity<CategoryDTO> createCategory(@Valid @RequestBody CategoryDTO categoryDTO){
       // Call the service once; it returns the newly created category as a DTO.
       CategoryDTO savedCategoryDTO=categoryService.createCategory(categoryDTO);
       return new ResponseEntity<>(savedCategoryDTO,HttpStatus.CREATED) ;
    }

    // DELETE /api/admin/categories/5 -> deletes the category with id 5.
    // {categoryId} in the URL is a path variable; @PathVariable copies its value
    // into the method parameter (like req.params.categoryId in Express).
    // Fix: the return type was String but we returned a ResponseEntity, which caused
    // "Cannot infer type arguments for ResponseEntity<>". Declaring the return type as
    // ResponseEntity<String> lets us control both the body and the HTTP status code.
    @DeleteMapping("/admin/categories/{categoryId}")
    public ResponseEntity<CategoryDTO> deleteCategory(@PathVariable Long categoryId){
   CategoryDTO deletedCategory = categoryService.deleteCategory(categoryId);
            return new ResponseEntity<>(deletedCategory, HttpStatus.OK);

    }


    @PutMapping("/admin/categories/{categoryId}")
    public ResponseEntity<CategoryDTO> updateCategory(@Valid @RequestBody CategoryDTO categoryDTO,@PathVariable Long categoryId){
        // @RequestBody converts the JSON request body into a CategoryDTO.
        // @PathVariable reads categoryId from the URL, for example PUT /admin/categories/5.
        // The controller passes both values to the service, which finds and updates the row.
        CategoryDTO updatedCategory = categoryService.updateCategory(categoryDTO,categoryId);

        // Return the updated category as JSON with HTTP 200 OK.
        return new ResponseEntity<>(updatedCategory, HttpStatus.OK);
    }

}
