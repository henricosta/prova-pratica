package com.pedrohenrique.funcionarios.service;

import com.pedrohenrique.funcionarios.db.Database;
import com.pedrohenrique.funcionarios.model.Dependente;
import com.pedrohenrique.funcionarios.model.Funcionario;
import com.pedrohenrique.funcionarios.model.Setor;

import java.util.*;

public class FuncionarioService {

    private final Database db = Database.getInstance();

    public void inserir(Funcionario f) {
        if (f.getNome() == null || f.getNome().isBlank()) {
            throw new IllegalArgumentException("Nome do funcionário é obrigatório");
        }
        if (f.getMatricula() == null || f.getMatricula().isBlank()) {
            throw new IllegalArgumentException("Matrícula do funcionário é obrigatória");
        }
        if (f.getSetor() == null || f.getSetor().getCodigo() == null || f.getSetor().getCodigo().isBlank()) {
            throw new IllegalArgumentException("Setor é obrigatório");
        }

        Setor setorDoBanco = db.findSetorByCodigo(f.getSetor().getCodigo())
                .orElseThrow(() -> new IllegalArgumentException("Setor '" + f.getSetor().getCodigo() + "' não encontrado"));

        f.setSetor(setorDoBanco);
        db.insertFuncionario(f);
    }

    public void atualizar(Funcionario f) {
        if (f.getId() == null) {
            throw new IllegalArgumentException("ID é obrigatório para atualizar");
        }

        Funcionario existente = db.findFuncionarioById(f.getId())
                .orElseThrow(() -> new IllegalArgumentException("Funcionário com ID " + f.getId() + " não encontrado"));

        if (f.getNome() != null && !f.getNome().isBlank()) {
            existente.setNome(f.getNome());
        }
        if (f.getNascimento() != null) {
            existente.setNascimento(f.getNascimento());
        }
        if (f.getMatricula() != null && !f.getMatricula().isBlank()) {
            existente.setMatricula(f.getMatricula());
        }
        if (f.getSetor() != null && f.getSetor().getCodigo() != null && !f.getSetor().getCodigo().isBlank()) {
            Setor setorDoBanco = db.findSetorByCodigo(f.getSetor().getCodigo())
                    .orElseThrow(() -> new IllegalArgumentException("Setor '" + f.getSetor().getCodigo() + "' não encontrado"));
            existente.setSetor(setorDoBanco);
        }
        db.updateFuncionario(existente);
    }

    public void deletar(Long id) {
        if (id == null) {
            throw new IllegalArgumentException("ID é obrigatório para deletar");
        }
        db.deleteFuncionario(id);
    }

    public List<Funcionario> listarTodos() {
        return db.getFuncionarios();
    }

    public void adicionarDependente(Long funcionarioId, Dependente d) {
        if (d.getNome() == null || d.getNome().isBlank()) {
            throw new IllegalArgumentException("Nome do dependente é obrigatório");
        }

        Funcionario f = db.findFuncionarioById(funcionarioId)
                .orElseThrow(() -> new IllegalArgumentException("Funcionário com ID " + funcionarioId + " não encontrado"));

        d.setId(db.proximoId());
        f.adicionarDependente(d);
    }

    public void removerDependente(Long funcionarioId, Long dependenteId) {
        Funcionario f = db.findFuncionarioById(funcionarioId)
                .orElseThrow(() -> new IllegalArgumentException("Funcionário com ID " + funcionarioId + " não encontrado"));

        f.removerDependente(dependenteId);
    }

    public Map<Setor, List<Funcionario>> listarFuncionariosPorSetor() {
        List<Funcionario> todos = db.getFuncionarios();

        Map<Setor, List<Funcionario>> agrupado = new LinkedHashMap<>();
        for (Funcionario f : todos) {
            agrupado.computeIfAbsent(f.getSetor(), k -> new ArrayList<>()).add(f);
        }

        for (List<Funcionario> lista : agrupado.values()) {
            lista.sort(Comparator.comparing(Funcionario::getNome));
        }

        return agrupado;
    }

}
