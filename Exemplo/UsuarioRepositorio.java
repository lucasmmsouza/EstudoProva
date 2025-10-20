package com.example.meudiariodeviagem.model;

/**
 * Classe de Repositório (parte do Model).
 * A responsabilidade do Repositório é ser a única fonte de verdade para os dados.
 * Ele abstrai a origem dos dados (pode ser de uma API, banco de dados local, etc.).
 */
public class UsuarioRepositorio {

    /**
     * Simula a busca de dados de um usuário.
     * Em um aplicativo real, este método faria uma chamada de rede ou uma consulta
     * ao banco de dados para obter os dados do usuário logado.
     * @return um objeto Usuario com dados pré-definidos.
     */
    public Usuario getUsuario() {
        // Para este exemplo, apenas retornamos um usuário fixo.
        return new Usuario("Seren", "Exploradora Chefe");
    }
}
