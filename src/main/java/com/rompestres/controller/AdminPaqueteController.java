package com.rompestres.controller;

import com.rompestres.model.Paquete;
import com.rompestres.service.PaqueteService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import java.math.BigDecimal;

@Controller
@RequestMapping("/admin/paquetes")
public class AdminPaqueteController {

    private final PaqueteService service;

    public AdminPaqueteController(PaqueteService service) {
        this.service = service;
    }

    @GetMapping
    public String listar(Model model) {

        model.addAttribute("paquetes", service.listarTodos());

        return "admin-paquetes";
    }

    @GetMapping("/nuevo")
    public String nuevo(Model model) {

        model.addAttribute("paquete", new Paquete());

        return "paquete-form";
    }

    @GetMapping("/editar/{id}")
    public String editar(@PathVariable Long id, Model model) {

        model.addAttribute("paquete", service.buscarPorId(id));

        return "paquete-form";
    }

    @PostMapping("/guardar")
    public String guardar(
            @RequestParam(required = false) Long id,
            @RequestParam String nombre,
            @RequestParam String descripcion,
            @RequestParam BigDecimal precio,
            @RequestParam int duracionMinutos,
            @RequestParam int maxParticipantes,
            @RequestParam int cantidadObjetos,
            Model model) {

        Paquete paquete = id == null
                ? new Paquete()
                : service.buscarPorId(id);

        paquete.setNombre(nombre);
        paquete.setDescripcion(descripcion);
        paquete.setPrecio(precio);
        paquete.setDuracionMinutos(duracionMinutos);
        paquete.setMaxParticipantes(maxParticipantes);
        paquete.setCantidadObjetos(cantidadObjetos);

        try {

            service.guardar(paquete);

            return "redirect:/admin/paquetes?guardado";

        } catch (IllegalArgumentException e) {

            model.addAttribute("error", e.getMessage());
            model.addAttribute("paquete", paquete);

            return "paquete-form";
        }
    }

    @PostMapping("/estado/{id}")
    public String cambiarEstado(@PathVariable Long id) {

        service.cambiarEstado(id);

        return "redirect:/admin/paquetes?actualizado";
    }
}