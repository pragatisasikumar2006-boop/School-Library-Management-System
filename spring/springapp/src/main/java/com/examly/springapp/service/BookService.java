package com.examly.springapp.service;

import java.util.List;

import com.examly.springapp.model.Book;

public interface BookService {
  Book addBook(Book book);
  List<Book> getAllBooks();
  Book getBookById(Long id);
  Book updateBook(Long id, Book book);
  List<Book> getBooksByTitle(String title);
  List<Book> getBooksByCategoryName(String categoryName);

  
}
