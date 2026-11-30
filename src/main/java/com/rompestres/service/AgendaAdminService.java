package com.rompestres.service;

import com.rompestres.model.Sala;
import com.rompestres.model.Horario;
import com.rompestres.repository.SalaRepository;
import com.rompestres.repository.HorarioRepository;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDate;
import java.time.LocalTime;
import java.time.LocalDateTime;
import java.util.List;

@Service
public class AgendaAdminService {

    private final SalaRepository salas;
    private final HorarioRepository horarios;

    public AgendaAdminService(
            SalaRepository salas,
            HorarioRepository horarios) {

        this.salas = salas;
        this.horarios = horarios;
    }

    public List<Sala> listarSalas() {
        return salas.findAllByOrderByNombreAsc();
    }

    public List<Horario> listarHorarios() {
        return horarios.findAllByOrderByFechaAscHoraInicioAsc();
    }

    public Sala buscarSala(Long id) {
        return salas.findById(id)
            .orElseThrow(() ->
                new IllegalArgumentException("Sala no encontrada."));
    }

    @Transactional
    public Sala guardarSala(
            Long id, String nombre, int capacidad) {

        if (nombre == null || nombre.isBlank()
                || nombre.trim().length() > 100) {

            throw new IllegalArgumentException(
                "Ingresa un nombre valido.");
        }

        nombre = nombre.trim();

        if (capacidad < 1 || capacidad > 10) {

            throw new IllegalArgumentException(
                "La capacidad debe estar entre 1 y 10.");
        }

        Sala sala;

        if (id == null) {

            if (salas.existsByNombreIgnoreCase(nombre)) {
                throw new IllegalArgumentException(
                    "Ya existe una sala con ese nombre.");
            }

            sala = new Sala(nombre, capacidad);

        } else {

            sala = salas.buscarParaModificar(id)
                .orElseThrow(() ->
                    new IllegalArgumentException(
                        "Sala no encontrada."));

            if (salas.existsByNombreIgnoreCaseAndIdNot(nombre, id)) {

                throw new IllegalArgumentException(
                    "El nombre ya esta registrado.");
            }

            if (capacidad < sala.getCapacidad()) {

                if (horarios.existsBySalaIdAndOcupadosGreaterThan(id, 0)
                    || horarios.existsBySalaIdAndCupoGreaterThan(
                        id, capacidad)) {

                    throw new IllegalArgumentException(
                        "La capacidad afecta horarios existentes.");
                }
            }

            sala.setNombre(nombre);
            sala.setCapacidad(capacidad);
        }

        return salas.save(sala);
    }

    @Transactional
    public void cambiarEstadoHorario(Long id) {

        Horario horario = horarios.buscarParaReservar(id)
            .orElseThrow(() ->
                new IllegalArgumentException(
                    "Horario no encontrado."));

        if (horario.getOcupados() > 0) {

            throw new IllegalArgumentException(
                "No se puede modificar un horario reservado.");
        }

        if (!horario.isActivo()
                && !horario.getSala().isActiva()) {

            throw new IllegalArgumentException(
                "La sala esta desactivada.");
        }

        horario.setActivo(!horario.isActivo());

        horarios.save(horario);
    }

    @Transactional
    public Horario crearHorario(
            Long salaId,
            LocalDate fecha,
            LocalTime inicio,
            LocalTime fin,
            int cupo) {

        Sala sala = salas.buscarParaModificar(salaId)
            .orElseThrow(() ->
                new IllegalArgumentException(
                    "Sala no encontrada."));

        if (!sala.isActiva()) {

            throw new IllegalArgumentException(
                "La sala no esta activa.");
        }

        if (fecha == null || inicio == null || fin == null) {

            throw new IllegalArgumentException(
                "Completa la fecha y las horas.");
        }

        if (!LocalDateTime.of(fecha, inicio)
                .isAfter(LocalDateTime.now())) {

            throw new IllegalArgumentException(
                "Selecciona un horario futuro.");
        }

        if (!fin.isAfter(inicio)) {

            throw new IllegalArgumentException(
                "La hora final debe ser posterior al inicio.");
        }

        if (cupo < 1 || cupo > sala.getCapacidad()) {

            throw new IllegalArgumentException(
                "El cupo supera la capacidad permitida.");
        }

        if (horarios.contarSuperpuestos(
                salaId, fecha, inicio, fin) > 0) {

            throw new IllegalArgumentException(
                "Ya existe un horario en ese intervalo.");
        }

        Horario horario = new Horario(
            sala, fecha, inicio, fin, cupo
        );

        return horarios.save(horario);
    }

    @Transactional
    public void cambiarEstadoSala(Long id) {

        Sala sala = salas.buscarParaModificar(id)
            .orElseThrow(() ->
                new IllegalArgumentException(
                    "Sala no encontrada."));

        if (sala.isActiva()
                && horarios.existsBySalaIdAndOcupadosGreaterThan(id, 0)) {

            throw new IllegalArgumentException(
                "No puedes desactivar una sala con horarios reservados.");
        }

        sala.setActiva(!sala.isActiva());

        salas.save(sala);
    }
}