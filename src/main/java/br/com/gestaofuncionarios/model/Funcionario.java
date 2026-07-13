package br.com.gestaofuncionarios.model;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public final class Funcionario {

    private final String nome;
    private final LocalDate nascimento;
    private final String matricula;
    private final Setor setor;
    private final List<Dependente> dependentes;

    public Funcionario(String nome, LocalDate nascimento, String matricula, Setor setor, List<Dependente> dependentes) {
        this.nome = nome;
        this.nascimento = nascimento;
        this.matricula = matricula;
        this.setor = setor;
        this.dependentes = dependentes == null ? new ArrayList<>() : new ArrayList<>(dependentes);
    }

    public String getNome() {
        return nome;
    }

    public LocalDate getNascimento() {
        return nascimento;
    }

    public String getMatricula() {
        return matricula;
    }

    public Setor getSetor() {
        return setor;
    }

    public List<Dependente> getDependentes() {
        return Collections.unmodifiableList(dependentes);
    }

    @Override
    public String toString() {
        return nome + " (" + matricula + ")";
    }
}
