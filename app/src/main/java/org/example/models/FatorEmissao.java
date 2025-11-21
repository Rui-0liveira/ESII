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
     * Nome do fator de emissão
     */
    private String nome;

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
        this.nome = nome;
        this.tipo = tipo;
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
                ", valor=" + valor +
                '}';
    }
}
