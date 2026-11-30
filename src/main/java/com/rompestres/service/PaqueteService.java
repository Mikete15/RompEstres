package com.rompestres.service;

import com.rompestres.model.Paquete;
import com.rompestres.repository.PaqueteRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;
import java.util.List;

@Service
public class PaqueteService {

    private final PaqueteRepository repository;

    public PaqueteService(PaqueteRepository repository) {
        this.repository = repository;
    }

    public List<Paquete> listarActivos() {
        return repository.findByActivoTrueOrderByPrecioAsc();
    }

    public List<Paquete> listarTodos() {
        return repository.findAllByOrderByPrecioAsc();
    }

    public Paquete buscarPorId(Long id) {
        return repository.findById(id)
                .orElseThrow(() ->
                        new IllegalArgumentException(
                                "Paquete no encontrado."));
    }

    @Transactional
    public Paquete guardar(Paquete paquete) {

        if (paquete.getNombre() == null
                || paquete.getNombre().isBlank()
                || paquete.getNombre().trim().length() > 100) {
            throw new IllegalArgumentException(
                    "Ingresa un nombre valido.");
        }

        if (paquete.getDescripcion() == null
                || paquete.getDescripcion().isBlank()
                || paquete.getDescripcion().length() > 500) {
            throw new IllegalArgumentException(
                    "Ingresa una descripcion valida.");
        }

        if (paquete.getPrecio() == null
                || paquete.getPrecio().compareTo(BigDecimal.ZERO) <= 0
                || paquete.getPrecio().compareTo(
                    new BigDecimal("99999999.99")) > 0
                || paquete.getPrecio().stripTrailingZeros().scale() > 2) {
            throw new IllegalArgumentException(
                    "Ingresa un precio valido.");
        }

        if (paquete.getDuracionMinutos() < 10
                || paquete.getDuracionMinutos() > 180) {
            throw new IllegalArgumentException(
                    "La duracion debe estar entre 10 y 180 minutos.");
        }

        if (paquete.getMaxParticipantes() < 1
                || paquete.getMaxParticipantes() > 10) {
            throw new IllegalArgumentException(
                    "El numero de participantes debe estar entre 1 y 10.");
        }

        if (paquete.getCantidadObjetos() < 1) {
            throw new IllegalArgumentException(
                    "Debe incluir al menos un objeto.");
        }

        paquete.setNombre(paquete.getNombre().trim());

        return repository.save(paquete);
    }

    @Transactional
    public void cambiarEstado(Long id) {

        Paquete paquete = buscarPorId(id);
        paquete.setActivo(!paquete.isActivo());
        repository.save(paquete);
    }
}