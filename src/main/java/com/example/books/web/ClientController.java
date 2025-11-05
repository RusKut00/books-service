package com.example.books.web;

import com.example.books.model.Client;
import com.example.books.repo.ClientRepository;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import org.springframework.format.annotation.DateTimeFormat;

@Controller
@RequestMapping("/clients")
public class ClientController {
    private final ClientRepository repo;
    public ClientController(ClientRepository repo) { this.repo = repo; }

    @GetMapping
    public String list(Model model) {
        model.addAttribute("clients", repo.findAll());
        model.addAttribute("client", new Client());
        return "clients";
    }

    @PostMapping
    public String add(@ModelAttribute Client client) {
        repo.save(client);
        return "redirect:/clients";
    }

    @GetMapping("/{id}")
    public String edit(@PathVariable Long id, Model model) {
        Client c = repo.findById(id)
                .orElseThrow(() -> new RuntimeException("Client not found"));
        model.addAttribute("client", c);
        return "client_edit";
    }

    @PostMapping("/{id}")
    public String update(@PathVariable Long id, @ModelAttribute Client form) {
        Client c = repo.findById(id)
                .orElseThrow(() -> new RuntimeException("Client not found"));
        c.setFullName(form.getFullName());
        c.setBirthDate(form.getBirthDate());
        repo.save(c);
        return "redirect:/clients";
    }

    @PostMapping("/{id}/delete")
    public String delete(@PathVariable Long id) {
        repo.deleteById(id);
        return "redirect:/clients";
    }
}
