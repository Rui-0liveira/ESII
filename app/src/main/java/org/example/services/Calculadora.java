package org.example.services;

import org.example.interfaces.ICalculadora;
import org.example.models.HO;
import org.example.models.TO;
import org.example.models.TC;
import org.example.models.FatorEmissao;

public class Calculadora implements ICalculadora {

    @Override
    public Double calcularAtividadeHO(HO ho) throws IllegalArgumentException, NullPointerException {
        throw new UnsupportedOperationException("Unimplemented method 'calcularAtividadeHO'");
    }

    @Override
    public Double calcularAtividadeTO(TO to) throws IllegalArgumentException, NullPointerException {
        throw new UnsupportedOperationException("Unimplemented method 'calcularAtividadeTO'");
    }

    @Override
    public Double calcularEmissoesTO(TO transporte) throws IllegalArgumentException, NullPointerException {
        throw new UnsupportedOperationException("Unimplemented method 'calcularEmissoesTO'");
    }

    @Override
    public Double calcularEmissoesHO(HO hub) throws IllegalArgumentException, NullPointerException {
        throw new UnsupportedOperationException("Unimplemented method 'calcularEmissoesHO'");
    }

    @Override
    public Double calcularEmissoesCadeia(TC cadeias) throws IllegalArgumentException, NullPointerException {
        throw new UnsupportedOperationException("Unimplemented method 'calcularEmissoesCadeia'");
    }

    @Override
    public Double calcularIntensidade(Double emissao, Double atividade) throws IllegalArgumentException, NullPointerException {
        throw new UnsupportedOperationException("Unimplemented method 'calcularIntensidade'");
    }

    @Override
    public Double calcularTTW(Double atividade, FatorEmissao fator) throws IllegalArgumentException, NullPointerException {
        throw new UnsupportedOperationException("Unimplemented method 'calcularTTW'");
    }

    @Override
    public Double calcularWTT(Double atividade, FatorEmissao fator) throws IllegalArgumentException, NullPointerException {
        throw new UnsupportedOperationException("Unimplemented method 'calcularWTT'");
    }

    @Override
    public Double calcularWTW(Double ttw, Double wtt) throws IllegalArgumentException, NullPointerException {
        throw new UnsupportedOperationException("Unimplemented method 'calcularWTW'");
    }   
}
