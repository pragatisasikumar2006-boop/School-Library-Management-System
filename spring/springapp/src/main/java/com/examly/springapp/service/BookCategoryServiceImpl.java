package com.examly.springapp.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import com.examly.springapp.model.BookCategory;
import com.examly.springapp.repository.BookCategoryRepo;

@Service
public class BookCategoryServiceImpl implements BookCategoryService {
  @Autowired
  BookCategoryRepo bookcategoryRepo;

  @Override
  public BookCategory addBook(BookCategory bookCategory) {
    return bookcategoryRepo.save(bookCategory);
  }

  @Override
  public List<BookCategory> getAll() {
    return bookcategoryRepo.findAll();
  }

  @Override
  public BookCategory getById(Long id) {
    return bookcategoryRepo.findById(id).orElse(null);
  }

  @Override
  public BookCategory updateBookCategory(Long id, BookCategory bookCategory) {
    BookCategory existing=bookcategoryRepo.findById(id).orElse(null);
    if(existing!=null){
      existing.setCategoryName(bookCategory.getCategoryName());
      return bookcategoryRepo.save(existing);
    }
    return null;
  }
  
  @Override
  public Page<BookCategory> getCategorieswithPagination(int page, int size) {
    Pageable pageable = PageRequest.of(page, size);
    return bookcategoryRepo.findAll(pageable);
  }


 @Override
 public void deleteBookcategory(Long id) {
  if(bookcategoryRepo.existsById(id)){
    bookcategoryRepo.deleteById(id);
  }
 }
}