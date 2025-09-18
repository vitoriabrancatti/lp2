package br.com.fatec.lp2.academia.model;

import java.util.ArrayList;
import java.util.List;

public class Aluno extends Pessoa {
    private String matricula;
    private List<Treino> treinos;

    public Aluno(String nome, String cpf, int idade, String matricula) {
        super(nome, cpf, idade);
        this.matricula = matricula;
        this.treinos = new ArrayList<>();
    }

    // Getters e Setters
    public String getMatricula() {
        return matricula;
    }

    public void setMatricula(String matricula) {
        this.matricula = matricula;
    }

    public List<Treino> getTreinos() {
        return treinos;
    }

    // Métodos auxiliares para gerenciar o relacionamento 1..N
    public void adicionarTreino(Treino treino) {
        if(treino != null) {
            treinos.add(treino);
            treino.setAluno(this); // mantém a referência do outro lado
        }
    }

    public void removerTreino(Treino treino) {
        if(treino != null) {
            treinos.remove(treino);
            treino.setAluno(null);
        }
    }
}
