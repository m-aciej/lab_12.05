package org.example.lab_12_05.controller;

import org.example.lab_12_05.model.Produkt;
import org.example.lab_12_05.repository.ProduktRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;

@Controller
public class ProduktController {
    @Autowired
    private ProduktRepository produktRepository;

    @GetMapping("/")
    public String listItems(Model model){
        model.addAttribute("produkty", produktRepository.findAll());
        return "list";
    }

    @GetMapping("/add")
    public String showAddForm(Model model){
        model.addAttribute("produkt", new Produkt());
        return "add-item";
    }

    @PostMapping("/add")
    public String addItem(Produkt produkt){
        produktRepository.save(produkt);
        return "redirect:/";
    }

    @GetMapping("/edit/{id}")
    public String showUpdateForm(@PathVariable("id") long id, Model model){
        Produkt produkt = produktRepository.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("Nieprawidłowe id produktu:" + id));
        model.addAttribute("produkt", produkt);
        return "update-item";
    }

    @PostMapping("/update/{id}")
    public String updateItem(@PathVariable("id") long id, Produkt produkt){
        produkt.setId(id);
        produktRepository.save(produkt);
        return "redirect:/";
    }

    @GetMapping("/delete/{id}")
    public String deleteItem(@PathVariable("id") long id){
        Produkt produkt = produktRepository.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("Nieprawidłowe id produktu:" + id));
        produktRepository.delete(produkt);
        return "redirect:/";
    }
}
