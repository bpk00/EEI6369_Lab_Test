
package com.__Lab_Test_EEI6369.library_management_system.controller;

import com.__Lab_Test_EEI6369.library_management_system.model.Book;
import com.__Lab_Test_EEI6369.library_management_system.repository.BookRepository;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.webmvc.test.autoconfigure.WebMvcTest;
import org.springframework.http.MediaType;
import org.springframework.test.context.bean.override.mockito.MockitoBean;
import org.springframework.test.web.servlet.MockMvc;

import java.util.List;
import java.util.Optional;

import static org.mockito.Mockito.*;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

@WebMvcTest(BookController.class)
class BookControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @MockitoBean
    private BookRepository bookRepository;

    // 1. Get all books
    @Test
    void testGetAllBooks() throws Exception {

        when(bookRepository.findAll()).thenReturn(List.of());

        mockMvc.perform(get("/books"))
                .andExpect(status().isOk())
                .andExpect(content().contentTypeCompatibleWith(MediaType.APPLICATION_JSON))
                .andExpect(jsonPath("$.status").value(200))
                .andExpect(jsonPath("$.message")
                        .value("No books found in the library."))
                .andExpect(jsonPath("$.data").isEmpty());

        verify(bookRepository).findAll();
    }

    // 2. Get book by ID
    @Test
    void testGetBookById() throws Exception {

        Book book = new Book("Java Programming", "John", "ISBN001");
        book.setId(1L);

        when(bookRepository.findById(1L))
                .thenReturn(Optional.of(book));

        mockMvc.perform(get("/books/1"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.status").value(200))
                .andExpect(jsonPath("$.message")
                        .value("Book retrieved successfully."))
                .andExpect(jsonPath("$.data.id").value(1))
                .andExpect(jsonPath("$.data.title").value("Java Programming"))
                .andExpect(jsonPath("$.data.author").value("John"))
                .andExpect(jsonPath("$.data.isbn").value("ISBN001"));

        verify(bookRepository).findById(1L);
    }

    // 3. Get book by ID when not found
    @Test
    void testGetBookByIdNotFound() throws Exception {

        when(bookRepository.findById(99L))
                .thenReturn(Optional.empty());

        mockMvc.perform(get("/books/99"))
                .andExpect(status().isNotFound())
                .andExpect(jsonPath("$.status").value(404))
                .andExpect(jsonPath("$.message")
                        .value("Book not found with ID: 99"))
                .andExpect(jsonPath("$.data").value((Object) null));

        verify(bookRepository).findById(99L);
    }

    // 4. Add a new book
    @Test
    void testAddBook() throws Exception {

        Book savedBook = new Book(
                "Java Programming", "John", "ISBN001"
        );
        savedBook.setId(1L);

        when(bookRepository.save(any(Book.class)))
                .thenReturn(savedBook);

        mockMvc.perform(post("/books")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content("""
                                {
                                    "title": "Java Programming",
                                    "author": "John",
                                    "isbn": "ISBN001"
                                }
                                """))
                .andExpect(status().isCreated())
                .andExpect(jsonPath("$.status").value(201))
                .andExpect(jsonPath("$.message")
                        .value("Book added successfully."))
                .andExpect(jsonPath("$.data.id").value(1))
                .andExpect(jsonPath("$.data.title").value("Java Programming"));

        verify(bookRepository).save(any(Book.class));
    }

    // 5. Search books by title
    @Test
    void testSearchBooks() throws Exception {

        Book book = new Book(
                "Java Programming", "John", "ISBN001"
        );
        book.setId(1L);

        when(bookRepository.findByTitleContainingIgnoreCase("Java"))
                .thenReturn(List.of(book));

        mockMvc.perform(get("/books/search")
                        .param("keyword", "Java"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.status").value(200))
                .andExpect(jsonPath("$.message")
                        .value("Books search completed successfully."))
                .andExpect(jsonPath("$.data[0].title")
                        .value("Java Programming"));

        verify(bookRepository)
                .findByTitleContainingIgnoreCase("Java");
    }

    // 6. Update a book
    @Test
    void testUpdateBook() throws Exception {

        Book existingBook = new Book(
                "Old Java Book", "John", "ISBN001"
        );
        existingBook.setId(1L);

        when(bookRepository.findById(1L))
                .thenReturn(Optional.of(existingBook));

        when(bookRepository.save(any(Book.class)))
                .thenAnswer(invocation -> invocation.getArgument(0));

        mockMvc.perform(put("/books/1")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content("""
                                {
                                    "title": "Updated Java",
                                    "author": "David",
                                    "isbn": "ISBN002"
                                }
                                """))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.status").value(200))
                .andExpect(jsonPath("$.message")
                        .value("Book updated successfully."))
                .andExpect(jsonPath("$.data.title").value("Updated Java"))
                .andExpect(jsonPath("$.data.author").value("David"))
                .andExpect(jsonPath("$.data.isbn").value("ISBN002"));

        verify(bookRepository).findById(1L);
        verify(bookRepository).save(any(Book.class));
    }

    // 7. Update a book that does not exist
    @Test
    void testUpdateBookNotFound() throws Exception {

        when(bookRepository.findById(99L))
                .thenReturn(Optional.empty());

        mockMvc.perform(put("/books/99")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content("""
                                {
                                    "title": "Java",
                                    "author": "John",
                                    "isbn": "ISBN001"
                                }
                                """))
                .andExpect(status().isNotFound())
                .andExpect(jsonPath("$.status").value(404))
                .andExpect(jsonPath("$.message")
                        .value("Cannot update. Book not found with ID: 99"))
                .andExpect(jsonPath("$.data").value((Object) null));

        verify(bookRepository).findById(99L);
        verify(bookRepository, never()).save(any(Book.class));
    }

    // 8. Delete a book
    @Test
    void testDeleteBook() throws Exception {

        when(bookRepository.existsById(1L)).thenReturn(true);

        mockMvc.perform(delete("/books/1"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.status").value(200))
                .andExpect(jsonPath("$.message")
                        .value("Book deleted successfully."))
                .andExpect(jsonPath("$.data").value((Object) null));

        verify(bookRepository).existsById(1L);
        verify(bookRepository).deleteById(1L);
    }

    // 9. Delete a book that does not exist
    @Test
    void testDeleteBookNotFound() throws Exception {

        when(bookRepository.existsById(99L)).thenReturn(false);

        mockMvc.perform(delete("/books/99"))
                .andExpect(status().isNotFound())
                .andExpect(jsonPath("$.status").value(404))
                .andExpect(jsonPath("$.message")
                        .value("Cannot delete. Book not found with ID: 99"))
                .andExpect(jsonPath("$.data").value((Object) null));

        verify(bookRepository).existsById(99L);
        verify(bookRepository, never()).deleteById(99L);
    }
}
