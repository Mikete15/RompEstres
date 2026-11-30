package com.rompestres.controller;

import com.rompestres.service.PaqueteService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class PaqueteController {

    private final PaqueteService paqueteService;

    public PaqueteController(PaqueteService paqueteService) {
        this.paqueteService = paqueteService;
    }

    @GetMapping("/paquetes")
    public String listarPaquetes(Model model) {

        model.addAttribute(
            "paquetes",
            paqueteService.listarActivos()
        );

        return "paquetes";
    }
}