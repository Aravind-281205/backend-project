package com.examly.springapp.service;

import com.examly.springapp.model.Borrow;
import java.util.List;
import java.util.Optional;

public interface BorrowService {

    // Create
    Borrow borrowBook(Borrow borrow);

    // Read
    List<Borrow> getAllBorrows();
    Optional<Borrow> getBorrowById(Long id);
    List<Borrow> getBorrowsByMemberId(Long memberId);

    Borrow updateBorrow(Long id, Borrow borrow); // full update
    Borrow returnBook(Long id); // partial update, mark returned

    void deleteBorrow(Long id);
}
