package br.com.gestaofuncionarios.service;

import br.com.gestaofuncionarios.model.Funcionario;
import br.com.gestaofuncionarios.model.Setor;
import br.com.gestaofuncionarios.repository.FuncionarioRepository;

import java.util.Comparator;
import java.util.List;
import java.util.Map;
import java.util.TreeMap;
import java.util.stream.Collectors;

public class FuncionarioService {

    private final FuncionarioRepository repository;

    public FuncionarioService(FuncionarioRepository repository) {
        this.repository = repository;
    }

    public Map<Setor, List<Funcionario>> agruparPorSetorOrdenadoPorNome() {
        return repository.findAll().stream()
                .collect(Collectors.groupingBy(
                        Funcionario::getSetor,
                        () -> new TreeMap<>(Comparator.comparingInt(Setor::getCodigo)),
                        Collectors.collectingAndThen(
                                Collectors.toList(),
                                lista -> lista.stream()
                                        .sorted(Comparator.comparing(Funcionario::getNome))
                                        .collect(Collectors.toList())
                        )
                ));
    }
}
