package br.com.gestaofuncionarios;

import br.com.gestaofuncionarios.model.Funcionario;
import br.com.gestaofuncionarios.model.Setor;
import br.com.gestaofuncionarios.repository.FuncionarioRepository;
import br.com.gestaofuncionarios.repository.InMemoryFuncionarioRepository;
import br.com.gestaofuncionarios.service.FuncionarioService;
import br.com.gestaofuncionarios.view.RelatorioFuncionariosPrinter;

import java.io.PrintStream;
import java.nio.charset.StandardCharsets;
import java.util.List;
import java.util.Map;

public final class Main {

    private Main() {
    }

    public static void main(String[] args) {
        System.setOut(new PrintStream(System.out, true, StandardCharsets.UTF_8));

        FuncionarioRepository repository = InMemoryFuncionarioRepository.getInstance();
        FuncionarioService service = new FuncionarioService(repository);
        RelatorioFuncionariosPrinter printer = new RelatorioFuncionariosPrinter();

        Map<Setor, List<Funcionario>> funcionariosPorSetor = service.agruparPorSetorOrdenadoPorNome();

        printer.imprimir(funcionariosPorSetor);
    }
}
