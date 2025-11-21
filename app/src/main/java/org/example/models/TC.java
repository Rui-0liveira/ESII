package org.example.models;

import java.util.List;

/**
 * Representa um tipo de cálculo (TC) agrupando elementos TCE relacionados.
 */
public class TC {
    private int id;
    private String nome;
    private String descricao;
    private List<TCE> elementos;

    /**
     * Construtor padrão para frameworks.
     */
    public TC() {
    }

    /**
     * Instancia um TC identificável.
     *
     * @param id identificador interno
     * @param nome título do tipo de cálculo
     * @param descricao detalhes adicionais exibidos ao usuário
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