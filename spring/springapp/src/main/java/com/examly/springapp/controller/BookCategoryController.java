package com.examly.springapp.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import com.examly.springapp.model.BookCategory;
import com.examly.springapp.service.BookCategoryService;
@RestController
@RequestMapping("/api")
public class BookCategoryController {
  @Autowired
  private BookCategoryService bookCategoryService;
  @PostMapping("/book-categories")
  public ResponseEntity<BookCategory> addBookCategory(
      @RequestBody BookCategory bookCategory) {
    if (bookCategory == null) {
      return new ResponseEntity<>(HttpStatus.BAD_REQUEST);
    }
    BookCategory saved = bookCategoryService.addBook(bookCategory);
    return new ResponseEntity<>(saved, HttpStatus.CREATED);
  }
  @GetMapping("/book-categories")
  public ResponseEntity<List<BookCategory>> getAllBookCategories() {
    List<BookCategory> list = bookCategoryService.getAll();
    if (list.isEmpty()) {
      return new ResponseEntity<>(HttpStatus.NO_CONTENT);
    }
    return new ResponseEntity<>(list, HttpStatus.OK);
  }
  @GetMapping("/book-categories/{id}")
  public ResponseEntity<?> getCategoryById(@PathVariable long id) {
    BookCategory category = bookCategoryService.getById(id);
    System.out.println("Value from path var: "+id);
    if (category == null) {
      return new ResponseEntity<>("Book category not found.", HttpStatus.NOT_FOUND);
    }
    System.out.println(category.toString());
    return new ResponseEntity<>(category, HttpStatus.OK);
  }
  @PutMapping("/book-categories/{id}")
  public ResponseEntity<BookCategory> updateBookCategory(
      @PathVariable long id,
      @RequestBody(required = false) BookCategory bookCategory) {
    if (bookCategory == null) {
      return new ResponseEntity<>(HttpStatus.BAD_REQUEST);
    }
    BookCategory existing = bookCategoryService.getById(id);
    if (existing == null) {
      return new ResponseEntity<>(HttpStatus.NOT_FOUND);
    }
    existing.setCategoryName(bookCategory.getCategoryName());
    return new ResponseEntity<>(
        bookCategoryService.addBook(existing),
        HttpStatus.OK
    );
  }
  @DeleteMapping("/{id}")
  public ResponseEntity<BookCategory> deleteBookcategory(@PathVariable Long id) {
    bookCategoryService.deleteBookcategory(id);
    return ResponseEntity.ok().build();
  }
  @GetMapping("/book-categories/page/{page}/{size}")
  public Page<BookCategory> getCategorieswithPagination(
    @PathVariable int page,
    @PathVariable int size) {
  return bookCategoryService.getCategorieswithPagination(page, size);
  }
}
