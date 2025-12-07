package org.example.models;

/**
 * Classe abstrata que representa elementos de uma cadeia de transporte.
 */

public abstract class TCE {
        /**
         * Fator de emissão associado ao elemento da cadeia de transporte.
         */
        protected FatorEmissao fatorEmissao;
        /**
         * @return fator de emissão associado.
         */
        public FatorEmissao getFatorEmissao() {
            return fatorEmissao;
        }

        /**
         * @param fatorEmissao fator de emissão a associar.
         */
        public void setFatorEmissao(FatorEmissao fatorEmissao) {
            this.fatorEmissao = fatorEmissao;
        }
    
    /**
     * Identificador único do elemento da cadeia de transporte.
     */
    protected String id;

    /**
     * Nome do elemento da cadeia de transporte.
     */
    protected String nome;

    /**
     * Método construtor da classe TCE.
     */
    protected TCE() {}

    /**
     * Método construtor da classe TCE.
     * @param id identificador unico de elemento da cadeia de transporte
     * @param nome nome do elemento da cadeia de transporte
     */
    protected TCE(String id, String nome) {
        this.id = id;
        this.nome = nome;
    }

    /**
     * @return identificador único do TCE.
     */
    public String getId() {
        return id;
    }

    /**
     * @param id novo identificador do TCE.
     */
    public void setId(String id) {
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

    /**
     * Indica se o elemento está pronto para ser utilizado em cálculos
     * (contratos concretos podem aplicar regras adicionais de validação).
     *
     * @return true se o elemento estiver consistente
     */
    public abstract boolean isValido();

    @Override
    public String toString() {
        return "TCE{" +
            "id=" + id +
            ", nome='" + nome + '\'' +
            ", fatorEmissao=" + fatorEmissao +
            '}';
    }
}
