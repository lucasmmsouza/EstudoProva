package com.example.mvvm29092025.model;

public class Disciplina {
    private final String nome;
    private final String componente;
    private final String cargaHoraria;
    private final Dificuldade dificuldade;
    private final int periodo;

    public enum Dificuldade {
        FACIL, MEDIO, DIFICIL
    }

    public Disciplina(String nome, String componente, String cargaHoraria, Dificuldade dificuldade, int periodo) {
        this.nome = nome;
        this.componente = componente;
        this.cargaHoraria = cargaHoraria;
        this.dificuldade = dificuldade;
        this.periodo = periodo;
    }

    public String getNome() {
        return nome;
    }

    public String getComponente() {
        return componente;
    }

    public String getCargaHoraria() {
        return cargaHoraria;
    }

    public Dificuldade getDificuldade() {
        return dificuldade;
    }

    public int getPeriodo() {
        return periodo;
    }
}