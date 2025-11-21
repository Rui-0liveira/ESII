package org.example.models;

import java.util.List;

/**
 * Classe que representa uma cadeia de transporte (TC).
 */
public class TC {
    
    /**
     * Identificador único de uma cadeia de transporte.
     */
    private int id;

    /**
     * Nome da cadeia de transporte.
     */
    private String nome;

    /**
     * Descrição da cadeia de transporte.
     */
    private String descricao;

    /**
     * Elementos que compõem a cadeia de transporte.
     */
    private List<TCE> elementos;

    /**
     * Método construtor padrão da classe cadeia de transporte TC.
     */
    public TC() {
    }

    /**
     * Método construtor da classe cadeia de transporte TC.
     * @param id identificador único da cadeia de transporte
     * @param nome nome da cadeia de transporte
     * @param descricao descrição da cadeia de transporte
     */
    public TC(int id, String nome, String descricao) {
        this.id = id;
        this.nome = nome;
        this.descricao = descricao;
    }

    /**
     * @return identificador único do TC.
     */
    public int getId() {
        return id;
    }

    /**
     * @param id identificador a ser atribuído.
     */
    public void setId(int id) {
        this.id = id;
    }

    /**
     * @return nome amigável do tipo de cálculo.
     */
    public String getNome() {
        return nome;
    }

    /**
     * @param nome novo nome para exibição.
     */
    public void setNome(String nome) {
        this.nome = nome;
    }

    /**
     * @return descrição textual utilizada em relatórios.
     */
    public String getDescricao() {
        return descricao;
    }

    /**
     * @param descricao texto explicativo do TC.
     */
    public void setDescricao(String descricao) {
        this.descricao = descricao;
    }

    /**
     * @return lista de elementos TCE pertencentes ao tipo.
     */
    public List<TCE> getElementos() {
        return elementos;
    }

    /**
     * @param elementos conjunto de elementos a serem processados.
     */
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