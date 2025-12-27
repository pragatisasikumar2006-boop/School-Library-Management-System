package com.examly.springapp.service;

import java.util.List;

import org.springframework.stereotype.Service;

import com.examly.springapp.model.Borrow;

@Service
public interface BorrowService {
    Borrow addBorrow(Borrow borrow);
    List<Borrow> getAll();
    Borrow getById(Long id);
    Borrow updateBorrow(Long id,Borrow borrow);
    void deleteBorrow(Long id);
    
}
