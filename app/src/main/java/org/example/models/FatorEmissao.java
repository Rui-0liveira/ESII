package org.example.models;

import java.util.concurrent.atomic.AtomicInteger;
import org.example.enums.TipoFatorEmissaoEnum;

/**
 * Classe fator emissão, esta classe destina-se a determinar o quão poluente é um determinado combustível ou energia num contexto de uma atividade
 */
public class FatorEmissao {

    /**
     * Identificador único de um fator de emissão
     */
    private int id;
    private static final AtomicInteger ID_SEQUENCE = new AtomicInteger(1);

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
        this.id = nextIdentifier();
    }

    /**
     * Método contrutor da classe FatorEmissão
     * @param id idetificador do fator de emissão
     * @param tipo tipo de fator de emissão
     * @param valor valor do fator de emissão
     */
    public FatorEmissao(TipoFatorEmissaoEnum tipo, Double valor) {
        this.id = nextIdentifier();
        this.tipo = tipo;
        this.valor = valor;
    }

    /**
     * Construtor que preserva o identificador proveniente das fontes de dados externas.
     */
    public FatorEmissao(int id, TipoFatorEmissaoEnum tipo, Double valor) {
        this.id = id;
        this.tipo = tipo;
        this.valor = valor;
        ensureSequenceBeyond(id);
    }

    /**
     * Construtor que preserva nome e combustível/energia (usado pelo Parser)
     */
    public FatorEmissao(String nome, TipoFatorEmissaoEnum tipo, String combustivelOuEnergia, Double valor) {
        this.id = nextIdentifier();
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

        private static int nextIdentifier() {
            return ID_SEQUENCE.getAndIncrement();
        }

        private static void ensureSequenceBeyond(int explicitId) {
            ID_SEQUENCE.updateAndGet(current -> Math.max(current, explicitId + 1));
        }
}
