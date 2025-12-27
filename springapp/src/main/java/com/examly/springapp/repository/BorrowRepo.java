package com.examly.springapp.repository;

import com.examly.springapp.model.Borrow;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

public interface BorrowRepo extends JpaRepository<Borrow, Long> {
    List<Borrow> findByMemberId(Long memberId);
    List<Borrow> findByReturnedFalse();
}
