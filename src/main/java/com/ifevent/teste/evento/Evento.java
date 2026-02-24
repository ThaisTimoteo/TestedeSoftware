package com.ifevent.teste.evento;

public class Evento {

    private String nome;
    private boolean disponivel;

    public Evento(String nome, boolean disponivel) {
        this.nome = nome;
        this.disponivel = disponivel;
    }

    public String getNome() {
        return nome;
    }

    public boolean isDisponivel() {
        return disponivel;
    }
}