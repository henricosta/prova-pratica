package com.pedrohenrique.funcionarios.model;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

public class Funcionario {

    private Long id;
    private String nome;
    private LocalDate nascimento;
    private String matricula;
    private Setor setor;
    private List<Dependente> dependentes;

    public Funcionario() {
        this.dependentes = new ArrayList<>();
    }

    public Funcionario(String nome, LocalDate nascimento, String matricula, Setor setor) {
        this.nome = nome;
        this.nascimento = nascimento;
        this.matricula = matricula;
        this.setor = setor;
        this.dependentes = new ArrayList<>();
    }

    public Funcionario(Long id, String nome, LocalDate nascimento, String matricula, Setor setor, List<Dependente> dependentes) {
        this.id = id;
        this.nome = nome;
        this.nascimento = nascimento;
        this.matricula = matricula;
        this.setor = setor;
        this.dependentes = dependentes;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public LocalDate getNascimento() {
        return nascimento;
    }

    public void setNascimento(LocalDate nascimento) {
        this.nascimento = nascimento;
    }

    public String getMatricula() {
        return matricula;
    }

    public void setMatricula(String matricula) {
        this.matricula = matricula;
    }

    public Setor getSetor() {
        return setor;
    }

    public void setSetor(Setor setor) {
        this.setor = setor;
    }

    public List<Dependente> getDependentes() {
        return dependentes;
    }

    public void adicionarDependente(Dependente d) {
        this.dependentes.add(d);
    }

    public void removerDependente(Long dependenteId) {
        this.dependentes.removeIf(dep -> dep.getId().equals(dependenteId));
    }

    @Override
    public String toString() {
        return nome + " | Matrícula: " + matricula + " | Nasc: " + nascimento;
    }
}
