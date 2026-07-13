package com.pedrohenrique.funcionarios.util;

import com.pedrohenrique.funcionarios.db.Database;
import com.pedrohenrique.funcionarios.model.Dependente;
import com.pedrohenrique.funcionarios.model.Funcionario;
import com.pedrohenrique.funcionarios.model.Setor;

import java.time.LocalDate;
import java.util.*;

public class MassaDadosUtil {

    private static final List<String> NOMES = Arrays.asList(
        "Ana", "Beatriz", "Carla", "Daniela", "Eduarda", "Fernanda", "Gabriela",
        "Helena", "Isabela", "Juliana", "Amanda", "Bianca", "Carolina", "Denise",
        "Carlos", "Diego", "Eduardo", "Felipe", "Gabriel", "Henrique", "Igor",
        "João", "Lucas", "Marcos", "Nelson", "Otávio", "Pedro", "Rafael",
        "Bruno", "Leonardo", "Ricardo", "André", "Mateus", "Gustavo", "Thiago"
    );

    private static final List<String> SOBRENOMES = Arrays.asList(
        "Silva", "Souza", "Costa", "Lima", "Alves", "Pereira", "Oliveira",
        "Santos", "Ribeiro", "Martins", "Ferreira", "Rodrigues", "Gomes", "Rocha",
        "Barbosa", "Araújo", "Nunes", "Correia", "Melo", "Dias", "Campos", "Pinto"
    );

    private static final Map<String, String> SETORES = new HashMap<>();

    static {
        SETORES.put("TI", "TI-001");
        SETORES.put("RH", "RH-001");
        SETORES.put("Financeiro", "FIN-001");
        SETORES.put("Marketing", "MKT-001");
        SETORES.put("Vendas", "VEN-001");
        SETORES.put("Jurídico", "JUR-001");
        SETORES.put("Operações", "OPE-001");
        SETORES.put("Qualidade", "QLD-001");
        SETORES.put("Suporte", "SUP-001");
        SETORES.put("Logística", "LOG-001");
        SETORES.put("Administrativo", "ADM-001");
        SETORES.put("Compras", "CMP-001");
        SETORES.put("Projetos", "PRJ-001");
        SETORES.put("Segurança", "SEG-001");
        SETORES.put("Comunicação", "COM-001");
    }

    private static final Random random = new Random();

    public static void gerarMassaDados(int quantidadeFuncionarios) {
        Database db = Database.getInstance();

        for (Map.Entry<String, String> entry : SETORES.entrySet()) {
            Setor s = new Setor(entry.getValue(), entry.getKey());
            db.insertSetor(s);
        }

        List<Setor> setores = db.getSetores();

        for (int i = 0; i < quantidadeFuncionarios; i++) {
            String nome = nomeAleatorio();
            LocalDate nascimento = dataAleatoria(1960, 2005);
            String matricula = "MAT-" + (1000 + i);
            Setor setor = setores.get(random.nextInt(setores.size()));

            Funcionario f = new Funcionario(nome, nascimento, matricula, setor);
            db.insertFuncionario(f);

            int qtdDependentes = random.nextInt(4);
            for (int j = 0; j < qtdDependentes; j++) {
                Dependente d = new Dependente(
                    nomeAleatorio(),
                    dataAleatoria(1990, 2025)
                );
                f.adicionarDependente(d);
            }
        }
    }

    private static String nomeAleatorio() {
        String nome = NOMES.get(random.nextInt(NOMES.size()));
        String sobrenome = SOBRENOMES.get(random.nextInt(SOBRENOMES.size()));
        return nome + " " + sobrenome;
    }

    private static LocalDate dataAleatoria(int anoInicio, int anoFim) {
        int ano = anoInicio + random.nextInt(anoFim - anoInicio + 1);
        int mes = 1 + random.nextInt(12);
        int dia = 1 + random.nextInt(28);
        return LocalDate.of(ano, mes, dia);
    }

}
