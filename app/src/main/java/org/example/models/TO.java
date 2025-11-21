package org.example.models;

import org.example.enums.ModoTransporteEnum;
import org.example.enums.TipoCombustivelEnum;
import java.util.List;

public class TO extends TCE {
    private ModoTransporteEnum modoTransporte;
    private Double distancia;
    private Double carga;
    private String tipoVeiculo;
    private TipoCombustivelEnum tipoCombustivel;
    private Double fatorCarga;
    private Double fatorRetornoVazio;
    private List<FatorEmissao> fatoresEmissao;

    public TO() {
    }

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

    public ModoTransporteEnum getModoTransporte() {
        return modoTransporte;
    }

    public void setModoTransporte(ModoTransporteEnum modoTransporte) {
        this.modoTransporte = modoTransporte;
    }

    public Double getDistancia() {
        return distancia;
    }

    public void setDistancia(Double distancia) {
        this.distancia = distancia;
    }

    public Double getCarga() {
        return carga;
    }

    public void setCarga(Double carga) {
        this.carga = carga;
    }

    public String getTipoVeiculo() {
        return tipoVeiculo;
    }

    public void setTipoVeiculo(String tipoVeiculo) {
        this.tipoVeiculo = tipoVeiculo;
    }

    public TipoCombustivelEnum getTipoCombustivel() {
        return tipoCombustivel;
    }

    public void setTipoCombustivel(TipoCombustivelEnum tipoCombustivel) {
        this.tipoCombustivel = tipoCombustivel;
    }

    public Double getFatorCarga() {
        return fatorCarga;
    }

    public void setFatorCarga(Double fatorCarga) {
        this.fatorCarga = fatorCarga;
    }

    public Double getFatorRetornoVazio() {
        return fatorRetornoVazio;
    }

    public void setFatorRetornoVazio(Double fatorRetornoVazio) {
        this.fatorRetornoVazio = fatorRetornoVazio;
    }

    public List<FatorEmissao> getFatoresEmissao() {
        return fatoresEmissao;
    }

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
