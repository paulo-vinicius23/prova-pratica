package br.com.gestaofuncionarios.factory;

import br.com.gestaofuncionarios.model.Dependente;
import br.com.gestaofuncionarios.model.Funcionario;
import br.com.gestaofuncionarios.model.Setor;

import java.time.LocalDate;
import java.util.List;

public final class MassaDeDadosFactory {

    private MassaDeDadosFactory() {
    }

    public static List<Funcionario> criarFuncionarios() {
        Setor ti = new Setor(10, "TI");
        Setor rh = new Setor(20, "RH");
        Setor financeiro = new Setor(30, "Financeiro");

        return List.of(
                new Funcionario("Bruno Lima", LocalDate.of(1985, 9, 5), "1002", ti, List.of()),
                new Funcionario("Ana Souza", LocalDate.of(1990, 3, 12), "1001", ti, List.of(
                        new Dependente("Lucas Souza", LocalDate.of(2015, 7, 4)),
                        new Dependente("Maria Souza", LocalDate.of(2018, 11, 21))
                )),
                new Funcionario("Carlos Mendes", LocalDate.of(1992, 1, 20), "1003", ti, List.of(
                        new Dependente("Pedro Mendes", LocalDate.of(2016, 2, 10)),
                        new Dependente("Julia Mendes", LocalDate.of(2018, 5, 15)),
                        new Dependente("Rafael Mendes", LocalDate.of(2020, 9, 30))
                )),

                new Funcionario("Fernanda Alves", LocalDate.of(1988, 7, 18), "2002", rh, List.of()),
                new Funcionario("Daniela Rocha", LocalDate.of(1991, 11, 25), "2001", rh, List.of(
                        new Dependente("Gabriel Rocha", LocalDate.of(2019, 12, 12))
                )),
                new Funcionario("Eduardo Nunes", LocalDate.of(1983, 4, 3), "2003", rh, List.of()),

                new Funcionario("Rafael Torres", LocalDate.of(1987, 8, 14), "3003", financeiro, List.of()),
                new Funcionario("Otavio Barros", LocalDate.of(1995, 2, 22), "3001", financeiro, List.of()),
                new Funcionario("Patricia Gomes", LocalDate.of(1990, 6, 9), "3002", financeiro, List.of(
                        new Dependente("Beatriz Gomes", LocalDate.of(2021, 3, 17))
                ))
        );
    }
}
