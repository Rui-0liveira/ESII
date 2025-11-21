package org.example.models;

public class HO extends TCE {
    private Double consumoEnergia;
    private Double fatorProdutividade;
    private FatorEmissao fatorEmissao;

    public HO() {
    }

    public HO(int id, String nome, Double consumoEnergia, Double fatorProdutividade) {
        super(id, nome);
        this.consumoEnergia = consumoEnergia;
        this.fatorProdutividade = fatorProdutividade;
    }

    public Double getConsumoEnergia() {
        return consumoEnergia;
    }

    public void setConsumoEnergia(Double consumoEnergia) {
        this.consumoEnergia = consumoEnergia;
    }

    public Double getFatorProdutividade() {
        return fatorProdutividade;
    }

    public void setFatorProdutividade(Double fatorProdutividade) {
        this.fatorProdutividade = fatorProdutividade;
    }

    public FatorEmissao getFatorEmissao() {
        return fatorEmissao;
    }

    public void setFatorEmissao(FatorEmissao fatorEmissao) {
        this.fatorEmissao = fatorEmissao;
    }

    @Override
    public String toString() {
        return "HO{" +
                "id=" + id +
                ", nome='" + nome + '\'' +
                ", consumoEnergia=" + consumoEnergia +
                ", fatorProdutividade=" + fatorProdutividade +
                ", fatorEmissao=" + fatorEmissao +
                '}';
    }
}
