package br.com.gestaofuncionarios.model;

import java.time.LocalDate;

public final class Dependente {

    private final String nome;
    private final LocalDate nascimento;

    public Dependente(String nome, LocalDate nascimento) {
        this.nome = nome;
        this.nascimento = nascimento;
    }

    public String getNome() {
        return nome;
    }

    public LocalDate getNascimento() {
        return nascimento;
    }

    @Override
    public String toString() {
        return nome;
    }
}
