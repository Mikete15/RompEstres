package com.rompestres.controller;

import com.rompestres.service.AgendaAdminService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import java.time.LocalDate;
import java.time.LocalTime;

@Controller
@RequestMapping("/admin/agenda")
public class AgendaAdminController {

    private final AgendaAdminService service;

    public AgendaAdminController(AgendaAdminService service) {
        this.service = service;
    }

    @GetMapping
    public String agenda(Model model) {

        model.addAttribute("salas", service.listarSalas());
        model.addAttribute("horarios", service.listarHorarios());

        return "admin-agenda";
    }

    @PostMapping("/salas/guardar")
    public String guardarSala(
            @RequestParam(required = false) Long id,
            @RequestParam String nombre,
            @RequestParam int capacidad,
            RedirectAttributes redirect) {

        try {

            service.guardarSala(id, nombre, capacidad);

            redirect.addFlashAttribute(
                "mensaje", "Sala guardada correctamente."
            );

        } catch (IllegalArgumentException e) {

            redirect.addFlashAttribute(
                "error", e.getMessage()
            );
        }

        return "redirect:/admin/agenda";
    }

    @PostMapping("/horarios/guardar")
    public String guardarHorario(
            @RequestParam Long salaId,
            @RequestParam LocalDate fecha,
            @RequestParam LocalTime inicio,
            @RequestParam LocalTime fin,
            @RequestParam int cupo,
            RedirectAttributes redirect) {

        try {

            service.crearHorario(
                salaId, fecha, inicio, fin, cupo
            );

            redirect.addFlashAttribute(
                "mensaje", "Horario creado correctamente."
            );

        } catch (IllegalArgumentException e) {

            redirect.addFlashAttribute(
                "error", e.getMessage()
            );
        }

        return "redirect:/admin/agenda";
    }

    @PostMapping("/horarios/estado/{id}")
    public String cambiarEstado(
            @PathVariable Long id,
            RedirectAttributes redirect) {

        try {

            service.cambiarEstadoHorario(id);

            redirect.addFlashAttribute(
                "mensaje", "Estado del horario actualizado."
            );

        } catch (IllegalArgumentException e) {

            redirect.addFlashAttribute(
                "error", e.getMessage()
            );
        }

        return "redirect:/admin/agenda";
    }

    @PostMapping("/salas/estado/{id}")
    public String cambiarEstadoSala(
            @PathVariable Long id,
            RedirectAttributes redirect) {

        try {

            service.cambiarEstadoSala(id);

            redirect.addFlashAttribute(
                "mensaje", "Estado de la sala actualizado."
            );

        } catch (IllegalArgumentException e) {

            redirect.addFlashAttribute(
                "error", e.getMessage()
            );
        }

        return "redirect:/admin/agenda";
    }
}