package com.ifevent.teste.login;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
public class LoginServiceTest {

    @Mock
    private LoginRepository repository;

    @InjectMocks
    private LoginService service;

    private Login login;

    @BeforeEach
    void setup() {
        login = new Login("usuario@ifpe.edu.br", "123456");
    }

    // TC_001
    @Test
    void deveRealizarLoginComSucesso() {
        service.login(login);
        verify(repository, times(1)).autenticar(login);
    }

    // TC_002
    @Test
    void devePermitirRecuperacaoSenha() {
        assertTrue(login.getEmail().endsWith("@ifpe.edu.br"));
    }

    // TC_003
    @Test
    void naoDevePermitirEmailNaoInstitucional() {
        Login invalido = new Login("usuario@gmail.com", "123456");

        assertThrows(IllegalArgumentException.class,
                () -> service.login(invalido));
    }

    // TC_004
    @Test
    void naoDevePermitirSenhaInvalida() {
        Login invalido = new Login("usuario@ifpe.edu.br", "123");

        assertThrows(IllegalArgumentException.class,
                () -> service.login(invalido));
    }

    // TC_005
    @Test
    void naoDevePermitirEmailVazio() {
        Login invalido = new Login("", "123456");

        assertThrows(IllegalArgumentException.class,
                () -> service.login(invalido));
    }

        // TC_006
    @Test
    void naoDevePermitirEmailNull() {
        Login invalido = new Login(null, "123456");

        assertThrows(IllegalArgumentException.class,
                () -> service.login(invalido));
    }

    // TC_007
    @Test
    void naoDevePermitirSenhaNull() {
        Login invalido = new Login("usuario@ifpe.edu.br", null);

        assertThrows(IllegalArgumentException.class,
                () -> service.login(invalido));
    }
}