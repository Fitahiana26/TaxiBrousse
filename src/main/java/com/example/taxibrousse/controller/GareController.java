package com.example.taxibrousse.controller;

import com.example.taxibrousse.model.Gare;
import com.example.taxibrousse.service.GareService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
@RequestMapping("/gares")
public class GareController {

    private final GareService gareService;

    public GareController(GareService gareService) {
        this.gareService = gareService;
    }

    // LIST
    @GetMapping
    public String list(Model model) {
        model.addAttribute("gares", gareService.findAll());
        return "gare/list";
    }

    // FORM AJOUT
    @GetMapping("/new")
    public String form(Model model) {
        model.addAttribute("gare", new Gare());
        return "gare/form";
    }

    // SAVE (AJOUT + EDIT)
    @PostMapping("/save")
    public String save(@ModelAttribute Gare gare) {
        gareService.save(gare);
        return "redirect:/gares";
    }

    // EDIT
    @GetMapping("/edit/{id}")
    public String edit(@PathVariable Integer id, Model model) {
        model.addAttribute("gare", gareService.findById(id));
        return "gare/form";
    }

    // DELETE
    @GetMapping("/delete/{id}")
    public String delete(@PathVariable Integer id) {
        gareService.delete(id);
        return "redirect:/gares";
    }
}
