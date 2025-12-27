package com.examly.springapp.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.examly.springapp.model.Borrow;
import com.examly.springapp.repository.BorrowRepo;

@Service
public class BorrowServiceImpl implements BorrowService {
    @Autowired
    private BorrowRepo borrowRepo;
    @Override
    public Borrow addBorrow(Borrow borrow) {
        return borrowRepo.save(borrow);
    }

    @Override
    public List<Borrow> getAll() {
        return borrowRepo.findAll();    
    }

    @Override
    public Borrow getById(Long id) {
        return borrowRepo.findById(id).orElse(null);
    }

    @Override
    public Borrow updateBorrow(Long id,Borrow borrow) {
        Borrow existing=borrowRepo.findById(id).orElse(null);
        if(existing!=null){
            existing.setBorrowDate(borrow.getBorrowDate());
            existing.setReturnDate(borrow.getReturnDate());
        }
        return null;    
    }

    @Override
    public void deleteBorrow(Long id) {
        if(borrowRepo.existsById(id)){
            borrowRepo.deleteById(id);
        }   
    }
}
