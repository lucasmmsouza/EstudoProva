
package com.example.mvvm29092025.repository;

import com.example.mvvm29092025.model.Disciplina;
import java.util.ArrayList;
import java.util.List;

public class DisciplinasRepository {

    private final List<Disciplina> disciplinas = new ArrayList<>();

    public DisciplinasRepository() {
        carregarDisciplinas();
    }

    private void carregarDisciplinas() {

        // Período 1
        disciplinas.add(new Disciplina("Fundamentos de Redes de Computadores", "TCN.0425", "72h", Disciplina.Dificuldade.MEDIO, 1));
        disciplinas.add(new Disciplina("Informática Instrumental", "TCN.0621", "72h", Disciplina.Dificuldade.FACIL, 1));
        disciplinas.add(new Disciplina("Inglês Técnico", "TCN.0095", "30h", Disciplina.Dificuldade.FACIL, 1));
        disciplinas.add(new Disciplina("Introdução À Computação", "TCN.0591", "66h", Disciplina.Dificuldade.FACIL, 1));
        disciplinas.add(new Disciplina("Introdução À Lógica", "TCN.0168", "72h", Disciplina.Dificuldade.MEDIO, 1));
        disciplinas.add(new Disciplina("Tendências Tecnológicas Para O Mercado de Ti", "TCN.0570", "36h", Disciplina.Dificuldade.FACIL, 1));

        // Período 2
        disciplinas.add(new Disciplina("Análise de Sistemas", "TCN.0608", "72h", Disciplina.Dificuldade.MEDIO, 2));
        disciplinas.add(new Disciplina("Fundamentos e Projetos de Banco de Dados", "TCN.0637", "72h", Disciplina.Dificuldade.FACIL, 2));
        disciplinas.add(new Disciplina("introdução Á Programação", "TCN.0576", "80h", Disciplina.Dificuldade.DIFICIL, 2));
        disciplinas.add(new Disciplina("Programação Básica Para Web", "TCN.0366", "72h", Disciplina.Dificuldade.MEDIO, 2));
        disciplinas.add(new Disciplina("Programação Orientada a Objetos", "TCN.0766", "72h", Disciplina.Dificuldade.DIFICIL, 2));

        // Período 3
        disciplinas.add(new Disciplina("Admnistração de Sistemas Proprietários", "TCN.04.06", "36h", Disciplina.Dificuldade.FACIL, 3));
        disciplinas.add(new Disciplina("Gerenciamento de Dados Web", "TCN.0375", "72h", Disciplina.Dificuldade.DIFICIL, 3));
        disciplinas.add(new Disciplina("Introdução a Conectividade", "TCN.0129", "72h", Disciplina.Dificuldade.MEDIO, 3));
        disciplinas.add(new Disciplina("Programação para Banco de Dados", "TCN.0138", "72h", Disciplina.Dificuldade.MEDIO, 3));
        disciplinas.add(new Disciplina("Programação para Web Designers", "TCN.0260", "36h", Disciplina.Dificuldade.FACIL, 3));
        disciplinas.add(new Disciplina("Programação para Web I", "TCN.0695", "72h", Disciplina.Dificuldade.DIFICIL, 3));

        // Período 4
        disciplinas.add(new Disciplina("Programação para Web II", "TCN.0472", "72h", Disciplina.Dificuldade.DIFICIL, 4));
        disciplinas.add(new Disciplina("Projeto de Interface Web", "TCN.0218", "36h", Disciplina.Dificuldade.MEDIO, 4));
        disciplinas.add(new Disciplina("Projeto de Sistemas", "TCN.0699", "36h", Disciplina.Dificuldade.MEDIO, 4));
        disciplinas.add(new Disciplina("Sistemas Distribuidos e SOA", "TCN.0684", "72h", Disciplina.Dificuldade.DIFICIL, 4));
        disciplinas.add(new Disciplina("Testes de Software", "TCN.0398", "36h", Disciplina.Dificuldade.DIFICIL, 4));

        // Período 5
        disciplinas.add(new Disciplina("Administração de Banco de Dados", "TCN.0152", "72", Disciplina.Dificuldade.DIFICIL, 5));
        disciplinas.add(new Disciplina("Infraestrutura Para Sistemas Web", "TCN.0489", "36h", Disciplina.Dificuldade.MEDIO, 5));
        disciplinas.add(new Disciplina("Metodologias de Desenvolvimento", "TCN.0515", "36h", Disciplina.Dificuldade.MEDIO, 5));
        disciplinas.add(new Disciplina("Novas Tecnologias em Banco de Dados", "TCN.0016", "72h", Disciplina.Dificuldade.FACIL, 5));
        disciplinas.add(new Disciplina("Programação para Dispositivos Móveis I", "TCN.0238", "72h", Disciplina.Dificuldade.DIFICIL, 5));
        disciplinas.add(new Disciplina("Segurança de Sistemas", "TCN.0653", "36h", Disciplina.Dificuldade.DIFICIL, 5));

        // Período 6
        disciplinas.add(new Disciplina("Gerência de Configuração", "TCN.0403", "72h", Disciplina.Dificuldade.MEDIO, 6));
        disciplinas.add(new Disciplina("Novas Tecnologias em Desenvolvimento para Web", "TCN.0236", "72h", Disciplina.Dificuldade.DIFICIL, 6));
        disciplinas.add(new Disciplina("Padrões de Projeto", "TCN.0062", "72h", Disciplina.Dificuldade.DIFICIL, 6));
        disciplinas.add(new Disciplina("Programação para Dispositivos Móveis II", "TCN.0013", "72h", Disciplina.Dificuldade.DIFICIL, 6));
    }


    public List<Disciplina> getDisciplinas(int periodo) {
        List<Disciplina> disciplinasDoPeriodo = new ArrayList<>();
        for (Disciplina disciplina : disciplinas) {
            if (disciplina.getPeriodo() == periodo) {
                disciplinasDoPeriodo.add(disciplina);
            }
        }
        return disciplinasDoPeriodo;
    }
}