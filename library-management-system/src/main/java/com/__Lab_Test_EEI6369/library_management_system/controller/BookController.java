
package com.__Lab_Test_EEI6369.library_management_system.controller;

import com.__Lab_Test_EEI6369.library_management_system.model.Book;
import com.__Lab_Test_EEI6369.library_management_system.repository.BookRepository;
import com.__Lab_Test_EEI6369.library_management_system.dto.BookRequest;
import com.__Lab_Test_EEI6369.library_management_system.dto.ApiResponse;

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

    // Common JSON response method
    private ResponseEntity<ApiResponse<?>> response(
            HttpStatus status, String message, Object data) {

        return ResponseEntity.status(status)
                .body(new ApiResponse<>(
                        status.value(),
                        message,
                        data
                ));
    }

    // Get all books
    @GetMapping
    public ResponseEntity<ApiResponse<?>> getAllBooks() {
        List<Book> books = bookRepository.findAll();

        if (books.isEmpty()) {
            return response(HttpStatus.OK,
                    "No books found in the library.", books);
        }

        return response(HttpStatus.OK,
                "Books retrieved successfully.", books);
    }

    // Get book by ID
    @GetMapping("/{id}")
    public ResponseEntity<ApiResponse<?>> getBookById(
            @PathVariable Long id) {

        Book book = bookRepository.findById(id).orElse(null);

        if (book == null) {
            return response(
                    HttpStatus.NOT_FOUND,
                    "Book not found with ID: " + id,
                    null
            );
        }

        return response(
                HttpStatus.OK,
                "Book retrieved successfully.",
                book
        );
    }

    // Add a book
    @PostMapping
    public ResponseEntity<ApiResponse<?>> addBook(
            @RequestBody BookRequest request) {

        Book book = new Book(
                request.title(),
                request.author(),
                request.isbn()
        );

        Book savedBook = bookRepository.save(book);

        return response(
                HttpStatus.CREATED,
                "Book added successfully.",
                savedBook
        );
    }

    // Search books
    @GetMapping("/search")
    public ResponseEntity<ApiResponse<?>> searchBooks(
            @RequestParam String keyword) {

        List<Book> books =
                bookRepository.findByTitleContainingIgnoreCase(keyword);

        if (books.isEmpty()) {
            return response(
                    HttpStatus.NOT_FOUND,
                    "No books found matching keyword: " + keyword,
                    null
            );
        }

        return response(
                HttpStatus.OK,
                "Books search completed successfully.",
                books
        );
    }

    // Update book
    @PutMapping("/{id}")
    public ResponseEntity<ApiResponse<?>> updateBook(
            @PathVariable Long id,
            @RequestBody BookRequest request) {

        Book existingBook = bookRepository.findById(id).orElse(null);

        if (existingBook == null) {
            return response(
                    HttpStatus.NOT_FOUND,
                    "Cannot update. Book not found with ID: " + id,
                    null
            );
        }

        existingBook.setTitle(request.title());
        existingBook.setAuthor(request.author());
        existingBook.setIsbn(request.isbn());

        Book updatedBook = bookRepository.save(existingBook);

        return response(
                HttpStatus.OK,
                "Book updated successfully.",
                updatedBook
        );
    }

    // Delete book
    @DeleteMapping("/{id}")
    public ResponseEntity<ApiResponse<?>> deleteBook(
            @PathVariable Long id) {

        if (!bookRepository.existsById(id)) {
            return response(
                    HttpStatus.NOT_FOUND,
                    "Cannot delete. Book not found with ID: " + id,
                    null
            );
        }

        bookRepository.deleteById(id);

        return response(
                HttpStatus.OK,
                "Book deleted successfully.",
                null
        );
    }
}
