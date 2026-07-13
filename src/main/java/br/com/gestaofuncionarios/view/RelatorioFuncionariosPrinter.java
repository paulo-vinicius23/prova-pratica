package br.com.gestaofuncionarios.view;

import br.com.gestaofuncionarios.model.Dependente;
import br.com.gestaofuncionarios.model.Funcionario;
import br.com.gestaofuncionarios.model.Setor;

import java.time.format.DateTimeFormatter;
import java.util.List;
import java.util.Map;

public class RelatorioFuncionariosPrinter {

    private static final DateTimeFormatter FORMATO_DATA = DateTimeFormatter.ofPattern("dd/MM/yyyy");
    private static final String LINHA_DUPLA = "=================================================";
    private static final String LINHA_SIMPLES = "-------------------------------------------------";

    public void imprimir(Map<Setor, List<Funcionario>> funcionariosPorSetor) {
        int totalGeral = 0;

        for (Map.Entry<Setor, List<Funcionario>> entrada : funcionariosPorSetor.entrySet()) {
            Setor setor = entrada.getKey();
            List<Funcionario> funcionarios = entrada.getValue();

            System.out.println(LINHA_DUPLA);
            System.out.println("SETOR: " + setor);
            System.out.println(LINHA_DUPLA);

            for (Funcionario funcionario : funcionarios) {
                imprimirFuncionario(funcionario);
            }

            System.out.println(LINHA_SIMPLES);
            System.out.println("Total de funcionários no setor: " + funcionarios.size());
            System.out.println();

            totalGeral += funcionarios.size();
        }

        System.out.println(LINHA_DUPLA);
        System.out.println("TOTAL GERAL DE FUNCIONÁRIOS: " + totalGeral);
        System.out.println(LINHA_DUPLA);
    }

    private void imprimirFuncionario(Funcionario funcionario) {
        System.out.println("  " + funcionario.getNome()
                + " | Matrícula: " + funcionario.getMatricula()
                + " | Nasc.: " + funcionario.getNascimento().format(FORMATO_DATA));

        List<Dependente> dependentes = funcionario.getDependentes();
        if (dependentes.isEmpty()) {
            System.out.println("    Dependentes: nenhum");
        } else {
            System.out.println("    Dependentes:");
            for (Dependente dependente : dependentes) {
                System.out.println("      - " + dependente.getNome()
                        + " (" + dependente.getNascimento().format(FORMATO_DATA) + ")");
            }
        }
    }
}
