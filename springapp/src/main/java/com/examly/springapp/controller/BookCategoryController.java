package com.examly.springapp.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Sort;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import com.examly.springapp.model.BookCategory;
import com.examly.springapp.repository.BookCategoryRepo;
import com.examly.springapp.service.BookCategoryService;
import java.util.List;

@RestController
@RequestMapping("/api")
public class BookCategoryController {
    
    @Autowired
    private BookCategoryService bookCategoryService;
    
    @Autowired
    private BookCategoryRepo bookCategoryRepo;
    
    @PostMapping("/book-categories")
    public ResponseEntity<BookCategory> createCategory(@RequestBody BookCategory category) {
        BookCategory saved = bookCategoryService.save(category);
        return ResponseEntity.status(HttpStatus.CREATED).body(saved);
    }
    
    @GetMapping("/book-categories")
    public ResponseEntity<List<BookCategory>> getAllCategories() {
        List<BookCategory> categories = bookCategoryService.findAll();
        if (categories.isEmpty()) {
            return ResponseEntity.status(HttpStatus.NO_CONTENT).build();
        }
        return ResponseEntity.ok(categories);
    }
    
    @GetMapping("/book-categories/{id}")
    public ResponseEntity<?> getCategoryById(@PathVariable int id) {
        BookCategory category = bookCategoryService.findById(id);
        if (category == null) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body("Book category not found");
        }
        return ResponseEntity.ok(category);
    }
    
    @PutMapping("/book-categories/{id}")
    public ResponseEntity<BookCategory> updateCategory(@PathVariable int id, @RequestBody BookCategory category) {
        if (bookCategoryService.findById(id) == null) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND).build();
        }
        BookCategory updated = bookCategoryService.update(id, category);
        return ResponseEntity.ok(updated);
    }
    
    @DeleteMapping("/book-categories/{id}")
    public ResponseEntity<Void> deleteCategory(@PathVariable int id) {
        if (bookCategoryService.findById(id) == null) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND).build();
        }
        bookCategoryService.deleteById(id);
        return ResponseEntity.ok().build();
    }
    
    @GetMapping("/book-categories/page/{pageNumber}/{pageSize}")
    public ResponseEntity<Page<BookCategory>> getCategoriesPaginated(
            @PathVariable int pageNumber, 
            @PathVariable int pageSize) {
        Page<BookCategory> page = bookCategoryRepo.findAll(PageRequest.of(pageNumber, pageSize, Sort.by("categoryId")));
        return ResponseEntity.ok(page);
    }
}
