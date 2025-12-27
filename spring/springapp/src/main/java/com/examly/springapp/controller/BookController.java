package com.examly.springapp.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.examly.springapp.model.Book;
import com.examly.springapp.service.BookService;

@RestController
@RequestMapping("/api/books")

public class BookController {
  @Autowired
  private BookService bookService;
  @PostMapping
  public ResponseEntity<Book> addBook(@RequestBody Book book) {
    return new ResponseEntity<>(bookService.addBook(book), HttpStatus.CREATED);
  }
  @GetMapping
  public ResponseEntity<List<Book>> getAllBooks() {
    return ResponseEntity.ok(bookService.getAllBooks());
  }
  @GetMapping("/{id}")
  public ResponseEntity<Book> getBookById(@PathVariable Long id) {
    return ResponseEntity.ok(bookService.getBookById(id));
  }
  @PutMapping("/{id}")
  public ResponseEntity<Book> updateBook(@PathVariable Long id, @RequestBody Book book) {
    return ResponseEntity.ok(bookService.updateBook(id, book));
  }
  @GetMapping("/title/{title}")
  public ResponseEntity<?> getBookByTitle(@PathVariable String title) {
    List<Book> books = bookService.getBooksByTitle(title);
    if (books == null || books.isEmpty()) {
      return ResponseEntity .status(HttpStatus.NOT_FOUND).body("No book found with title: "+title);
    }
    return ResponseEntity.ok(books);
}
@GetMapping("/category/{categoryName}")
public ResponseEntity<List<Book>> getBooksByCategoryName(@PathVariable String categoryName){
  List<Book> books=bookService.getBooksByCategoryName(categoryName);
  if(books.isEmpty()){
    return ResponseEntity.noContent().build();
  }
  return ResponseEntity.ok(books);
}


 
}

