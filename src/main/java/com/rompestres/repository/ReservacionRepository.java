package com.rompestres.repository;

import com.rompestres.model.Reservacion;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Optional;

public interface ReservacionRepository
        extends JpaRepository<Reservacion, Long> {

    List<Reservacion> findByUsuarioEmailIgnoreCaseOrderByFechaCreacionDesc(
        String email
    );

    Optional<Reservacion> findByFolioAndUsuarioEmailIgnoreCase(
        String folio, String email
    );

    List<Reservacion> findAllByOrderByFechaCreacionDesc();

    @org.springframework.data.jpa.repository.Lock(
        jakarta.persistence.LockModeType.PESSIMISTIC_WRITE
    )
    @org.springframework.data.jpa.repository.Query(
        "select r from Reservacion r where r.folio = :folio and lower(r.usuario.email) = lower(:email)"
    )
    Optional<Reservacion> buscarParaModificar(
        @org.springframework.data.repository.query.Param("folio") String folio,
        @org.springframework.data.repository.query.Param("email") String email
    );
}