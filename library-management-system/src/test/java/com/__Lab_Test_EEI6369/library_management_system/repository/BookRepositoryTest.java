package com.__Lab_Test_EEI6369.library_management_system.repository;

import com.__Lab_Test_EEI6369.library_management_system.model.Book;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.data.jpa.test.autoconfigure.DataJpaTest;

import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;

@DataJpaTest
class BookRepositoryTest {

    @Autowired
    private BookRepository bookRepository;

    // 1. Test saving a book
    @Test
    void testSaveBook() {

        Book book = new Book(
                "Java Programming",
                "John",
                "ISBN001"
        );

        Book savedBook = bookRepository.save(book);

        assertNotNull(savedBook.getId());
        assertEquals("Java Programming", savedBook.getTitle());
    }

    // 2. Test finding all books
    @Test
    void testFindAllBooks() {

        bookRepository.save(
                new Book("Java Programming", "John", "ISBN001")
        );

        bookRepository.save(
                new Book("Spring Boot", "David", "ISBN002")
        );

        List<Book> books = bookRepository.findAll();

        assertEquals(2, books.size());
    }

    // 3. Test finding a book by ID
    @Test
    void testFindBookById() {

        Book savedBook = bookRepository.save(
                new Book("Java Programming", "John", "ISBN001")
        );

        Optional<Book> result =
                bookRepository.findById(savedBook.getId());

        assertTrue(result.isPresent());
        assertEquals("Java Programming", result.get().getTitle());
    }

    // 4. Test searching books by title
    @Test
    void testFindByTitleContainingIgnoreCase() {

        bookRepository.save(
                new Book("Spring Boot Development", "David", "ISBN002")
        );

        List<Book> results =
                bookRepository.findByTitleContainingIgnoreCase("spring");

        assertEquals(1, results.size());
        assertEquals(
                "Spring Boot Development",
                results.get(0).getTitle()
        );
    }

    // 5. Test deleting a book
    @Test
    void testDeleteBook() {

        Book savedBook = bookRepository.save(
                new Book("Java Programming", "John", "ISBN001")
        );

        bookRepository.deleteById(savedBook.getId());

        Optional<Book> result =
                bookRepository.findById(savedBook.getId());

        assertTrue(result.isEmpty());
    }
}
