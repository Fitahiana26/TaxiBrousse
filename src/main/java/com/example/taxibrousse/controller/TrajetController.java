package com.example.taxibrousse.controller;

import com.example.taxibrousse.model.Trajet;
import com.example.taxibrousse.service.TrajetService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
@RequestMapping("/trajets")
public class TrajetController {

    private final TrajetService trajetService;

    public TrajetController(TrajetService trajetService) {
        this.trajetService = trajetService;
    }

    @GetMapping("/test")
@ResponseBody
public String test() {
    return "TRAJET OK";
}

    // LIST
    @GetMapping
    public String list(Model model) {
        model.addAttribute("trajets", trajetService.findAll());
        return "trajet/list";
    }

    // FORM AJOUT
    @GetMapping("/new")
    public String form(Model model) {
        model.addAttribute("trajet", new Trajet());
        return "trajet/form";
    }

    // SAVE (AJOUT + EDIT)
    @PostMapping("/save")
    public String save(@ModelAttribute Trajet trajet) {
        trajetService.save(trajet);
        return "redirect:/trajets";
    }

    // EDIT
    @GetMapping("/edit/{id}")
    public String edit(@PathVariable Integer id, Model model) {
        model.addAttribute("trajet", trajetService.findById(id));
        return "trajet/form";
    }

    // DELETE
    @GetMapping("/delete/{id}")
    public String delete(@PathVariable Integer id) {
        trajetService.delete(id);
        return "redirect:/trajets";
    }
}
