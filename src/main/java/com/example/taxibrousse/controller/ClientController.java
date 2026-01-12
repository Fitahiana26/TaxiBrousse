package com.example.taxibrousse.controller;


import com.example.taxibrousse.model.Client;
import com.example.taxibrousse.service.ClientService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
@RequestMapping("/clients")
public class ClientController {

    private final ClientService clientService;

    public ClientController(ClientService clientService) {
        this.clientService = clientService;
    }

    // LIST
    @GetMapping
    public String list(Model model) {
        model.addAttribute("clients", clientService.findAll());
        return "client/list";
    }

    // FORM AJOUT
    @GetMapping("/new")
    public String form(Model model) {
        model.addAttribute("client", new Client());
        return "client/form";
    }

    // SAVE (AJOUT + EDIT)
    @PostMapping("/save")
    public String save(@ModelAttribute Client client) {
        clientService.save(client);
        return "redirect:/clients";
    }

    // EDIT
    @GetMapping("/edit/{id}")
    public String edit(@PathVariable Integer id, Model model) {
        model.addAttribute("client", clientService.findById(id));
        return "client/form";
    }

    // DELETE
    @GetMapping("/delete/{id}")
    public String delete(@PathVariable Integer id) {
        clientService.delete(id);
        return "redirect:/clients";
    }
}