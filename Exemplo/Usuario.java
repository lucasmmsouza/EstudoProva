package com.example.meudiariodeviagem.model;

/**
 * Classe de Modelo (Model) - POJO (Plain Old Java Object).
 * Representa a estrutura de dados de um Usuário.
 * Não contém lógica de Android, apenas os dados e métodos para acessá-los.
 */
public class Usuario {
    private String nome;
    private String status;

    // Construtor para criar uma instância de Usuário com dados iniciais.
    public Usuario(String nome, String status) {
        this.nome = nome;
        this.status = status;
    }

    // Getter para o atributo 'nome'.
    public String getNome() {
        return nome;
    }

    // Getter para o atributo 'status'.
    public String getStatus() {
        return status;
    }
}
