package org.example.models;

import org.example.enums.ModoTransporteEnum;
import org.example.enums.TipoCombustivelEnum;
import java.util.List;

/**
 * Classe representativa de uma opeação de transporte
 */
public class TO extends TCE {

    /**
     * Modo de transporte utilizado
     */
    private ModoTransporteEnum modoTransporte;

    /**
     *  Distância percorrida
     */
    private Double distancia;

    /**
     *  Carga transportada
     */
    private Double carga;

    /**
     * Tipo do veículo utilizado
     */
    private String tipoVeiculo;

    /**
     * Tipo de combustível utilizado
     */
    private TipoCombustivelEnum tipoCombustivel;

    /**
     * Fator de carga utilizado
     */
    private Double fatorCarga;

    /**
     * Fator de retorno vazio utilizado
     */
    private Double fatorRetornoVazio;

    /**
     * Fatores de emissão utilizados
     */
    private List<FatorEmissao> fatoresEmissao;

    /**
     * Método contrutor da clase operação de transporte
     */
    public TO() {
    }

    /**
     * Método contrutor da clase operação de transporte
     * @param id identificador único da operação de transporte
     * @param nome nome da operação de transporte
     * @param modoTransporte modo de transporte utilizado
     * @param distancia distância percorrida
     * @param carga carga transportada
     * @param tipoVeiculo tipo do veículo utilizado
     * @param tipoCombustivel tipo de combustível utilizado
     * @param fatorCarga fator de carga utilizado
     * @param fatorRetornoVazio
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
    public boolean isValido() {
        return nome != null && !nome.isEmpty();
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
