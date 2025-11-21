package org.example.models;

/**
 * Classe representativa de uma opeação de um hub
 */
public class HO extends TCE {
    
    /**
     *  Consumo de energia do hub
     */
    private Double consumoEnergia;

    /**
     *  Fator de produtividade do hub
     */
    private Double fatorProdutividade;

    /**
     *  Fator de emissão do hub
     */
    private FatorEmissao fatorEmissao;

    /**
     *  Método construtor da classe operação de um hub
     */
    public HO() {
    }

    /**
     *  Método construtor da classe operação de um hub
     * @param id identificador único do hub
     * @param nome nome do hub
     * @param consumoEnergia consumo de energia durante a operação do hub
     * @param fatorProdutividade fator de produtividade do hub
     */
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
