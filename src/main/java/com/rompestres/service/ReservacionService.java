package com.rompestres.service;

import com.rompestres.model.*;
import com.rompestres.repository.*;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.Duration;
import java.time.LocalDateTime;
import java.util.List;
import java.util.UUID;

@Service
public class ReservacionService {

    private final ReservacionRepository reservaciones;
    private final HorarioRepository horarios;
    private final PaqueteRepository paquetes;
    private final UsuarioRepository usuarios;

    public ReservacionService(
            ReservacionRepository reservaciones,
            HorarioRepository horarios,
            PaqueteRepository paquetes,
            UsuarioRepository usuarios) {

        this.reservaciones = reservaciones;
        this.horarios = horarios;
        this.paquetes = paquetes;
        this.usuarios = usuarios;
    }

    @Transactional
    public Reservacion reservar(
            String email,
            Long paqueteId,
            Long horarioId,
            int participantes) {

        Usuario usuario = usuarios.findByEmailIgnoreCase(email)
                .orElseThrow(() ->
                    new IllegalArgumentException("Usuario no encontrado."));

        if (!usuario.isActivo() || usuario.getRol() != Rol.CLIENTE) {
            throw new IllegalArgumentException(
                "Usuario no autorizado para reservar.");
        }

        Paquete paquete = paquetes.findById(paqueteId)
                .orElseThrow(() ->
                    new IllegalArgumentException("Paquete no encontrado."));

        Horario horario = horarios.buscarParaReservar(horarioId)
                .orElseThrow(() ->
                    new IllegalArgumentException("Horario no encontrado."));

        if (!paquete.isActivo()) {
            throw new IllegalArgumentException(
                "El paquete no esta disponible.");
        }

        if (!horario.isActivo() || !horario.getSala().isActiva()) {
            throw new IllegalArgumentException(
                "El horario o la sala no estan disponibles.");
        }

        if (participantes < 1
                || participantes > paquete.getMaxParticipantes()
                || participantes > horario.getDisponibles()
                || participantes > horario.getSala().getCapacidad()) {

            throw new IllegalArgumentException(
                "Numero de participantes no permitido.");
        }

        if (horario.getOcupados() != 0) {
            throw new IllegalArgumentException(
                "Este horario ya fue reservado.");
        }

        if (!LocalDateTime.of(
                horario.getFecha(),
                horario.getHoraInicio()
            ).isAfter(LocalDateTime.now())) {

            throw new IllegalArgumentException(
                "No puedes reservar un horario pasado.");
        }

        long minutos = Duration.between(
                horario.getHoraInicio(),
                horario.getHoraFin()
        ).toMinutes();

        if (minutos < paquete.getDuracionMinutos()) {
            throw new IllegalArgumentException(
                "El horario no es compatible con el paquete.");
        }

        Reservacion reserva = new Reservacion();

        reserva.setFolio("RE-" + UUID.randomUUID()
                .toString().replace("-", "").toUpperCase());

        reserva.setUsuario(usuario);
        reserva.setPaquete(paquete);
        reserva.setHorario(horario);
        reserva.setParticipantes(participantes);
        reserva.setTotal(paquete.getPrecio());
        reserva.setFechaCreacion(LocalDateTime.now());
        reserva.setEstado(EstadoReservacion.CONFIRMADA);

        horario.setOcupados(participantes);
        horarios.save(horario);

        return reservaciones.save(reserva);
    }

    public List<Reservacion> misReservaciones(String email) {

        return reservaciones
                .findByUsuarioEmailIgnoreCaseOrderByFechaCreacionDesc(email);
    }

    public List<Reservacion> listarTodas() {

        return reservaciones.findAllByOrderByFechaCreacionDesc();
    }

    @Transactional
    public void cancelar(String email, String folio) {

        Reservacion reserva = reservaciones
            .buscarParaModificar(folio, email)
            .orElseThrow(() ->
                new IllegalArgumentException(
                    "Reservacion no encontrada."));

        Horario horario = horarios
            .buscarParaReservar(reserva.getHorario().getId())
            .orElseThrow(() ->
                new IllegalArgumentException(
                    "Horario no encontrado."));

        reservaciones.flush();

        if (reserva.getEstado() != EstadoReservacion.CONFIRMADA) {
            throw new IllegalArgumentException(
                "Esta reservacion no se puede cancelar.");
        }

        if (!LocalDateTime.of(
                horario.getFecha(),
                horario.getHoraInicio()
            ).isAfter(LocalDateTime.now())) {

            throw new IllegalArgumentException(
                "No puedes cancelar una reservacion pasada.");
        }

        reserva.setEstado(EstadoReservacion.CANCELADA);
        horario.setOcupados(0);

        horarios.save(horario);
        reservaciones.save(reserva);
    }

    @Transactional
    public void reprogramar(
            String email,
            String folio,
            Long nuevoHorarioId) {

        Reservacion reserva = reservaciones
            .buscarParaModificar(folio, email)
            .orElseThrow(() ->
                new IllegalArgumentException(
                    "Reservacion no encontrada."));

        if (reserva.getEstado() != EstadoReservacion.CONFIRMADA) {
            throw new IllegalArgumentException(
                "Solo puedes reprogramar reservas confirmadas.");
        }

        Long anteriorId = reserva.getHorario().getId();

        if (anteriorId.equals(nuevoHorarioId)) {
            throw new IllegalArgumentException(
                "Selecciona un horario diferente.");
        }

        Long primeroId = Math.min(anteriorId, nuevoHorarioId);
        Long segundoId = Math.max(anteriorId, nuevoHorarioId);

        Horario primero = horarios.buscarParaReservar(primeroId)
            .orElseThrow(() ->
                new IllegalArgumentException("Horario no encontrado."));

        Horario segundo = horarios.buscarParaReservar(segundoId)
            .orElseThrow(() ->
                new IllegalArgumentException("Horario no encontrado."));

        Horario anterior = anteriorId.equals(primeroId)
            ? primero : segundo;

        Horario nuevo = nuevoHorarioId.equals(primeroId)
            ? primero : segundo;

        Paquete paquete = reserva.getPaquete();
        int participantes = reserva.getParticipantes();

        LocalDateTime ahora = LocalDateTime.now();

        if (!LocalDateTime.of(
                anterior.getFecha(),
                anterior.getHoraInicio()).isAfter(ahora)) {

            throw new IllegalArgumentException(
                "La reservacion ya inicio o termino.");
        }

        if (!nuevo.isActivo()
                || !nuevo.getSala().isActiva()
                || !paquete.isActivo()
                || nuevo.getOcupados() != 0
                || nuevo.getDisponibles() < participantes
                || nuevo.getSala().getCapacidad() < participantes
                || paquete.getMaxParticipantes() < participantes) {

            throw new IllegalArgumentException(
                "El nuevo horario no esta disponible.");
        }

        if (!LocalDateTime.of(
                nuevo.getFecha(),
                nuevo.getHoraInicio()).isAfter(ahora)) {

            throw new IllegalArgumentException(
                "Selecciona un horario futuro.");
        }

        if (Duration.between(
                nuevo.getHoraInicio(),
                nuevo.getHoraFin()).toMinutes()
                < paquete.getDuracionMinutos()) {

            throw new IllegalArgumentException(
                "El horario no es compatible con el paquete.");
        }

        anterior.setOcupados(0);
        nuevo.setOcupados(participantes);

        reserva.setHorario(nuevo);

        horarios.save(anterior);
        horarios.save(nuevo);
        reservaciones.save(reserva);
    }
}