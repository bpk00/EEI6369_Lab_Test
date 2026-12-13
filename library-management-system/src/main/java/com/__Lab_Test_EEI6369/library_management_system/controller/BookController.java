
package com.__Lab_Test_EEI6369.library_management_system.controller;

import com.__Lab_Test_EEI6369.library_management_system.model.Book;
import com.__Lab_Test_EEI6369.library_management_system.repository.BookRepository;
import com.__Lab_Test_EEI6369.library_management_system.dto.BookRequest;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/books")
public class BookController {

    private final BookRepository bookRepository;

    public BookController(BookRepository bookRepository) {
        this.bookRepository = bookRepository;
    }

    // Get all books
    @GetMapping
    public List<Book> getAllBooks() {
        return bookRepository.findAll();
    }

    // Get book by ID
    @GetMapping("/{id}")
    public ResponseEntity<Book> getBookById(@PathVariable Long id) {
        return bookRepository.findById(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    // Add a book
    @PostMapping
    public ResponseEntity<Book> addBook(@RequestBody BookRequest request) {

        Book book = new Book(
                request.title(),
                request.author(),
                request.isbn()
        );

        Book savedBook = bookRepository.save(book);

        return ResponseEntity.status(HttpStatus.CREATED).body(savedBook);
    }

    // Search books
    @GetMapping("/search")
    public List<Book> searchBooks(@RequestParam String keyword) {
        return bookRepository.findByTitleContainingIgnoreCase(keyword);
    }

    // Update book
    @PutMapping("/{id}")
    public ResponseEntity<Book> updateBook(
            @PathVariable Long id,
            @RequestBody BookRequest request) {

        return bookRepository.findById(id)
                .map(existingBook -> {

                    existingBook.setTitle(request.title());
                    existingBook.setAuthor(request.author());
                    existingBook.setIsbn(request.isbn());

                    Book updatedBook = bookRepository.save(existingBook);

                    return ResponseEntity.ok(updatedBook);
                })
                .orElse(ResponseEntity.notFound().build());
    }
    
    // Delete book
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteBook(@PathVariable Long id) {

        if (!bookRepository.existsById(id)) {
            return ResponseEntity.notFound().build();
        }

        bookRepository.deleteById(id);
        return ResponseEntity.noContent().build();
    }
}
