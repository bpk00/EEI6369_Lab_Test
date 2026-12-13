package com.__Lab_Test_EEI6369.library_management_system.controller;

import com.__Lab_Test_EEI6369.library_management_system.model.Book;
import com.__Lab_Test_EEI6369.library_management_system.repository.BookRepository;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@Controller
@RequestMapping("/books")
public class BookController {

    private final BookRepository bookRepository;

    public BookController(BookRepository bookRepository) {
        this.bookRepository = bookRepository;
    }

    // View all books
    @GetMapping
    public String viewBooks(Model model) {
        model.addAttribute("books", bookRepository.findAll());
        return "books";
    }

    // Show add book form
    @GetMapping("/new")
    public String showAddForm(Model model) {
        model.addAttribute("book", new Book());
        return "add-book";
    }

    // Add a book
    @PostMapping("/save")
    public String saveBook(@ModelAttribute Book book) {
        bookRepository.save(book);
        return "redirect:/books";
    }

    // Search books
    @GetMapping("/search")
    public String searchBooks(@RequestParam String keyword, Model model) {

        List<Book> books =
                bookRepository.findByTitleContainingIgnoreCase(keyword);

        model.addAttribute("books", books);

        return "books";
    }

    // Show edit form
    @GetMapping("/edit/{id}")
    public String showEditForm(@PathVariable Long id, Model model) {

        Book book = bookRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Book not found"));

        model.addAttribute("book", book);

        return "edit-book";
    }

    // Update book
    @PostMapping("/update")
    public String updateBook(@ModelAttribute Book book) {
        bookRepository.save(book);
        return "redirect:/books";
    }

    // Delete book
    @GetMapping("/delete/{id}")
    public String deleteBook(@PathVariable Long id) {
        bookRepository.deleteById(id);
        return "redirect:/books";
    }
}
