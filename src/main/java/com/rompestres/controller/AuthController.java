package com.rompestres.controller;

import com.rompestres.service.UsuarioService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;
import java.security.Principal;

@Controller
public class AuthController {

    private final UsuarioService usuarioService;

    public AuthController(UsuarioService usuarioService) {
        this.usuarioService = usuarioService;
    }

    @GetMapping("/")
    public String inicio() {
        return "index";
    }

    @GetMapping("/login")
    public String login() {
        return "login";
    }

    @GetMapping("/registro")
    public String registro() {
        return "registro";
    }

    @PostMapping("/registro")
    public String registrar(
            @RequestParam String nombre,
            @RequestParam String email,
            @RequestParam String password,
            @RequestParam String confirmarPassword,
            Model model) {

        try {
            if (!password.equals(confirmarPassword)) {
                throw new IllegalArgumentException(
                        "Las contrasenas no coinciden.");
            }

            usuarioService.registrar(nombre, email, password);

            return "redirect:/login?registro";

        } catch (IllegalArgumentException e) {
            model.addAttribute("error", e.getMessage());
            model.addAttribute("nombre", nombre);
            model.addAttribute("email", email);

            return "registro";
        }
    }

    @GetMapping("/dashboard")
    public String dashboard(Principal principal, jakarta.servlet.http.HttpServletRequest request, Model model) {

        model.addAttribute("usuario", principal.getName());
        model.addAttribute("esAdmin", request.isUserInRole("ADMINISTRADOR"));
        model.addAttribute("esCliente", request.isUserInRole("CLIENTE"));

        return "dashboard";
    }
}