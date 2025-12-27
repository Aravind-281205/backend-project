package com.examly.springapp.service;

import com.examly.springapp.model.Borrow;
import com.examly.springapp.repository.BorrowRepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.List;
import java.util.Optional;

@Service
public class BorrowServiceImpl implements BorrowService {

    @Autowired
    private BorrowRepo borrowRepository;

    @Override
    public Borrow borrowBook(Borrow borrow) {
        return borrowRepository.save(borrow);
    }

    @Override
    public List<Borrow> getAllBorrows() {
        return borrowRepository.findAll();
    }

    // Read by ID
    @Override
    public Optional<Borrow> getBorrowById(Long id) {
        return borrowRepository.findById(id);
    }

    @Override
    public List<Borrow> getBorrowsByMemberId(Long memberId) {
        return borrowRepository.findByMemberId(memberId);
    }

    @Override
    public Borrow updateBorrow(Long id, Borrow borrow) {
        Optional<Borrow> existing = borrowRepository.findById(id);
        if(existing.isPresent()){
            Borrow b = existing.get();
            b.setBookId(borrow.getBookId());
            b.setMemberId(borrow.getMemberId());
            b.setBorrowDate(borrow.getBorrowDate());
            b.setDueDate(borrow.getDueDate());
            b.setReturned(borrow.isReturned());
            return borrowRepository.save(b);
        }
        return null;
    }

    @Override
    public Borrow returnBook(Long id) {
        Optional<Borrow> existing = borrowRepository.findById(id);
        if(existing.isPresent()){
            Borrow b = existing.get();
            b.setReturned(true);
            return borrowRepository.save(b);
        }
        return null;
    }

    @Override
    public void deleteBorrow(Long id) {
        borrowRepository.deleteById(id);
    }
}
