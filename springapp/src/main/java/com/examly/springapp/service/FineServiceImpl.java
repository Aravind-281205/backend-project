package com.examly.springapp.service;

import com.examly.springapp.model.Fine;
import com.examly.springapp.repository.FineRepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class FineServiceImpl implements FineService {

    @Autowired
    private FineRepo fineRepository;

    @Override
    public Fine addFine(Fine fine) {
        return fineRepository.save(fine);
    }

    @Override
    public List<Fine> getAllFines() {
        return fineRepository.findAll();
    }

    @Override
    public List<Fine> getFinesByMemberId(Long memberId) {
        return fineRepository.findByMemberId(memberId);
    }

    @Override
    public Fine payFine(Long id) {
        Optional<Fine> fineOpt = fineRepository.findById(id);
        if (fineOpt.isPresent()) {
            Fine fine = fineOpt.get();
            fine.setPaid(true);
            return fineRepository.save(fine);
        }
        return null;
    }
    @Override
public Optional<Fine> getFineById(Long id) {
    return fineRepository.findById(id);
}
@Override
public Fine updateFine(Long id, Fine fine) {
    Optional<Fine> existing = fineRepository.findById(id);
    if(existing.isPresent()) {
        Fine f = existing.get();
        f.setAmount(fine.getAmount());
        f.setFineDate(fine.getFineDate());
        f.setPaid(fine.isPaid());
        return fineRepository.save(f);
    }
    return null;
}

@Override
public void deleteFine(Long id) {
    fineRepository.deleteById(id);
}

@Override
public Fine patchFine(Long id, Fine fine) {
    Optional<Fine> existing = fineRepository.findById(id);
    if(existing.isPresent()) {
        Fine f = existing.get();
        if(fine.getAmount() != null) f.setAmount(fine.getAmount());
        if(fine.getFineDate() != null) f.setFineDate(fine.getFineDate());
        f.setPaid(fine.isPaid()); // boolean, optional to patch
        return fineRepository.save(f);
    }
    return null;
}


}
