package br.com.gestaofuncionarios.repository;

import br.com.gestaofuncionarios.factory.MassaDeDadosFactory;
import br.com.gestaofuncionarios.model.Funcionario;

import java.util.ArrayList;
import java.util.List;

public final class InMemoryFuncionarioRepository implements FuncionarioRepository {

    private final List<Funcionario> funcionarios;

    private InMemoryFuncionarioRepository() {
        this.funcionarios = MassaDeDadosFactory.criarFuncionarios();
    }

    private static final class Holder {
        private static final InMemoryFuncionarioRepository INSTANCE = new InMemoryFuncionarioRepository();
    }

    public static InMemoryFuncionarioRepository getInstance() {
        return Holder.INSTANCE;
    }

    @Override
    public List<Funcionario> findAll() {
        return new ArrayList<>(funcionarios);
    }
}
