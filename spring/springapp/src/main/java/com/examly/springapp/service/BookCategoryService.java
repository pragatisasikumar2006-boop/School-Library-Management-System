package com.examly.springapp.service;

import java.util.List;

import org.springframework.data.domain.Page;
import org.springframework.stereotype.Service;

import com.examly.springapp.model.BookCategory;

@Service
public interface BookCategoryService {
  BookCategory addBook(BookCategory bookCategory);
  List<BookCategory> getAll();
  BookCategory getById(Long id);
  BookCategory updateBookCategory(Long id,BookCategory bookCategory);
  Page<BookCategory> getCategorieswithPagination(int page, int size);
  void deleteBookcategory(Long id);
}
