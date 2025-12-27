package com.examly.springapp.service;

import com.examly.springapp.model.BookCategory;
import java.util.List;

public interface BookCategoryService {
    BookCategory save(BookCategory category);
    List<BookCategory> findAll();
    BookCategory findById(int id);
    BookCategory update(int id, BookCategory category);
    void deleteById(int id);
}
