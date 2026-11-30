package com.rompestres.repository;

import com.rompestres.model.Horario;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Lock;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import jakarta.persistence.LockModeType;

import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

public interface HorarioRepository
        extends JpaRepository<Horario, Long> {

    List<Horario> findByActivoTrueAndFechaGreaterThanEqualOrderByFechaAscHoraInicioAsc(
            LocalDate fecha
    );

    List<Horario> findAllByOrderByFechaAscHoraInicioAsc();

    @Lock(LockModeType.PESSIMISTIC_WRITE)
    @Query("select h from Horario h where h.id = :id")
    Optional<Horario> buscarParaReservar(@Param("id") Long id);

    boolean existsBySalaIdAndOcupadosGreaterThan(
        Long salaId, int ocupados
    );

    boolean existsBySalaIdAndCupoGreaterThan(
        Long salaId, int cupo
    );

    @Query("""
        select count(h) from Horario h
        where h.sala.id = :salaId
        and h.fecha = :fecha
        and h.horaInicio < :fin
        and h.horaFin > :inicio
        """)
    long contarSuperpuestos(
        @Param("salaId") Long salaId,
        @Param("fecha") LocalDate fecha,
        @Param("inicio") java.time.LocalTime inicio,
        @Param("fin") java.time.LocalTime fin
    );
}