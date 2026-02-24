package com.ifevent.teste.evento;

import java.util.HashSet;
import java.util.Set;

public class EventoService {

    private EventoRepository repository;
    private Set<String> inscritos = new HashSet<>();

    public EventoService(EventoRepository repository) {
        this.repository = repository;
    }

    public void inscrever(String login, Evento evento, boolean autenticado) {

        if (!autenticado)
            throw new IllegalArgumentException("Usuário não autenticado");

        if (!evento.isDisponivel())
            throw new IllegalArgumentException("Evento indisponível");

        String chave = login + evento.getNome();

        if (inscritos.contains(chave))
            throw new IllegalArgumentException("Inscrição duplicada");

        inscritos.add(chave);
        repository.salvarInscricao(login, evento);
    }
}