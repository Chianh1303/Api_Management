package org.example.management_api.service;


import org.example.management_api.model.Books;
import org.springframework.stereotype.Service;
import org.example.management_api.repository.BookRepository;

import java.util.List;
import java.util.Optional;

@Service
public class BookService {
    private final BookRepository bookRepository;

    public BookService(BookRepository bookRepository) {
        this.bookRepository = bookRepository;
    }

    public Books addBook(Books books) {
        return bookRepository.save(books);
    }

    public Books updateBook(Long id, Books books) {
        return bookRepository.findById(id)
                .map(b -> {
                    b.setTitle(books.getTitle());
                    b.setAuthor(books.getAuthor());
                    b.setDescription(books.getDescription());
                    b.setPrice(books.getPrice());
                    b.setCategory(books.getCategory());
                    b.setPublishDate(books.getPublishDate());
                    return bookRepository.save(b);
                })
                .orElseThrow(() -> new RuntimeException("Book not found"));
    }

    public void deleteBook(Long id) {
        bookRepository.deleteById(id);
    }

    public Optional<Books> getBookById(Long id) {
        return bookRepository.findById(id);
    }

    public List<Books> searchByTitle(String title) {
        return bookRepository.findByTitle(title);
    }

    public List<Books> searchByAuthor(String author) {
        return bookRepository.findByAuthor(author);
    }

    public List<Books> getAllBooks() {
        return bookRepository.findAll();
    }
}