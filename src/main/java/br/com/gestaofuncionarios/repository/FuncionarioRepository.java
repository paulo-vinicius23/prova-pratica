package br.com.gestaofuncionarios.repository;

import br.com.gestaofuncionarios.model.Funcionario;

import java.util.List;

public interface FuncionarioRepository {

    List<Funcionario> findAll();
}
