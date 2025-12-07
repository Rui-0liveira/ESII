package org.example.models;

import java.util.List;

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
    public HO(String id, String nome, Double consumoEnergia, Double fatorProdutividade) {
        super(id, nome);
        this.consumoEnergia = consumoEnergia;
        this.fatorProdutividade = fatorProdutividade;
    }

    /**
     * @return consumo de energia registrado para o HO.
     */
    public Double getConsumoEnergia() {
        return consumoEnergia;
    }

    /**
     * @param consumoEnergia novo consumo energético.
     */
    public void setConsumoEnergia(Double consumoEnergia) {
        this.consumoEnergia = consumoEnergia;
    }

    /**
     * @return fator de produtividade utilizado em ajustes de cálculo.
     */
    public Double getFatorProdutividade() {
        return fatorProdutividade;
    }

    /**
     * @param fatorProdutividade valor de produtividade aplicado aos resultados.
     */
    public void setFatorProdutividade(Double fatorProdutividade) {
        this.fatorProdutividade = fatorProdutividade;
    }

    /**
     * @return fator de emissão selecionado para o HO.
     */
    @Override
    public FatorEmissao getFatorEmissao() {
        return fatorEmissao;
    }

    /**
     * @param fatorEmissao fator de emissão associado ao consumo energético.
     */
    @Override
    public void setFatorEmissao(FatorEmissao fatorEmissao) {
        this.fatorEmissao = fatorEmissao;
    }

    @Override
    public boolean isValido() {
        return nome != null && !nome.isEmpty();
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
