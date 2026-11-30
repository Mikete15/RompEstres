package com.rompestres.config;

import com.rompestres.model.Usuario;
import com.rompestres.model.Rol;
import com.rompestres.repository.UsuarioRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.crypto.password.PasswordEncoder;
import java.nio.charset.StandardCharsets;
import java.util.Locale;

@Configuration
public class AdminInicial {

    @Bean
    CommandLineRunner crearAdministrador(
            UsuarioRepository repository,
            PasswordEncoder encoder) {

        return args -> {

            String email = System.getenv("ROMPESTRES_ADMIN_EMAIL");
            String password = System.getenv("ROMPESTRES_ADMIN_PASSWORD");

            if (email == null || password == null
                    || email.isBlank()
                    || password.length() < 12
                    || password.getBytes(StandardCharsets.UTF_8).length > 72) {
                return;
            }

            email = email.trim().toLowerCase(Locale.ROOT);

            if (!repository.existsByEmailIgnoreCase(email)) {

                Usuario admin = new Usuario();

                admin.setNombre("Administrador RompEstres");
                admin.setEmail(email);
                admin.setPassword(encoder.encode(password));
                admin.setRol(Rol.ADMINISTRADOR);
                admin.setActivo(true);

                repository.save(admin);

                System.out.println(
                    "Administrador de RompEstres creado correctamente."
                );
            }
        };
    }
}