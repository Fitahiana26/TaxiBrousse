package com.example.taxibrousse.controller;

import com.example.taxibrousse.model.Cooperative;
import com.example.taxibrousse.service.CooperativeService;
import com.example.taxibrousse.service.GareService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
@RequestMapping("/cooperatives")
public class CooperativeController {

    private final CooperativeService cooperativeService;
    private final GareService gareService;

    public CooperativeController(CooperativeService cooperativeService,
                                 GareService gareService) {
        this.cooperativeService = cooperativeService;
        this.gareService = gareService;
    }

    // LIST
    @GetMapping
    public String list(Model model) {
        model.addAttribute("cooperatives", cooperativeService.findAll());
        return "cooperative/list";
    }

    // FORM AJOUT
    @GetMapping("/new")
    public String form(Model model) {
        model.addAttribute("cooperative", new Cooperative());
        model.addAttribute("gares", gareService.findAll());
        return "cooperative/form";
    }

    // SAVE
    @PostMapping("/save")
    public String save(@ModelAttribute Cooperative cooperative) {
        cooperativeService.save(cooperative);
        return "redirect:/cooperatives";
    }

    // EDIT
    @GetMapping("/edit/{id}")
    public String edit(@PathVariable Integer id, Model model) {
        model.addAttribute("cooperative", cooperativeService.findById(id));
        model.addAttribute("gares", gareService.findAll());
        return "cooperative/form";
    }

    // DELETE
    @GetMapping("/delete/{id}")
    public String delete(@PathVariable Integer id) {
        cooperativeService.delete(id);
        return "redirect:/cooperatives";
    }
}
