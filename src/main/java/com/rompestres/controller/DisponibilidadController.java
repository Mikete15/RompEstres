package com.rompestres.controller;

import com.rompestres.model.Paquete;
import com.rompestres.service.HorarioService;
import com.rompestres.service.PaqueteService;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
@RequestMapping("/cliente/reservar")
public class DisponibilidadController {

    private final HorarioService horarioService;
    private final PaqueteService paqueteService;

    public DisponibilidadController(
            HorarioService horarioService,
            PaqueteService paqueteService) {

        this.horarioService = horarioService;
        this.paqueteService = paqueteService;
    }

    @GetMapping("/{paqueteId}")
    public String disponibilidad(
            @PathVariable Long paqueteId,
            @RequestParam(defaultValue = "1") int participantes,
            Model model) {

        Paquete paquete = paqueteService.buscarPorId(paqueteId);

        model.addAttribute("paquete", paquete);
        model.addAttribute("participantes", participantes);

        try {

            model.addAttribute(
                "horarios",
                horarioService.disponiblesParaPaquete(
                    paquete, participantes
                )
            );

        } catch (IllegalArgumentException e) {

            model.addAttribute("error", e.getMessage());
            model.addAttribute("horarios", java.util.List.of());
        }

        return "disponibilidad";
    }
}