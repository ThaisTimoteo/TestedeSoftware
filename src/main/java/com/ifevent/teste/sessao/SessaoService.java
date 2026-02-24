package com.ifevent.teste.sessao;

public class SessaoService {

    private SessaoRepository repository;
    private boolean autenticado = false;

    public SessaoService(SessaoRepository repository) {
        this.repository = repository;
    }

    public void autenticar() {
        autenticado = true;
    }

    public void logout(boolean confirmar) {

        if (!confirmar) {
            throw new IllegalArgumentException("Logout cancelado");
        }

        autenticado = false;
        repository.encerrarSessao();
    }

    public boolean estaAutenticado() {
        return autenticado;
    }
}