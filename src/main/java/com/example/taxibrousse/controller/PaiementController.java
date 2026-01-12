package com.example.taxibrousse.controller;

import com.example.taxibrousse.service.*;
import com.example.taxibrousse.repository.TypePayementRepository;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import java.math.BigDecimal;

@Controller
@RequestMapping("/paiement")
public class PaiementController {

    private final PaiementService paiementService;
    private final ReservationService reservationService;
    private final TypePayementService typePayementService;

    public PaiementController(
            PaiementService paiementService,
            ReservationService reservationService,
            TypePayementService typePayementService
    ) {
        this.paiementService = paiementService;
        this.reservationService = reservationService;
        this.typePayementService = typePayementService;
    }

    // FORM PAIEMENT
    @GetMapping("/{reservationId}")
public String form(@PathVariable Integer reservationId, Model model) {

    var reservation = reservationService.findById(reservationId);

    if (reservation == null) {
        return "redirect:/reservations";
    }

    model.addAttribute("reservation", reservation);
    model.addAttribute("types", typePayementService.findAll());

    return "paiement/form";
}
@PostMapping("/save")
public String save(
        @RequestParam Integer reservationId,
        @RequestParam Integer typePayementId
) {
    paiementService.effectuerPaiement(reservationId, typePayementId);
    return "redirect:/reservations";
}


    
}
