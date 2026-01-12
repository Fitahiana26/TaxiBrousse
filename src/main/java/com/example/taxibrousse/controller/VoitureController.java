package com.example.taxibrousse.controller;

import com.example.taxibrousse.model.Voiture;
import com.example.taxibrousse.service.VoitureService;
import com.example.taxibrousse.service.ChauffeurService;
import com.example.taxibrousse.service.CooperativeService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
@RequestMapping("/voitures")
public class VoitureController {

    private final VoitureService voitureService;
    private final ChauffeurService chauffeurService;
    private final CooperativeService cooperativeService;

    public VoitureController(VoitureService voitureService,
                             ChauffeurService chauffeurService,
                             CooperativeService cooperativeService) {
        this.voitureService = voitureService;
        this.chauffeurService = chauffeurService;
        this.cooperativeService = cooperativeService;
    }

    // LIST
    @GetMapping
    public String list(Model model) {
        model.addAttribute("voitures", voitureService.findAll());
        return "voiture/list";
    }

    // FORM AJOUT
    @GetMapping("/new")
    public String form(Model model) {
        model.addAttribute("voiture", new Voiture());
        model.addAttribute("chauffeurs", chauffeurService.findAll());
        model.addAttribute("cooperatives", cooperativeService.findAll());
        return "voiture/form";
    }

    // SAVE
    @PostMapping("/save")
    public String save(@ModelAttribute Voiture voiture) {
        voitureService.save(voiture);
        return "redirect:/voitures";
    }

    // EDIT
    @GetMapping("/edit/{id}")
    public String edit(@PathVariable Integer id, Model model) {
        model.addAttribute("voiture", voitureService.findById(id));
        model.addAttribute("chauffeurs", chauffeurService.findAll());
        model.addAttribute("cooperatives", cooperativeService.findAll());
        return "voiture/form";
    }

    // DELETE
    @GetMapping("/delete/{id}")
    public String delete(@PathVariable Integer id) {
        voitureService.delete(id);
        return "redirect:/voitures";
    }
}