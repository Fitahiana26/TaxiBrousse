package com.example.taxibrousse.controller;

import com.example.taxibrousse.model.Places;
import com.example.taxibrousse.service.PlacesService;
import com.example.taxibrousse.service.VoitureService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
@RequestMapping("/places")
public class PlacesController {

    private final PlacesService placesService;
    private final VoitureService voitureService;

    public PlacesController(PlacesService placesService,
                            VoitureService voitureService) {
        this.placesService = placesService;
        this.voitureService = voitureService;
    }

    // LIST
    @GetMapping
    public String list(Model model) {
        model.addAttribute("places", placesService.findAll());
        return "places/list";
    }

    // FORM AJOUT
    @GetMapping("/new")
    public String form(Model model) {
        model.addAttribute("places", new Places());
        model.addAttribute("voitures", voitureService.findAll());
        return "places/form";
    }

    // SAVE
    @PostMapping("/save")
    public String save(@ModelAttribute Places places) {
        placesService.save(places);
        return "redirect:/places";
    }

    // EDIT
    @GetMapping("/edit/{id}")
    public String edit(@PathVariable Integer id, Model model) {
        model.addAttribute("places", placesService.findById(id));
        model.addAttribute("voitures", voitureService.findAll());
        return "places/form";
    }

    // DELETE
    @GetMapping("/delete/{id}")
    public String delete(@PathVariable Integer id) {
        placesService.delete(id);
        return "redirect:/places";
    }
}
