package com.examly.springapp.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.examly.springapp.model.Fine;
import com.examly.springapp.repository.FineRepo;

@Service
public class FineServiceImpl implements FineService {

    @Autowired
    private FineRepo fineRepo;

    @Override
    public Fine addFine(Fine fine) {
        return fineRepo.save(fine);
    }

    @Override
    public List<Fine> getAll() {
        return fineRepo.findAll();
    }

    @Override
    public Fine getById(Long id) {
        return fineRepo.findById(id).orElse(null);
    }

    @Override
    public Fine updateFine(Long id, Fine fine) {
        Fine existing = fineRepo.findById(id).orElse(null);

        if (existing != null) {
            existing.setAmount(fine.getAmount());
            return fineRepo.save(existing);
        }
        return null;
    }

    @Override
    public void deleteFine(Long id) {
        if (fineRepo.existsById(id)) {
            fineRepo.deleteById(id);
        }
    }
}


