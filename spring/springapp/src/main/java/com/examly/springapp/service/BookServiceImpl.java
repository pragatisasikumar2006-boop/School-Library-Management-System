package com.examly.springapp.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.examly.springapp.model.Book;
import com.examly.springapp.repository.BookRepo;

@Service
public class BookServiceImpl implements BookService {

  @Autowired
  private BookRepo bookRepository;

  public Book addBook(Book book) {
    return bookRepository.save(book);
  }

  public List<Book> getAllBooks() {
    return bookRepository.findAll();
  }

  public Book getBookById(Long id) {
    return bookRepository.findById(id).orElse(null);
  }
  public Book updateBook(Long id, Book book) {
    Book existing = bookRepository.findById(id).orElse(null);
    if (existing != null) {
      existing.setTitle(book.getTitle());
      existing.setAuthor(book.getAuthor());
      return bookRepository.save(existing);
    }
    return null;
  }
  @Override
  public List<Book> getBooksByTitle(String title) {
    return bookRepository.findByTitle(title);
  }

  @Override
  public List<Book> getBooksByCategoryName(String categoryName) {
    return bookRepository.findByBookCategory_CategoryName(categoryName);
  }
  
}


