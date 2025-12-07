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
    private static int nextId = 1;

    /**
     * Tipo do fator de emissão
     */
    private TipoFatorEmissaoEnum tipo;

    /**
     * Valor do fator de emissão
     */
    private Double valor;
    
    /**
     * Nome descritivo do fator (quando disponível)
     */
    private String nome;

    /**
     * Identificador do combustível ou energia associado (texto)
     */
    private String combustivelOuEnergia;

    /**
     * Método contrutor da classe FatorEmissão
     */
    public FatorEmissao() {
        this.id = nextId++;
    }

    /**
     * Método contrutor da classe FatorEmissão
     * @param id idetificador do fator de emissão
     * @param tipo tipo de fator de emissão
     * @param valor valor do fator de emissão
     */
    public FatorEmissao(TipoFatorEmissaoEnum tipo, Double valor) {
        this.id = nextId++;
        this.tipo = tipo;
        this.valor = valor;
    }

    /**
     * Construtor que preserva nome e combustível/energia (usado pelo Parser)
     */
    public FatorEmissao(String nome, TipoFatorEmissaoEnum tipo, String combustivelOuEnergia, Double valor) {
        this.id = nextId++;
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

    // O id é gerado automaticamente, não deve ser alterado externamente
    // public void setId(int id) { this.id = id; }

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

    public String getNome() {
        return nome;
    }

    public String getCombustivelOuEnergia() {
        return combustivelOuEnergia;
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
