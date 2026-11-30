package com.rompestres.config;

import com.rompestres.model.Paquete;
import com.rompestres.repository.PaqueteRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import java.math.BigDecimal;
import java.util.List;

@Configuration
public class DatosIniciales {

    @Bean
    CommandLineRunner cargarPaquetes(
            PaqueteRepository repository) {

        return args -> {

            if (repository.count() == 0) {

                repository.saveAll(List.of(

                    new Paquete(
                        "Desahogo basico",
                        "Experiencia individual con objetos seleccionados.",
                        new BigDecimal("299.00"),
                        20, 1, 10
                    ),

                    new Paquete(
                        "Duo extremo",
                        "Experiencia recreativa para dos participantes.",
                        new BigDecimal("549.00"),
                        30, 2, 20
                    ),

                    new Paquete(
                        "Rompimiento XL",
                        "Experiencia ampliada para grupos pequenos.",
                        new BigDecimal("799.00"),
                        45, 3, 35
                    ),

                    new Paquete(
                        "Caos total",
                        "Experiencia grupal con una mayor cantidad de objetos.",
                        new BigDecimal("1199.00"),
                        60, 4, 50
                    )
                ));

                System.out.println(
                    "Catalogo inicial de RompEstres cargado.");
            }
        };
    }
}