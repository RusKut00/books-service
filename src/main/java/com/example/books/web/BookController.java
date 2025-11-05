package com.example.books.web;

import com.example.books.model.Book;
import com.example.books.repo.BookRepository;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
@RequestMapping("/books")
public class BookController {
    private final BookRepository repo;
    public BookController(BookRepository repo) { this.repo = repo; }

    @GetMapping
    public String list(Model model) {
        model.addAttribute("books", repo.findAll());
        model.addAttribute("book", new Book());
        return "books";
    }

    @PostMapping
    public String add(Book book) {
        repo.save(book);
        return "redirect:/books";
    }

    @GetMapping("/{id}")
    public String edit(@PathVariable Long id, Model model) {
        Book b = repo.findById(id)
                .orElseThrow(() -> new RuntimeException("Book not found"));
        model.addAttribute("book", b);
        return "book_edit";
    }

    @PostMapping("/{id}")
    public String update(@PathVariable Long id, Book form) {
        Book b = repo.findById(id)
                .orElseThrow(() -> new RuntimeException("Book not found"));
        b.setName(form.getName());
        b.setAuthor(form.getAuthor());
        b.setIsbn(form.getIsbn());
        repo.save(b);
        return "redirect:/books";
    }

    @PostMapping("/{id}/delete")
    public String delete(@PathVariable Long id) {
        repo.deleteById(id);
        return "redirect:/books";
    }
}
