package org.example.models;

import java.util.List;

public class TC {
    private int id;
    private String nome;
    private String descricao;
    private List<TCE> elementos;

    public TC() {
    }

    public TC(int id, String nome, String descricao) {
        this.id = id;
        this.nome = nome;
        this.descricao = descricao;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public String getDescricao() {
        return descricao;
    }

    public void setDescricao(String descricao) {
        this.descricao = descricao;
    }

    public List<TCE> getElementos() {
        return elementos;
    }

    public void setElementos(List<TCE> elementos) {
        this.elementos = elementos;
    }

    @Override
    public String toString() {
        return "TC{" +
                "id=" + id +
                ", nome='" + nome + '\'' +
                ", descricao='" + descricao + '\'' +
                ", elementos=" + elementos +
                '}';
    }
}