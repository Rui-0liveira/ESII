package org.example.models;

import org.example.enums.TipoFatorEmissaoEnum;

/**
 * Representa um fator de emissão disponível no inventário da calculadora.
 */
public class FatorEmissao {
    private int id;
    private String nome;
    private TipoFatorEmissaoEnum tipo;
    private String combustivelOuEnergia;
    private Double valor;

    /**
     * Construtor padrão necessário para mecanismos de serialização/deserialização.
     */
    public FatorEmissao() {
    }

    /**
     * Cria um fator de emissão totalmente definido.
     *
     * @param id identificador interno
     * @param nome rótulo apresentado para o usuário
     * @param tipo categoria do fator (TO, HO, etc.)
     * @param combustivelOuEnergia descrição do insumo ao qual o fator pertence
     * @param valor valor numérico do fator em kgCO2e/unidade
     */
    public FatorEmissao(int id, String nome, TipoFatorEmissaoEnum tipo, String combustivelOuEnergia, Double valor) {
        this.id = id;
        this.nome = nome;
        this.tipo = tipo;
        this.combustivelOuEnergia = combustivelOuEnergia;
        this.valor = valor;
    }

    /**
     * @return identificador interno do fator.
     */
    public int getId() {
        return id;
    }

    /**
     * @param id novo identificador interno.
     */
    public void setId(int id) {
        this.id = id;
    }

    /**
     * @return nome amigável configurado para o fator.
     */
    public String getNome() {
        return nome;
    }

    /**
     * @param nome novo nome descritivo do fator.
     */
    public void setNome(String nome) {
        this.nome = nome;
    }

    /**
     * @return tipo de fator de emissão utilizado nos cálculos.
     */
    public TipoFatorEmissaoEnum getTipo() {
        return tipo;
    }

    /**
     * @param tipo tipo associado ao fator para validações de negócio.
     */
    public void setTipo(TipoFatorEmissaoEnum tipo) {
        this.tipo = tipo;
    }

    /**
     * @return descrição do combustível ou energia analisado.
     */
    public String getCombustivelOuEnergia() {
        return combustivelOuEnergia;
    }

    /**
     * @param combustivelOuEnergia texto que identifica o combustível ou fonte energética.
     */
    public void setCombustivelOuEnergia(String combustivelOuEnergia) {
        this.combustivelOuEnergia = combustivelOuEnergia;
    }

    /**
     * @return valor do fator de emissão em kgCO2e por unidade.
     */
    public Double getValor() {
        return valor;
    }

    /**
     * @param valor valor numérico do fator.
     */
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
