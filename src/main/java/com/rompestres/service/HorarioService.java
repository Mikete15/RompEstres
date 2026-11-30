package com.rompestres.service;

import com.rompestres.model.Horario;
import com.rompestres.model.Paquete;
import com.rompestres.repository.HorarioRepository;

import org.springframework.stereotype.Service;

import java.time.Duration;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.List;

@Service
public class HorarioService {

    private final HorarioRepository repository;

    public HorarioService(HorarioRepository repository) {
        this.repository = repository;
    }

    public List<Horario> listarTodos() {
        return repository.findAllByOrderByFechaAscHoraInicioAsc();
    }

    public List<Horario> listarDisponibles() {

        LocalDateTime ahora = LocalDateTime.now();

        return repository
            .findByActivoTrueAndFechaGreaterThanEqualOrderByFechaAscHoraInicioAsc(
                ahora.toLocalDate()
            )
            .stream()
            .filter(h -> h.getSala().isActiva())
            .filter(h -> h.getDisponibles() > 0)
            .filter(h -> h.getOcupados() == 0)
            .filter(h -> LocalDateTime.of(
                h.getFecha(),
                h.getHoraInicio()
            ).isAfter(ahora))
            .toList();
    }

    public List<Horario> disponiblesParaPaquete(
            Paquete paquete, int participantes) {

        if (!paquete.isActivo()
                || participantes < 1
                || participantes > paquete.getMaxParticipantes()) {

            throw new IllegalArgumentException(
                "Paquete o numero de participantes invalido."
            );
        }

        return listarDisponibles()
            .stream()
            .filter(h -> h.getDisponibles() >= participantes)
            .filter(h -> h.getSala().getCapacidad() >= participantes)
            .filter(h -> Duration.between(
                h.getHoraInicio(),
                h.getHoraFin()
            ).toMinutes() >= paquete.getDuracionMinutos())
            .toList();
    }
}