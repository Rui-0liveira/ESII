package org.example.services;

import org.example.models.*;
import java.util.List;

public class Calculadora {

    private static final double DEFAULT_CONSUMO_ENERGIA = 100.0;
    private static final double ZERO = 0d;

    
        /**
         * Calcula o total de emissões de uma cadeia de transporte (TC).
         * Soma as emissões de todos os elementos (TO e HO) presentes na cadeia.
         * @param cadeia cadeia de transporte contendo os elementos
         * @return valor total das emissões da cadeia
         * @throws NullPointerException se a cadeia ou lista de elementos for nula
         * @throws IllegalArgumentException se a lista de elementos estiver vazia
         */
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

    
        /**
         * Calcula as emissões de uma operação de transporte (TO).
         * Multiplica a soma dos fatores de emissão pela distância percorrida.
         * @param to operação de transporte
         * @return valor das emissões para o TO
         * @throws NullPointerException se o TO, lista de fatores ou distância for nula
         * @throws IllegalArgumentException se a lista de fatores estiver vazia ou algum fator for inválido
         */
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

    
        /**
         * Calcula as emissões de uma operação de hub (HO).
         * Multiplica o consumo de energia pelo valor do fator de emissão.
         * @param ho operação de hub
         * @return valor das emissões para o HO
         * @throws NullPointerException se o HO ou fator for nulo
         * @throws IllegalArgumentException se o fator não tiver valor ou consumo for negativo
         */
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

    
        /**
         * Calcula o valor WTW (Well-to-Wheel) somando TTW e WTT.
         * @param ttw emissões TTW (Tank-to-Wheel)
         * @param wtt emissões WTT (Well-to-Tank)
         * @return valor total WTW
         * @throws NullPointerException se ttw ou wtt forem nulos
         * @throws IllegalArgumentException se ttw ou wtt forem negativos
         */
    public Double calcularWTW(Double ttw, Double wtt) {
        if (ttw == null || wtt == null) throw new NullPointerException();
        if (ttw < ZERO || wtt < ZERO) throw new IllegalArgumentException();
        return ttw + wtt;
    }

        /**
         * Calcula a intensidade de emissões por unidade de atividade.
         * @param emissao valor total de emissões
         * @param atividade valor total da atividade
         * @return intensidade de emissões
         * @throws NullPointerException se emissao ou atividade forem nulos
         * @throws IllegalArgumentException se emissao ou atividade forem menores ou iguais a zero
         */
    public Double calcularIntensidade(Double emissao, Double atividade) {
        if (emissao == null || atividade == null) throw new NullPointerException();
        if (emissao <= ZERO || atividade <= ZERO) throw new IllegalArgumentException();
        return emissao / atividade;
    }

        /**
         * Calcula o valor da atividade de um TO (soma dos fatores de emissão).
         * @param to operação de transporte
         * @return valor da atividade do TO
         * @throws NullPointerException se o TO ou algum fator for nulo
         * @throws IllegalArgumentException se lista de fatores estiver vazia ou algum valor for inválido
         */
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

        /**
         * Calcula o valor da atividade de um HO (valor do fator de emissão).
         * @param ho operação de hub
         * @return valor da atividade do HO
         * @throws NullPointerException se o HO ou fator for nulo
         * @throws IllegalArgumentException se o fator não tiver valor
         */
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

        /**
         * Calcula as emissões TTW (Tank-to-Wheel) multiplicando atividade pelo fator.
         * @param atividade valor da atividade
         * @param fator fator de emissão
         * @return valor das emissões TTW
         * @throws NullPointerException se atividade ou fator forem nulos
         * @throws IllegalArgumentException se atividade ou valor do fator forem negativos ou nulos
         */
    public Double calcularTTW(Double atividade, FatorEmissao fator) {
        if (atividade == null) throw new NullPointerException();
        if (fator == null) throw new NullPointerException();
        if (atividade < ZERO) throw new IllegalArgumentException();
        if (fator.getValor() == null || fator.getValor() < ZERO) throw new IllegalArgumentException();
        return atividade * fator.getValor();
    }

        /**
         * Calcula as emissões WTT (Well-to-Tank) multiplicando atividade pelo fator.
         * @param atividade valor da atividade
         * @param fator fator de emissão
         * @return valor das emissões WTT
         * @throws NullPointerException se atividade ou fator forem nulos
         * @throws IllegalArgumentException se atividade ou valor do fator forem negativos ou nulos
         */
    public Double calcularWTT(Double atividade, FatorEmissao fator) {
        if (atividade == null) throw new NullPointerException();
        if (fator == null) throw new NullPointerException();
        if (atividade < ZERO) throw new IllegalArgumentException();
        if (fator.getValor() == null || fator.getValor() < ZERO) throw new IllegalArgumentException();
        return atividade * fator.getValor();
    }
}
