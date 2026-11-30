package com.rompestres;

import com.rompestres.model.Paquete;
import com.rompestres.repository.PaqueteRepository;
import com.rompestres.service.PaqueteService;
import org.junit.jupiter.api.Test;

import java.math.BigDecimal;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

class PaqueteServiceTests {

    private final PaqueteRepository repository =
            mock(PaqueteRepository.class);

    private final PaqueteService service =
            new PaqueteService(repository);

    private Paquete paqueteValido() {
        return new Paquete(
                "Paquete de prueba",
                "Experiencia recreativa",
                new BigDecimal("299.00"),
                20, 2, 10
        );
    }

    @Test
    void guardarPaqueteValido() {
        Paquete paquete = paqueteValido();

        when(repository.save(paquete)).thenReturn(paquete);

        assertEquals(paquete, service.guardar(paquete));

        verify(repository).save(paquete);
    }

    @Test
    void rechazarPrecioNegativo() {
        Paquete paquete = paqueteValido();
        paquete.setPrecio(new BigDecimal("-100"));

        assertThrows(
                IllegalArgumentException.class,
                () -> service.guardar(paquete)
        );

        verify(repository, never()).save(any(Paquete.class));
    }

    @Test
    void rechazarDuracionInvalida() {
        Paquete paquete = paqueteValido();
        paquete.setDuracionMinutos(0);

        assertThrows(
                IllegalArgumentException.class,
                () -> service.guardar(paquete)
        );
    }

    @Test
    void rechazarParticipantesInvalidos() {
        Paquete paquete = paqueteValido();
        paquete.setMaxParticipantes(0);

        assertThrows(
                IllegalArgumentException.class,
                () -> service.guardar(paquete)
        );
    }

    @Test
    void rechazarPaqueteSinObjetos() {
        Paquete paquete = paqueteValido();
        paquete.setCantidadObjetos(0);

        assertThrows(
                IllegalArgumentException.class,
                () -> service.guardar(paquete)
        );
    }

    @Test
    void rechazarNombreVacio() {
        Paquete paquete = paqueteValido();
        paquete.setNombre("");

        assertThrows(
                IllegalArgumentException.class,
                () -> service.guardar(paquete)
        );
    }
}