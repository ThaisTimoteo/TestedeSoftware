package com.ifevent.teste.evento;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
public class EventoServiceTest {

    @Mock
    private EventoRepository repository;

    @InjectMocks
    private EventoService service;

    private Evento evento;

    @BeforeEach
    void setup() {
        evento = new Evento("Semana Tech", true);
    }

    // TC_011
    @Test
    void devePermitirInscricao() {
        service.inscrever("usuario@ifpe.edu.br", evento, true);
        verify(repository, times(1))
                .salvarInscricao("usuario@ifpe.edu.br", evento);
    }

    // TC_012
    @Test
    void naoDevePermitirDuplicidade() {
        service.inscrever("usuario@ifpe.edu.br", evento, true);

        assertThrows(IllegalArgumentException.class,
                () -> service.inscrever("usuario@ifpe.edu.br", evento, true));
    }

    // TC_013
    @Test
    void naoDevePermitirSemLogin() {
        assertThrows(IllegalArgumentException.class,
                () -> service.inscrever("usuario@ifpe.edu.br", evento, false));
    }

    // TC_014
    @Test
    void naoDevePermitirEventoIndisponivel() {
        Evento indisponivel = new Evento("Palestra", false);

        assertThrows(IllegalArgumentException.class,
                () -> service.inscrever("usuario@ifpe.edu.br", indisponivel, true));
    }

    // TC_015
    @Test
    void deveValidarEventoDisponivel() {
        assertTrue(evento.isDisponivel());
    }
}