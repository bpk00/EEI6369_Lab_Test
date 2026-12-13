
package com.__Lab_Test_EEI6369.library_management_system.model;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNull;

class BookTest {

    // Test default constructor and setters
    @Test
    void testDefaultConstructorAndSetters() {

        Book book = new Book();

        assertNull(book.getId());
        assertNull(book.getTitle());
        assertNull(book.getAuthor());
        assertNull(book.getIsbn());

        book.setId(1L);
        book.setTitle("Java Programming");
        book.setAuthor("John");
        book.setIsbn("ISBN001");

        assertEquals(1L, book.getId());
        assertEquals("Java Programming", book.getTitle());
        assertEquals("John", book.getAuthor());
        assertEquals("ISBN001", book.getIsbn());
    }

    // Test parameterized constructor and getters
    @Test
    void testParameterizedConstructorAndGetters() {

        Book book = new Book(
                "Spring Boot",
                "David",
                "ISBN002"
        );

        assertNull(book.getId());
        assertEquals("Spring Boot", book.getTitle());
        assertEquals("David", book.getAuthor());
        assertEquals("ISBN002", book.getIsbn());
    }
}

