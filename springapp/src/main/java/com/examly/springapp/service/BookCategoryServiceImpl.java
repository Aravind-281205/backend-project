package com.examly.springapp.service;

import com.examly.springapp.model.BookCategory;
import com.examly.springapp.repository.BookCategoryRepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class BookCategoryServiceImpl implements BookCategoryService {
    
    @Autowired
    private BookCategoryRepo bookCategoryRepo;
    
    @Override
    public BookCategory save(BookCategory category) {
        return bookCategoryRepo.save(category);
    }
    
    @Override
    public List<BookCategory> findAll() {
        return bookCategoryRepo.findAll();
    }
    
    @Override
    public BookCategory findById(int id) {
        return bookCategoryRepo.findById(id).orElse(null);
    }
    
    @Override
    public BookCategory update(int id, BookCategory category) {
        category.setCategoryId(id);
        return bookCategoryRepo.save(category);
    }
    
    @Override
    public void deleteById(int id) {
        bookCategoryRepo.deleteById(id);
    }
}
