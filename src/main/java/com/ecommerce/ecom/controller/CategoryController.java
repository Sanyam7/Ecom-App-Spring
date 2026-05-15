package com.ecommerce.ecom.controller;


import com.ecommerce.ecom.model.Category;
import com.ecommerce.ecom.service.CategoryService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.server.ResponseStatusException;

import java.util.ArrayList;
import java.util.List;

@RestController
@RequestMapping("/api")
public class CategoryController{
    // Spring's IoC container does this for you at startup
//    CategoryService categoryService = new CategoryServiceImpl(); // because of @Service
//    CategoryController controller = new CategoryController(categoryService); // injects it

//    @Autowired
    private CategoryService categoryService;

    //Can also use autowire if not using constructor injection
    public CategoryController(CategoryService categoryService) {
        this.categoryService = categoryService;
    }

    @GetMapping("/public/categories")
//    @RequestMapping(value = "/public/categories", method = RequestMethod.GET)  This is another way to mapping your endpoints
    public List<Category> getAllCategories(){
        return categoryService.getAllCategories();
    }


    @PostMapping("/public/categories")
    public String createCategory(@RequestBody Category category){
        categoryService.createCategory(category);
        return "Category added successfully";
    }

    @DeleteMapping("/admin/categories/{categoryId}")
    public ResponseEntity<String> deleteCategory(@PathVariable Long categoryId){
        try{
            String status = categoryService.deleteCategory(categoryId);

            //Different ways of using response entity
            return new ResponseEntity<>(status, HttpStatus.OK);
//            return ResponseEntity.ok(status);

        } catch (ResponseStatusException e) {
            return new ResponseEntity<>(e.getReason(), e.getStatusCode());
        }
    }

    @PutMapping("/public/categories/{categoryId}")
    public ResponseEntity<String> updateCategory(@RequestBody Category category, @PathVariable Long categoryId){
        try{
            Category savedCategory = categoryService.updateCategory(category, categoryId);
            return new ResponseEntity<>("Category with ID " + categoryId + " Updated", HttpStatus.OK);
//            return ResponseEntity.ok(status);

        } catch (ResponseStatusException e) {
            return new ResponseEntity<>(e.getReason(), e.getStatusCode());
        }
    }
}
