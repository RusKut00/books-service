package com.example.books.web;

import com.example.books.model.Book;
import com.example.books.model.Client;
import com.example.books.model.Reading;
import com.example.books.repo.BookRepository;
import com.example.books.repo.ClientRepository;
import com.example.books.repo.ReadingRepository;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDateTime;

@Controller
@RequestMapping("/reading")
public class ReadingController {
    private final ReadingRepository readingRepo;
    private final ClientRepository clientRepo;
    private final BookRepository bookRepo;

    public ReadingController(ReadingRepository readingRepo, ClientRepository clientRepo, BookRepository bookRepo) {
        this.readingRepo = readingRepo;
        this.clientRepo = clientRepo;
        this.bookRepo = bookRepo;
    }

    @GetMapping
    public String page(Model model) {
        model.addAttribute("clients", clientRepo.findAll());
        model.addAttribute("books", bookRepo.findAll());
        model.addAttribute("readings", readingRepo.findAll());
        return "reading";
    }

    @PostMapping
    public String issue(@RequestParam Long clientId, @RequestParam Long bookId) {
        Client c = clientRepo.findById(clientId)
                .orElseThrow(() -> new RuntimeException("Client not found"));
        Book b = bookRepo.findById(bookId)
                .orElseThrow(() -> new RuntimeException("Book not found"));

        Reading r = new Reading();
        r.setClient(c);
        r.setBook(b);
        r.setStartDate(LocalDateTime.now());
        readingRepo.save(r);
        return "redirect:/reading";
    }

    @PostMapping("/{id}/delete")
    public String delete(@PathVariable Long id) {
        readingRepo.deleteById(id);
        return "redirect:/reading";
    }
}
