package com.example.service;


import com.example.model.Book;
import com.example.repository.BookRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class BookService {

    private final BookRepository bookRepository;

    public BookService(BookRepository bookRepository) {
        this.bookRepository = bookRepository;
    }

    public List<Book> getAllBooks() {
        return bookRepository.findAll();
    }

    public Book getBookById(Long id) {
        return bookRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Book not found with id " + id));
    }

    public Book createBook(Book book) {
        return bookRepository.save(book);
    }

    public Book updateBook(Long id, Book updatedBook) {
        Book book = getBookById(id);
        book.setTitle(updatedBook.getTitle());
        book.setDescription(updatedBook.getDescription());
        book.setPublishedYear(updatedBook.getPublishedYear());
        return bookRepository.save(book);
    }

    public String deleteBook(Long id) {
        bookRepository.deleteById(id);
        
        return "Deleted :)";
    }

    public String deleteAllBooks() {
        bookRepository.deleteAll();
        return "All data is deleted :(";
    }

    public List<Book> findByPublishedYear(int year) {
        return bookRepository.findByPublishedYear(year);
    }
}

