package com.rompestres.controller;

import com.rompestres.model.Reservacion;
import com.rompestres.service.ReservacionService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import java.security.Principal;

@Controller
@RequestMapping("/cliente/reservaciones")
public class ReservacionController {

    private final ReservacionService service;
    private final com.rompestres.service.HorarioService horarioService;

    public ReservacionController(
            ReservacionService service,
            com.rompestres.service.HorarioService horarioService) {
        this.service = service;
        this.horarioService = horarioService;
    }

    @PostMapping("/confirmar")
    public String confirmar(
            @RequestParam Long paqueteId,
            @RequestParam Long horarioId,
            @RequestParam int participantes,
            Principal principal,
            RedirectAttributes redirect) {

        try {

            Reservacion reserva = service.reservar(
                principal.getName(),
                paqueteId,
                horarioId,
                participantes
            );

            redirect.addFlashAttribute(
                "mensaje",
                "Reservacion confirmada. Folio: " + reserva.getFolio()
            );

            return "redirect:/cliente/reservaciones";

        } catch (IllegalArgumentException e) {

            redirect.addFlashAttribute(
                "errorReserva", e.getMessage()
            );

            redirect.addAttribute(
                "participantes", participantes
            );

            return "redirect:/cliente/reservar/" + paqueteId;
        }
    }

    @GetMapping
    public String misReservaciones(
            Principal principal, Model model) {

        model.addAttribute(
            "reservaciones",
            service.misReservaciones(principal.getName())
        );

        return "mis-reservaciones";
    }

    @PostMapping("/cancelar")
    public String cancelar(
            @RequestParam String folio,
            Principal principal,
            RedirectAttributes redirect) {

        try {

            service.cancelar(principal.getName(), folio);

            redirect.addFlashAttribute(
                "mensaje",
                "Reservacion cancelada correctamente."
            );

        } catch (IllegalArgumentException e) {

            redirect.addFlashAttribute(
                "error", e.getMessage()
            );
        }

        return "redirect:/cliente/reservaciones";
    }

    @GetMapping("/reprogramar/{folio}")
    public String formularioReprogramar(
            @PathVariable String folio,
            Principal principal,
            Model model) {

        Reservacion reserva = service
            .misReservaciones(principal.getName())
            .stream()
            .filter(r -> r.getFolio().equals(folio))
            .filter(r -> r.getEstado().name().equals("CONFIRMADA"))
            .findFirst()
            .orElseThrow(() ->
                new org.springframework.web.server.ResponseStatusException(
                    org.springframework.http.HttpStatus.NOT_FOUND));

        model.addAttribute("reserva", reserva);

        model.addAttribute(
            "horarios",
            horarioService.disponiblesParaPaquete(
                reserva.getPaquete(),
                reserva.getParticipantes()
            )
        );

        return "reprogramar";
    }

    @PostMapping("/reprogramar")
    public String reprogramar(
            @RequestParam String folio,
            @RequestParam Long nuevoHorarioId,
            Principal principal,
            RedirectAttributes redirect) {

        try {

            service.reprogramar(
                principal.getName(),
                folio,
                nuevoHorarioId
            );

            redirect.addFlashAttribute(
                "mensaje",
                "Reservacion reprogramada correctamente."
            );

        } catch (IllegalArgumentException e) {

            redirect.addFlashAttribute(
                "error", e.getMessage()
            );
        }

        return "redirect:/cliente/reservaciones";
    }
}