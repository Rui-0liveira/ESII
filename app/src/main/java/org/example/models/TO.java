package org.example.models;

import org.example.enums.ModoTransporteEnum;
import org.example.enums.TipoCombustivelEnum;
import java.util.List;

/**
 * Representa um transporte operacional (TO) com atributos necessários para o cálculo de emissões.
 */
public class TO extends TCE {
    private ModoTransporteEnum modoTransporte;
    private Double distancia;
    private Double carga;
    private String tipoVeiculo;
    private TipoCombustivelEnum tipoCombustivel;
    private Double fatorCarga;
    private Double fatorRetornoVazio;
    private List<FatorEmissao> fatoresEmissao;

    /**
     * Construtor padrão para mecanismos de serialização.
     */
    public TO() {
    }

    /**
     * Cria um transporte operacional com parâmetros principais preenchidos.
     *
     * @param id identificador do registro
     * @param nome nome amigável
     * @param modoTransporte modal utilizado (rodoviário, aéreo, etc.)
     * @param distancia distância percorrida
     * @param carga carga útil transportada
     * @param tipoVeiculo tipo ou categoria do veículo
     * @param tipoCombustivel combustível predominante
     * @param fatorCarga fator de ocupação do veículo
     * @param fatorRetornoVazio percentual de retorno sem carga
     */
    public TO(int id, String nome, ModoTransporteEnum modoTransporte, Double distancia, Double carga, 
              String tipoVeiculo, TipoCombustivelEnum tipoCombustivel, Double fatorCarga, Double fatorRetornoVazio) {
        super(id, nome);
        this.modoTransporte = modoTransporte;
        this.distancia = distancia;
        this.carga = carga;
        this.tipoVeiculo = tipoVeiculo;
        this.tipoCombustivel = tipoCombustivel;
        this.fatorCarga = fatorCarga;
        this.fatorRetornoVazio = fatorRetornoVazio;
    }

    /**
     * @return modal de transporte configurado.
     */
    public ModoTransporteEnum getModoTransporte() {
        return modoTransporte;
    }

    /**
     * @param modoTransporte novo modal de transporte.
     */
    public void setModoTransporte(ModoTransporteEnum modoTransporte) {
        this.modoTransporte = modoTransporte;
    }

    /**
     * @return distância percorrida em quilômetros.
     */
    public Double getDistancia() {
        return distancia;
    }

    /**
     * @param distancia distância percorrida.
     */
    public void setDistancia(Double distancia) {
        this.distancia = distancia;
    }

    /**
     * @return carga útil transportada.
     */
    public Double getCarga() {
        return carga;
    }

    /**
     * @param carga nova carga útil.
     */
    public void setCarga(Double carga) {
        this.carga = carga;
    }

    /**
     * @return tipo textual do veículo utilizado.
     */
    public String getTipoVeiculo() {
        return tipoVeiculo;
    }

    /**
     * @param tipoVeiculo descrição do veículo.
     */
    public void setTipoVeiculo(String tipoVeiculo) {
        this.tipoVeiculo = tipoVeiculo;
    }

    /**
     * @return tipo de combustível selecionado.
     */
    public TipoCombustivelEnum getTipoCombustivel() {
        return tipoCombustivel;
    }

    /**
     * @param tipoCombustivel combustível principal do modal.
     */
    public void setTipoCombustivel(TipoCombustivelEnum tipoCombustivel) {
        this.tipoCombustivel = tipoCombustivel;
    }

    /**
     * @return fator de carga utilizado para correções.
     */
    public Double getFatorCarga() {
        return fatorCarga;
    }

    /**
     * @param fatorCarga fator de carga aplicado.
     */
    public void setFatorCarga(Double fatorCarga) {
        this.fatorCarga = fatorCarga;
    }

    /**
     * @return fator de retorno vazio considerado.
     */
    public Double getFatorRetornoVazio() {
        return fatorRetornoVazio;
    }

    /**
     * @param fatorRetornoVazio percentual de retorno sem carga.
     */
    public void setFatorRetornoVazio(Double fatorRetornoVazio) {
        this.fatorRetornoVazio = fatorRetornoVazio;
    }

    /**
     * @return fatores de emissão aplicáveis ao transporte.
     */
    public List<FatorEmissao> getFatoresEmissao() {
        return fatoresEmissao;
    }

    /**
     * @param fatoresEmissao fatores de emissão associados ao TO.
     */
    public void setFatoresEmissao(List<FatorEmissao> fatoresEmissao) {
        this.fatoresEmissao = fatoresEmissao;
    }

    @Override
    public String toString() {
        return "TO{" +
                "id=" + id +
                ", nome='" + nome + '\'' +
                ", modoTransporte=" + modoTransporte +
                ", distancia=" + distancia +
                ", carga=" + carga +
                ", tipoVeiculo='" + tipoVeiculo + '\'' +
                ", tipoCombustivel=" + tipoCombustivel +
                ", fatorCarga=" + fatorCarga +
                ", fatorRetornoVazio=" + fatorRetornoVazio +
                ", fatoresEmissao=" + fatoresEmissao +
                '}';
    }
}
