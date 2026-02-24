package com.ifevent.teste.sessao;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
public class SessaoServiceTest {

    @Mock
    private SessaoRepository repository;

    @InjectMocks
    private SessaoService service;

    // TC_006
    @Test
    void deveRealizarLogoutComConfirmacao() {
        service.autenticar();
        service.logout(true);

        verify(repository, times(1)).encerrarSessao();
        assertFalse(service.estaAutenticado());
    }

    // TC_007
    @Test
    void naoDeveRealizarLogoutSemConfirmacao() {
        service.autenticar();

        assertThrows(IllegalArgumentException.class,
                () -> service.logout(false));
    }

    // TC_008
    @Test
    void deveBloquearAcessoAposLogout() {
        service.autenticar();
        service.logout(true);

        assertFalse(service.estaAutenticado());
    }

    // TC_009
    @Test
    void naoDeveRestaurarSessaoAutomaticamente() {
        service.autenticar();
        service.logout(true);

        assertFalse(service.estaAutenticado());
    }

    // TC_010
    @Test
    void usuarioAutenticadoPodeVerLogout() {
        service.autenticar();
        assertTrue(service.estaAutenticado());
    }
}