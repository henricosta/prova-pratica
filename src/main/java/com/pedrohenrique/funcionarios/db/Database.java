package com.pedrohenrique.funcionarios.db;

import com.pedrohenrique.funcionarios.model.Funcionario;
import com.pedrohenrique.funcionarios.model.Setor;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

public class Database {

    private static Database instance;

    private final List<Setor> setores;
    private final List<Funcionario> funcionarios;
    private long proximoId;

    private Database() {
        this.setores = new ArrayList<>();
        this.funcionarios = new ArrayList<>();
        this.proximoId = 1;
    }

    public static Database getInstance() {
        if (instance == null) {
            instance = new Database();
        }
        return instance;
    }

    public List<Setor> getSetores() {
        return setores;
    }

    public List<Funcionario> getFuncionarios() {
        return funcionarios;
    }

    public long proximoId() {
        return proximoId++;
    }

    public void insertSetor(Setor s) {
        s.setId(proximoId());
        setores.add(s);
    }

    public void updateSetor(Setor s) {
        for (int i = 0; i < setores.size(); i++) {
            if (setores.get(i).getId().equals(s.getId())) {
                setores.set(i, s);
                return;
            }
        }
    }

    public Optional<Setor> findSetorById(Long id) {
        return setores.stream()
                .filter(s -> s.getId().equals(id))
                .findFirst();
    }

    public Optional<Setor> findSetorByCodigo(String codigo) {
        return setores.stream()
                .filter(s -> s.getCodigo().equals(codigo))
                .findFirst();
    }

    public void insertFuncionario(Funcionario f) {
        f.setId(proximoId());
        funcionarios.add(f);
    }

    public void updateFuncionario(Funcionario f) {
        for (int i = 0; i < funcionarios.size(); i++) {
            if (funcionarios.get(i).getId().equals(f.getId())) {
                funcionarios.set(i, f);
                return;
            }
        }
    }

    public void deleteFuncionario(Long id) {
        funcionarios.removeIf(f -> f.getId().equals(id));
    }

    public Optional<Funcionario> findFuncionarioById(Long id) {
        return funcionarios.stream()
                .filter(f -> f.getId().equals(id))
                .findFirst();
    }

}
