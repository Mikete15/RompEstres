package com.rompestres.config;

import com.rompestres.model.Sala;
import com.rompestres.model.Horario;
import com.rompestres.repository.SalaRepository;
import com.rompestres.repository.HorarioRepository;

import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import java.time.LocalDate;
import java.time.LocalTime;
import java.util.ArrayList;
import java.util.List;

@Configuration
public class AgendaInicial {

    @Bean
    CommandLineRunner cargarAgenda(
            SalaRepository salaRepository,
            HorarioRepository horarioRepository) {

        return args -> {

            if (salaRepository.count() == 0) {

                salaRepository.saveAll(List.of(
                    new Sala("Sala 1 - Individual", 1),
                    new Sala("Sala 2 - Duo", 2),
                    new Sala("Sala 3 - Grupal", 4)
                ));
            }

            if (horarioRepository.count() == 0) {

                List<Sala> salas =
                    salaRepository.findByActivaTrueOrderByNombreAsc();

                List<Horario> horarios = new ArrayList<>();

                int[] horas = {10, 12, 14, 16, 18, 20};

                for (int dia = 1; dia <= 14; dia++) {

                    LocalDate fecha =
                            LocalDate.now().plusDays(dia);

                    for (Sala sala : salas) {

                        for (int hora : horas) {

                            LocalTime inicio =
                                    LocalTime.of(hora, 0);

                            LocalTime fin =
                                    inicio.plusMinutes(90);

                            horarios.add(new Horario(
                                sala,
                                fecha,
                                inicio,
                                fin,
                                sala.getCapacidad()
                            ));
                        }
                    }
                }

                horarioRepository.saveAll(horarios);

                System.out.println(
                    "Agenda inicial cargada: "
                    + horarios.size() + " horarios."
                );
            }
        };
    }
}