package com.pedrohenrique.funcionarios.model;

import java.time.LocalDate;

public class Dependente {

    private Long id;
    private String nome;
    private LocalDate nascimento;

    public Dependente() {
    }

    public Dependente(String nome, LocalDate nascimento) {
        this.nome = nome;
        this.nascimento = nascimento;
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

    @Override
    public String toString() {
        return nome + " (" + nascimento + ")";
    }
}
