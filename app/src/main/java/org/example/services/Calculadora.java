package org.example.services;

import org.example.interfaces.ICalculadora;
import org.example.models.HO;
import org.example.models.TO;
import org.example.models.TC;
import org.example.models.TCE;
import org.example.models.FatorEmissao;

import java.util.List;

public class Calculadora implements ICalculadora {

    private static final double ZERO_TOLERANCE = 0.0d;

    @Override
    public Double calcularAtividadeHO(HO ho) throws IllegalArgumentException, NullPointerException {
        if (ho == null) {
            return null;
        }

        Double consumo = ho.getConsumoEnergia();
        if (consumo == null || consumo <= ZERO_TOLERANCE) {
            throw new IllegalArgumentException("O consumo de energia tem de ser superior a zero.");
        }

        return consumo;
    }

    @Override
    public Double calcularAtividadeTO(TO to) throws IllegalArgumentException, NullPointerException {
        if (to == null) {
            return null;
        }

        Double distancia = to.getDistancia();
        if (distancia == null || distancia <= ZERO_TOLERANCE) {
            throw new IllegalArgumentException("A distância do transporte tem de ser superior a zero.");
        }

        return distancia;
    }

    @Override
    public Double calcularEmissoesTO(TO transporte) throws IllegalArgumentException, NullPointerException {
        if (transporte == null) {
            throw new IllegalArgumentException("O transporte não pode ser nulo.");
        }

        Double atividade = calcularAtividadeTO(transporte);
        List<FatorEmissao> fatores = transporte.getFatoresEmissao();
        if (fatores == null || fatores.isEmpty()) {
            throw new IllegalArgumentException("É necessário pelo menos um fator de emissão para o transporte.");
        }

        double emissaoTotal = 0d;
        for (FatorEmissao fator : fatores) {
            emissaoTotal += calcularTTW(atividade, fator);
        }

        return emissaoTotal;
    }

    @Override
    public Double calcularEmissoesHO(HO hub) throws IllegalArgumentException, NullPointerException {
        if (hub == null) {
            throw new IllegalArgumentException("A operação em hub não pode ser nula.");
        }

        Double atividade = calcularAtividadeHO(hub);
        FatorEmissao fator = hub.getFatorEmissao();
        if (fator == null) {
            throw new IllegalArgumentException("O fator de emissão do hub não pode ser nulo.");
        }

        return calcularTTW(atividade, fator);
    }

    @Override
    public Double calcularEmissoesCadeia(TC cadeias) throws IllegalArgumentException, NullPointerException {
        if (cadeias == null) {
            throw new IllegalArgumentException("A cadeia de transporte não pode ser nula.");
        }

        List<TCE> elementos = cadeias.getElementos();
        if (elementos == null || elementos.isEmpty()) {
            throw new IllegalArgumentException("A cadeia de transporte não possui elementos para cálculo.");
        }

        double emissaoTotal = 0d;
        for (TCE elemento : elementos) {
            if (elemento instanceof TO) {
                emissaoTotal += calcularEmissoesTO((TO) elemento);
            } else if (elemento instanceof HO) {
                emissaoTotal += calcularEmissoesHO((HO) elemento);
            } else {
                throw new IllegalArgumentException("Tipo de elemento desconhecido na cadeia.");
            }
        }

        return emissaoTotal;
    }

    @Override
    public Double calcularIntensidade(Double emissao, Double atividade) throws IllegalArgumentException, NullPointerException {
        ensurePositive(emissao, "emissão");
        ensurePositive(atividade, "atividade");
        return emissao / atividade;
    }

    @Override
    public Double calcularTTW(Double atividade, FatorEmissao fator) throws IllegalArgumentException, NullPointerException {
        ensurePositive(atividade, "atividade");
        validateFator(fator);
        return atividade * fator.getValor();
    }

    @Override
    public Double calcularWTT(Double atividade, FatorEmissao fator) throws IllegalArgumentException, NullPointerException {
        ensurePositive(atividade, "atividade");
        validateFator(fator);
        return atividade * fator.getValor();
    }

    @Override
    public Double calcularWTW(Double ttw, Double wtt) throws IllegalArgumentException, NullPointerException {
        ensurePositive(ttw, "ttw");
        ensurePositive(wtt, "wtt");
        return ttw + wtt;
    }   

    private void ensurePositive(Double value, String fieldName) {
        if (value == null || value <= ZERO_TOLERANCE) {
            throw new IllegalArgumentException("O valor de " + fieldName + " tem de ser superior a zero.");
        }
    }

    private void validateFator(FatorEmissao fator) {
        if (fator == null || fator.getValor() == null || fator.getValor() <= ZERO_TOLERANCE) {
            throw new IllegalArgumentException("O fator de emissão tem de ser válido e superior a zero.");
        }
    }
}
