package org.example.models;

/**
 * Representa um inventário do tipo HO (hospitalidade/organização) com consumo energético.
 */
public class HO extends TCE {
    private Double consumoEnergia;
    private Double fatorProdutividade;
    private FatorEmissao fatorEmissao;

    /**
     * Construtor padrão exigido por frameworks de mapeamento.
     */
    public HO() {
    }

    /**
     * Cria uma instância de HO com dados mínimos para cálculo.
     *
     * @param id identificador interno
     * @param nome descrição amigável
     * @param consumoEnergia consumo energético total
     * @param fatorProdutividade fator de produtividade associado
     */
    public HO(int id, String nome, Double consumoEnergia, Double fatorProdutividade) {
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
    public FatorEmissao getFatorEmissao() {
        return fatorEmissao;
    }

    /**
     * @param fatorEmissao fator de emissão associado ao consumo energético.
     */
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
