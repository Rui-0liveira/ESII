package org.example.services;

import org.example.interfaces.ICalculadora;
import org.example.models.HO;
import org.example.models.TO;
import org.example.models.TC;
import org.example.models.FatorEmissao;

public class Calculadora implements ICalculadora {
    
    @Override
    public Double calcularAtividadeHO(HO ho) {
        return null;
    }

    @Override
    public Double calcularAtividadeTO(TO to) {
        return null;
    }

    @Override
    public Double calcularEmissoesTO(TO transporte) {
        return null;
    }

    @Override
    public Double calcularEmissoesHO(HO hub) {
        return null;
    }

    @Override
    public Double calcularEmissoes(TC cadeias) {
        return null;
    }

    @Override
    public Double calcularIntensidade(Double emissao, Double atividade) {
        return null;
    }

    @Override
    public Double calcularTTW(Double atividade, FatorEmissao fator) {
        return null;
    }

    @Override
    public Double calcularWTT(Double atividade, FatorEmissao fator) {
        return null;
    }

    @Override
    public Double calcularWTW(Double ttw, Double wtt) {
        return null;
    }
}
