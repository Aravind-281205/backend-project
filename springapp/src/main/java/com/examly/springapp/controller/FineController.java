package com.examly.springapp.controller;

import com.examly.springapp.model.Fine;
import com.examly.springapp.service.FineService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/api/fine")
public class FineController {

    @Autowired
    private FineService fineService;

    @PostMapping
    public ResponseEntity<Fine> addFine(@RequestBody Fine fine) {
        return ResponseEntity.ok(fineService.addFine(fine));
    }

    @GetMapping
    public ResponseEntity<List<Fine>> getAllFines() {
        return ResponseEntity.ok(fineService.getAllFines());
    }

    @GetMapping("/{id}")
    public ResponseEntity<Fine> getFineById(@PathVariable Long id) {
        Optional<Fine> fineOpt = fineService.getFineById(id);
        return fineOpt.map(ResponseEntity::ok).orElse(ResponseEntity.notFound().build());
    }

    @GetMapping("/member/{memberId}")
    public ResponseEntity<List<Fine>> getFinesByMember(@PathVariable Long memberId) {
        return ResponseEntity.ok(fineService.getFinesByMemberId(memberId));
    }

    @PutMapping("/pay/{id}")
    public ResponseEntity<Fine> payFine(@PathVariable Long id) {
        Fine fine = fineService.payFine(id);
        if (fine != null) return ResponseEntity.ok(fine);
        return ResponseEntity.notFound().build();
    }
@PutMapping("/{id}")
public ResponseEntity<Fine> updateFine(@PathVariable Long id, @RequestBody Fine fine) {
    Fine updated = fineService.updateFine(id, fine);
    if(updated != null) return ResponseEntity.ok(updated);
    return ResponseEntity.notFound().build();
}

@PatchMapping("/{id}")
public ResponseEntity<Fine> patchFine(@PathVariable Long id, @RequestBody Fine fine) {
    Fine updated = fineService.patchFine(id, fine);
    if(updated != null) return ResponseEntity.ok(updated);
    return ResponseEntity.notFound().build();
}

@DeleteMapping("/{id}")
public ResponseEntity<Void> deleteFine(@PathVariable Long id){
    fineService.deleteFine(id);
    return ResponseEntity.noContent().build();
}

}
