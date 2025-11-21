package org.example.models;

/**
 * Classe base para todos os Tipos de Cálculo Elementares (TCE).
 */
public abstract class TCE {
    protected int id;
    protected String nome;

    /**
     * Construtor padrão necessário para bibliotecas de reflexão.
     */
    public TCE() {
    }

    /**
     * Constrói um TCE com identificador e nome definidos.
     *
     * @param id identificador único
     * @param nome descrição amigável
     */
    public TCE(int id, String nome) {
        this.id = id;
        this.nome = nome;
    }

    /**
     * @return identificador único do TCE.
     */
    public int getId() {
        return id;
    }

    /**
     * @param id novo identificador do TCE.
     */
    public void setId(int id) {
        this.id = id;
    }

    /**
     * @return nome descritivo do elemento.
     */
    public String getNome() {
        return nome;
    }

    /**
     * @param nome descrição amigável que será exibida.
     */
    public void setNome(String nome) {
        this.nome = nome;
    }

    @Override
    public String toString() {
        return "TCE{" +
                "id=" + id +
                ", nome='" + nome + '\'' +
                '}';
    }
}
