package com.pedrohenrique.funcionarios;

import com.pedrohenrique.funcionarios.util.MassaDadosUtil;
import com.pedrohenrique.funcionarios.model.Dependente;
import com.pedrohenrique.funcionarios.model.Funcionario;
import com.pedrohenrique.funcionarios.model.Setor;
import com.pedrohenrique.funcionarios.service.FuncionarioService;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.*;

public class Main {

    private static final DateTimeFormatter DATE_FMT = DateTimeFormatter.ofPattern("dd/MM/yyyy");

    public static void main(String[] args) {

        MassaDadosUtil.gerarMassaDados(12);

        FuncionarioService service = new FuncionarioService();

        System.out.println(">>> Inserindo novo funcionário...");
        Setor setorTI = new Setor();
        setorTI.setCodigo("TI-001");
        Funcionario novo = new Funcionario("Roberto Almeida",
                LocalDate.of(1985, 7, 20), "MAT-2000", setorTI);
        service.inserir(novo);
        System.out.println("Funcionário inserido: " + novo);

        System.out.println("\n>>> Atualizando nome do funcionário...");
        Funcionario atualizar = new Funcionario();
        atualizar.setId(novo.getId());
        atualizar.setNome("Roberto Almeida Junior");
        service.atualizar(atualizar);
        System.out.println("Nome atualizado com sucesso!");

        System.out.println("\n>>> Adicionando dependente...");
        Dependente dep = new Dependente("Clara Almeida", LocalDate.of(2015, 3, 10));
        service.adicionarDependente(novo.getId(), dep);
        System.out.println("Dependente adicionado: " + dep.getNome());

        Map<Setor, List<Funcionario>> agrupado = service.listarFuncionariosPorSetor();

        List<Setor> setoresOrdenados = new ArrayList<>(agrupado.keySet());
        setoresOrdenados.sort(Comparator.comparing(Setor::getDescricao));

        System.out.println();

        for (Setor setor : setoresOrdenados) {
            List<Funcionario> funcionarios = agrupado.get(setor);
            System.out.println(" SETOR: " + setor.getDescricao() + " (Código: " + setor.getCodigo()
                    + ") - Total: " + funcionarios.size() + " funcionário(s)");
            System.out.println(" " + "-".repeat(50));

            for (Funcionario f : funcionarios) {
                String nasc = f.getNascimento() != null ? f.getNascimento().format(DATE_FMT) : "N/I";
                System.out.println("   > " + f.getNome() + " | Matrícula: " + f.getMatricula()
                        + " | Nasc: " + nasc);
                List<Dependente> deps = f.getDependentes();
                if (deps.isEmpty()) {
                    System.out.println("       Dependentes: (nenhum)");
                } else {
                    System.out.println("       Dependentes:");
                    for (Dependente d : deps) {
                        String dnasc = d.getNascimento() != null ? d.getNascimento().format(DATE_FMT) : "N/I";
                        System.out.println("         - " + d.getNome() + " (" + dnasc + ")");
                    }
                }
            }
            System.out.println();
        }
    }

}
