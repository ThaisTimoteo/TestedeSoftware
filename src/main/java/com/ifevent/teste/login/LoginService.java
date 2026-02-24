package com.ifevent.teste.login;

public class LoginService {

    private LoginRepository repository;

    public LoginService(LoginRepository repository) {
        this.repository = repository;
    }

    public void login(Login login) {

        if (login.getEmail() == null || !login.getEmail().endsWith("@ifpe.edu.br")) {
            throw new IllegalArgumentException("Email inválido");
        }

        if (login.getSenha() == null || login.getSenha().length() < 6) {
            throw new IllegalArgumentException("Senha inválida");
        }

        repository.autenticar(login);
    }
}