package com.examly.springapp.controller;

import com.examly.springapp.model.Borrow;
import com.examly.springapp.service.BorrowService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/api/borrow")
public class BorrowController {

    @Autowired
    private BorrowService borrowService;

    @PostMapping
    public ResponseEntity<Borrow> borrowBook(@RequestBody Borrow borrow) {
        return ResponseEntity.ok(borrowService.borrowBook(borrow));
    }

    @GetMapping
    public ResponseEntity<List<Borrow>> getAllBorrows() {
        return ResponseEntity.ok(borrowService.getAllBorrows());
    }

    @GetMapping("/{id}")
    public ResponseEntity<Borrow> getBorrowById(@PathVariable Long id) {
        return borrowService.getBorrowById(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @GetMapping("/member/{memberId}")
    public ResponseEntity<List<Borrow>> getBorrowsByMember(@PathVariable Long memberId) {
        return ResponseEntity.ok(borrowService.getBorrowsByMemberId(memberId));
    }

    @PutMapping("/return/{id}")
    public ResponseEntity<Borrow> returnBook(@PathVariable Long id) {
        Borrow borrow = borrowService.returnBook(id);
        if (borrow != null) return ResponseEntity.ok(borrow);
        return ResponseEntity.notFound().build();
    }
@PutMapping("/{id}")
public ResponseEntity<Borrow> updateBorrow(@PathVariable Long id, @RequestBody Borrow borrow) {
    Optional<Borrow> existing = borrowService.getBorrowById(id);
    if(existing.isPresent()){
        Borrow b = existing.get();
        b.setBookId(borrow.getBookId());
        b.setBorrowDate(borrow.getBorrowDate());
        b.setDueDate(borrow.getDueDate());
        b.setReturned(borrow.isReturned());
        Borrow updated = borrowService.borrowBook(b);
        return ResponseEntity.ok(updated);
    }
    return ResponseEntity.notFound().build();
}

@PatchMapping("/return/{id}")
public ResponseEntity<Borrow> patchReturnBook(@PathVariable Long id){
    Borrow updated = borrowService.returnBook(id);
    if(updated != null) return ResponseEntity.ok(updated);
    return ResponseEntity.notFound().build();
}

@DeleteMapping("/{id}")
public ResponseEntity<Void> deleteBorrow(@PathVariable Long id){
    borrowService.deleteBorrow(id);
    return ResponseEntity.noContent().build();
}

}
