package org.example.models;

import org.example.enums.TipoFatorEmissaoEnum;

public class FatorEmissao {
    private int id;
    private String nome;
    private TipoFatorEmissaoEnum tipo;
    private String combustivelOuEnergia;
    private Double valor;

    public FatorEmissao() {
    }

    public FatorEmissao(int id, String nome, TipoFatorEmissaoEnum tipo, String combustivelOuEnergia, Double valor) {
        this.id = id;
        this.nome = nome;
        this.tipo = tipo;
        this.combustivelOuEnergia = combustivelOuEnergia;
        this.valor = valor;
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

    public TipoFatorEmissaoEnum getTipo() {
        return tipo;
    }

    public void setTipo(TipoFatorEmissaoEnum tipo) {
        this.tipo = tipo;
    }

    public String getCombustivelOuEnergia() {
        return combustivelOuEnergia;
    }

    public void setCombustivelOuEnergia(String combustivelOuEnergia) {
        this.combustivelOuEnergia = combustivelOuEnergia;
    }

    public Double getValor() {
        return valor;
    }

    public void setValor(Double valor) {
        this.valor = valor;
    }

    @Override
    public String toString() {
        return "FatorEmissao{" +
                "id=" + id +
                ", nome='" + nome + '\'' +
                ", tipo=" + tipo +
                ", combustivelOuEnergia='" + combustivelOuEnergia + '\'' +
                ", valor=" + valor +
                '}';
    }
}
