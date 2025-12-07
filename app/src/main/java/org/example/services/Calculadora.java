package org.example.services;

import org.example.models.*;
import java.util.List;

public class Calculadora {

    private static final double DEFAULT_CONSUMO_ENERGIA = 100.0;
    private static final double ZERO = 0d;

    // ============================
    //   CALCULAR EMISSÕES CADEIA
    // ============================
    public Double calcularEmissoesCadeia(TC cadeia) {
        if (cadeia == null) {
            throw new NullPointerException("Cadeia não pode ser nula.");
        }
        List<TCE> elementos = cadeia.getElementos();
        if (elementos == null) {
            throw new NullPointerException("Lista de elementos nula.");
        }
        if (elementos.isEmpty()) {
            throw new IllegalArgumentException("Lista de elementos vazia.");
        }

        double total = ZERO;
        for (TCE elem : elementos) {
            if (elem instanceof TO) total += calcularEmissoesTO((TO) elem);
            else if (elem instanceof HO) total += calcularEmissoesHO((HO) elem);
        }
        return total;
    }

    // ============================
    //   EMISSÕES — TO
    // ============================
    public Double calcularEmissoesTO(TO to) {
        if (to == null) {
            throw new NullPointerException("TO não pode ser nulo.");
        }

        List<FatorEmissao> fatores = to.getFatoresEmissao();
        if (fatores == null) {
            throw new NullPointerException("Lista de fatores nula.");
        }
        if (fatores.isEmpty()) {
            throw new IllegalArgumentException("Lista de fatores vazia.");
        }

        Double distancia = to.getDistancia();
        if (distancia == null) {
            throw new NullPointerException("Distância não pode ser nula.");
        }

        double soma = ZERO;
        for (FatorEmissao f : fatores) {
            if (f == null || f.getValor() == null) {
                throw new IllegalArgumentException("Fator inválido no TO.");
            }
            soma += f.getValor();
        }
        return distancia * soma;
    }

    // ============================
    //   EMISSÕES — HO
    // ============================
    public Double calcularEmissoesHO(HO ho) {
        if (ho == null) {
            throw new NullPointerException("HO não pode ser nulo.");
        }

        FatorEmissao fator = ho.getFatorEmissao();
        if (fator == null) {
            throw new NullPointerException("Fator do HO é nulo.");
        }
        if (fator.getValor() == null) {
            throw new IllegalArgumentException("Fator do HO não tem valor.");
        }

        Double consumo = ho.getConsumoEnergia();
        if (consumo == null) {
            consumo = DEFAULT_CONSUMO_ENERGIA;
        }
        if (consumo < ZERO) {
            throw new IllegalArgumentException("Consumo do HO não pode ser negativo.");
        }

        return consumo * fator.getValor();
    }

    // ============================
    //   WTW
    // ============================
    public Double calcularWTW(Double ttw, Double wtt) {
        if (ttw == null || wtt == null) throw new NullPointerException();
        if (ttw < ZERO || wtt < ZERO) throw new IllegalArgumentException();
        return ttw + wtt;
    }

    // ============================
    //   INTENSIDADE
    // ============================
    public Double calcularIntensidade(Double emissao, Double atividade) {
        if (emissao == null || atividade == null) throw new NullPointerException();
        if (emissao <= ZERO || atividade <= ZERO) throw new IllegalArgumentException();
        return emissao / atividade;
    }

    // ============================
    //   ATIVIDADE — TO
    // ============================
    public Double calcularAtividadeTO(TO to) {
        if (to == null) throw new NullPointerException();

        List<FatorEmissao> fatores = to.getFatoresEmissao();
        if (fatores == null) throw new IllegalArgumentException();
        if (fatores.isEmpty()) throw new IllegalArgumentException();

        double soma = ZERO;
        for (FatorEmissao f : fatores) {
            if (f == null || f.getValor() == null) {
                throw new NullPointerException("Fator inválido no TO.");
            }
            soma += f.getValor();
        }
        return soma;
    }

    // ============================
    //   ATIVIDADE — HO
    // ============================
    public Double calcularAtividadeHO(HO ho) {
        if (ho == null) {
            throw new NullPointerException("HO nulo.");
        }

        FatorEmissao fator = ho.getFatorEmissao();
        if (fator == null) {
            throw new IllegalArgumentException("Fator do HO é nulo.");
        }
        if (fator.getValor() == null) {
            throw new IllegalArgumentException("Fator do HO não tem valor.");
        }

        return fator.getValor();
    }

    // ============================
    //   TTW
    // ============================
    public Double calcularTTW(Double atividade, FatorEmissao fator) {
        if (atividade == null) throw new NullPointerException();
        if (fator == null) throw new NullPointerException();
        if (atividade < ZERO) throw new IllegalArgumentException();
        if (fator.getValor() == null || fator.getValor() < ZERO) throw new IllegalArgumentException();
        return atividade * fator.getValor();
    }

    // ============================
    //   WTT
    // ============================
    public Double calcularWTT(Double atividade, FatorEmissao fator) {
        if (atividade == null) throw new NullPointerException();
        if (fator == null) throw new NullPointerException();
        if (atividade < ZERO) throw new IllegalArgumentException();
        if (fator.getValor() == null || fator.getValor() < ZERO) throw new IllegalArgumentException();
        return atividade * fator.getValor();
    }
}
