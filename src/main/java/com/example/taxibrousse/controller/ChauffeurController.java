package com.example.taxibrousse.controller;

import com.example.taxibrousse.model.Chauffeur;
import com.example.taxibrousse.service.ChauffeurService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
@RequestMapping("/chauffeurs")
public class ChauffeurController {

    private final ChauffeurService chauffeurService;

    public ChauffeurController(ChauffeurService chauffeurService) {
        this.chauffeurService = chauffeurService;
    }

    // LIST
    @GetMapping
    public String list(Model model) {
        model.addAttribute("chauffeurs", chauffeurService.findAll());
        return "chauffeur/list";
    }


    // FORM AJOUT
    @GetMapping("/new")
    public String form(Model model) {
        model.addAttribute("chauffeur", new Chauffeur());
        return "chauffeur/form";
    }

    // SAVE (AJOUT + EDIT)
    @PostMapping("/save")
    public String save(@ModelAttribute Chauffeur chauffeur) {
        chauffeurService.save(chauffeur);
        return "redirect:/chauffeurs";
    }

    // EDIT
    @GetMapping("/edit/{id}")
    public String edit(@PathVariable String id, Model model) {
        model.addAttribute("chauffeur", chauffeurService.findById(id));
        return "chauffeur/form";
    }

    // DELETE
    @GetMapping("/delete/{id}")
    public String delete(@PathVariable String id) {
        chauffeurService.delete(id);
        return "redirect:/chauffeurs";
    }
}
