package org.example.models;

import org.example.enums.TipoFatorEmissaoEnum;

/**
 * Classe fator emissão, esta classe destina-se a determinar o quão poluente é um determinado combustível ou energia num contexto de uma atividade
 */
public class FatorEmissao {

    /**
     * Identificador único de um fator de emissão
     */
    private int id;

    /**
     * Tipo do fator de emissão
     */
    private TipoFatorEmissaoEnum tipo;

    /**
     * Valor do fator de emissão
     */
    private Double valor;

    /**
     * Método contrutor da classe FatorEmissão
     */
    public FatorEmissao() {
    }

    /**
     * Método contrutor da classe FatorEmissão
     * @param id idetificador do fator de emissão
     * @param nome nome do fator de emissão
     * @param tipo tipo de fator de emissão
     * @param valor valor do fator de emissão
     */
    public FatorEmissao(int id, String nome, TipoFatorEmissaoEnum tipo, Double valor) {
        this.id = id;
        this.tipo = tipo;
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

    public TipoFatorEmissaoEnum getTipo() {
        return tipo;
    }

    /**
     * @param tipo tipo associado ao fator para validações de negócio.
     */
    public void setTipo(TipoFatorEmissaoEnum tipo) {
        this.tipo = tipo;
    }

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
                ", tipo=" + tipo +
                ", valor=" + valor +
                '}';
    }
}
