package com.examly.springapp.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.examly.springapp.model.Borrow;
import com.examly.springapp.service.BorrowService;

@RestController
@RequestMapping("/borrow")
public class BorrowController {
    @Autowired
    private BorrowService borrowService;
    @PostMapping
    public ResponseEntity<Borrow> addBorrow(@RequestBody Borrow borrow){
        Borrow saved=borrowService.addBorrow(borrow);
        if(saved!=null){
            return new ResponseEntity<>(saved,HttpStatus.CREATED);
        }
        return new ResponseEntity<>(saved,HttpStatus.INTERNAL_SERVER_ERROR);
    }

    @GetMapping("/{id}")
    public ResponseEntity<Borrow> getById(@PathVariable Long id){
        Borrow saved=borrowService.getById(id).orElse(null);
        if(saved!=null){
            return new ResponseEntity<>(saved,HttpStatus.OK);
        }
        return new ResponseEntity<>(saved,HttpStatus.INTERNAL_SERVER_ERROR);
    }

    @GetMapping
    public ResponseEntity<List<Borrow>> getAll(){
        return ResponseEntity.ok(borrowService.getAll());
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Borrow> deleteBorrow(@PathVariable Long id){
        borrowService.deleteBorrow(id);
        return ResponseEntity.ok().build();
    }

}
