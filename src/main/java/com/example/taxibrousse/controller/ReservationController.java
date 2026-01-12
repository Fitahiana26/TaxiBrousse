package com.example.taxibrousse.controller;

import com.example.taxibrousse.model.Reservation;
import com.example.taxibrousse.service.ReservationService;
import com.example.taxibrousse.service.VoyageService;
import com.example.taxibrousse.service.ClientService;
import com.example.taxibrousse.service.PlacesService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@Controller
@RequestMapping("/reservations")
public class ReservationController {

    private final ReservationService reservationService;
    private final VoyageService voyageService;
    private final ClientService clientService;
    private final PlacesService placesService;

    public ReservationController(
            ReservationService reservationService,
            VoyageService voyageService,
            ClientService clientService,
            PlacesService placesService
    ) {
        this.reservationService = reservationService;
        this.voyageService = voyageService;
        this.clientService = clientService;
        this.placesService = placesService;
    }

    // =========================
    // ACCUEIL RÉSERVATION
    // =========================
    @GetMapping
    public String accueil(Model model) {
        model.addAttribute("voyages", voyageService.findAll());
        return "reservation/accueil";
    }

    // =========================
    // FORMULAIRE DE RÉSERVATION
    // =========================
    @GetMapping("/form/{voyageId}")
    public String form(@PathVariable Integer voyageId, Model model) {

        model.addAttribute("voyage", voyageService.findById(voyageId));
        model.addAttribute("clients", clientService.findAll());
        model.addAttribute("places", placesService.findByVoyage(voyageId));
        model.addAttribute("placesOccupees",
                reservationService.placesOccupees(voyageId));

        return "reservation/form";
    }

    // =========================
    // ENREGISTRER RÉSERVATION
    // =========================
    @PostMapping("/save")
    public String save(
            @RequestParam Integer clientId,
            @RequestParam Integer voyageId,
            @RequestParam List<Integer> placesIds
    ) {

        Reservation reservation = reservationService
                .creerReservation(clientId, voyageId, placesIds);

        // 🔜 paiement
        return "redirect:/paiements/form/" + reservation.getId();
    }
}
