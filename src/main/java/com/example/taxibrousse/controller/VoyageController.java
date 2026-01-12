package com.example.taxibrousse.controller;

import com.example.taxibrousse.model.Voyage;
import com.example.taxibrousse.service.VoyageService;
import com.example.taxibrousse.service.TrajetService;
import com.example.taxibrousse.service.VoitureService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
@RequestMapping("/voyages")
public class VoyageController {

    private final VoyageService voyageService;
    private final TrajetService trajetService;
    private final VoitureService voitureService;

    public VoyageController(
            VoyageService voyageService,
            TrajetService trajetService,
            VoitureService voitureService
    ) {
        this.voyageService = voyageService;
        this.trajetService = trajetService;
        this.voitureService = voitureService;
    }

    // ===================== LIST =====================
    @GetMapping
    public String list(Model model) {
        model.addAttribute("voyages", voyageService.findAll());
        return "voyage/list";
    }

    // ===================== FORM AJOUT =====================
    @GetMapping("/new")
    public String form(Model model) {
        model.addAttribute("voyage", new Voyage());

        // pour les <select>
        model.addAttribute("trajets", trajetService.findAll());
        model.addAttribute("voitures", voitureService.findAll());

        return "voyage/form";
    }

    // ===================== SAVE (AJOUT + EDIT) =====================
    @PostMapping("/save")
    public String save(@ModelAttribute Voyage voyage) {
        voyageService.save(voyage);
        return "redirect:/voyages";
    }

    // ===================== EDIT =====================
    @GetMapping("/edit/{id}")
    public String edit(@PathVariable Integer id, Model model) {

        model.addAttribute("voyage", voyageService.findById(id));
        model.addAttribute("trajets", trajetService.findAll());
        model.addAttribute("voitures", voitureService.findAll());

        return "voyage/form";
    }

    // ===================== DELETE =====================
    @GetMapping("/delete/{id}")
    public String delete(@PathVariable Integer id) {
        voyageService.delete(id);
        return "redirect:/voyages";
    }
}
