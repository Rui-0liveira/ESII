package org.example.models;

/**
 * Classe abstrata que representa elementos de uma cadeia de transporte.
 */
public abstract class TCE {
    
    /**
     * Identificador único do elemento da cadeia de transporte.
     */
    protected int id;

    /**
     * Nome do elemento da cadeia de transporte.
     */
    protected String nome;

    /**
     * Método construtor da classe TCE.
     */
    public TCE() {
    }

    /**
     * Método construtor da classe TCE.
     * @param id identificador unico de elemento da cadeia de transporte
     * @param nome nome do elemento da cadeia de transporte
     */
    public TCE(int id, String nome) {
        this.id = id;
        this.nome = nome;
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

    @Override
    public String toString() {
        return "TCE{" +
                "id=" + id +
                ", nome='" + nome + '\'' +
                '}';
    }
}
