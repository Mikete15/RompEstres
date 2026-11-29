package com.rompestres.service;

import com.rompestres.model.Rol;
import com.rompestres.model.Usuario;
import com.rompestres.repository.UsuarioRepository;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import java.util.Locale;
import java.nio.charset.StandardCharsets;

@Service
public class UsuarioService {

    private final UsuarioRepository repository;
    private final PasswordEncoder passwordEncoder;

    public UsuarioService(
            UsuarioRepository repository,
            PasswordEncoder passwordEncoder) {
        this.repository = repository;
        this.passwordEncoder = passwordEncoder;
    }

    @Transactional
    public Usuario registrar(
            String nombre,
            String email,
            String password) {

        if (nombre == null || nombre.isBlank()
                || nombre.trim().length() > 100) {
            throw new IllegalArgumentException(
                    "Ingresa un nombre valido.");
        }

        if (email == null || email.length() > 150
                || !email.trim().matches("^[^\\s@]+@[^\\s@]+\\.[^\\s@]+$")) {
            throw new IllegalArgumentException(
                    "Ingresa un correo valido.");
        }

        email = email.trim().toLowerCase(Locale.ROOT);

        if (repository.existsByEmailIgnoreCase(email)) {
            throw new IllegalArgumentException(
                    "El correo ya esta registrado.");
        }

        if (password == null || password.length() < 8
                || password.getBytes(StandardCharsets.UTF_8).length > 72) {
            throw new IllegalArgumentException(
                    "La contrasena debe tener al menos 8 caracteres y no superar 72 bytes.");
        }

        Usuario usuario = new Usuario();
        usuario.setNombre(nombre.trim());
        usuario.setEmail(email);
        usuario.setPassword(passwordEncoder.encode(password));
        usuario.setRol(Rol.CLIENTE);
        usuario.setActivo(true);

        return repository.save(usuario);
    }
}