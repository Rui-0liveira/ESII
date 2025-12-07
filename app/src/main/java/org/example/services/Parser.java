package org.example.services;

import org.example.enums.ModoTransporteEnum;
import org.example.enums.TipoCombustivelEnum;
import org.example.enums.TipoFatorEmissaoEnum;
import org.example.interfaces.IParser;
import org.example.models.FatorEmissao;
import org.example.models.HO;
import org.example.models.TC;
import org.example.models.TCE;
import org.example.models.TO;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Locale;

public class Parser implements IParser {

    private static final String DELIMITADOR = ";";
    private static final String TOKEN_TO = "TO";
    private static final String TOKEN_HO = "HO";
    private static final int CAMPOS_MIN_TO = 9;
    private static final int CAMPOS_MIN_HO = 9;
    private static final int CAMPOS_MIN_FATOR = 5;
    private static final int INDICE_INICIO_FATOR = 4;

    @Override
    public void parse(List<String> data, String nome) throws IllegalArgumentException, NullPointerException {
        parseCadeia(data, nome);
    }

    @Override
    public TC parseCadeia(List<String> data, String nome) throws IllegalArgumentException, NullPointerException {
        if (data == null) {
            throw new NullPointerException("A lista de dados não pode ser nula.");
        }
        if (nome == null) {
            throw new NullPointerException("O nome da cadeia não pode ser nulo.");
        }
        if (data.isEmpty()) {
            throw new IllegalArgumentException("A lista de dados não pode ser vazia.");
        }

        java.util.Map<String, TC> tcMap = new java.util.LinkedHashMap<>();
        java.util.Map<String, TO> toMap = new java.util.LinkedHashMap<>();
        for (String linha : data) {
            if (linha == null || linha.trim().isEmpty()) {
                continue;
            }

            String[] tokens = sanitizeTokens(linha.split(DELIMITADOR));
            if (tokens.length < 16) {
                continue; // ignora linhas incompletas
            }
            String tcId = tokens[0].trim();
            String tcNome = tokens[1].trim();
            String tcDescricao = tokens[2].trim();
            TC tc = tcMap.get(tcId);
            if (tc == null) {
                tc = new TC(Integer.parseInt(tcId), tcNome, tcDescricao);
                tc.setElementos(new ArrayList<>());
                tcMap.put(tcId, tc);
            }
            String tipoTCE = tokens[5].trim().toUpperCase(Locale.ROOT);
            if ("TO".equals(tipoTCE)) {
                // Agrupar TOs por idTCE+nomeTCE
                String toKey = tokens[3].trim() + "|" + tokens[4].trim();
                TO to = toMap.get(toKey);
                if (to == null) {
                    to = parseTO(tokens);
                    to.setId(tokens[3].trim()); // id do elemento
                    to.setFatoresEmissao(new ArrayList<>());
                    toMap.put(toKey, to);
                    tc.getElementos().add(to);
                }
                // Adiciona fator de emissão desta linha ao TO
                String fatorTipo = tokens[15].trim();
                String fatorValorStr = tokens[16].trim();
                if (!fatorTipo.isEmpty() && !fatorValorStr.isEmpty()) {
                    try {
                        TipoFatorEmissaoEnum tipoFator = TipoFatorEmissaoEnum.valueOf(fatorTipo.toUpperCase(Locale.ROOT));
                        Double fatorValor = Double.parseDouble(fatorValorStr);
                        FatorEmissao fator = new FatorEmissao(tipoFator, fatorValor);
                        to.getFatoresEmissao().add(fator);
                    } catch (Exception ignored) {}
                }
            } else if ("HO".equals(tipoTCE)) {
                HO ho = parseHO(tokens);
                ho.setId(tokens[3].trim()); // id do elemento
                tc.getElementos().add(ho);
            } else if ("TC".equals(tipoTCE)) {
                // Se quiser adicionar TC como elemento, pode adaptar aqui
            }
        }

        if (tcMap.isEmpty()) {
            throw new IllegalArgumentException("Nenhum elemento válido foi encontrado.");
        }

        // Retorna o TC correspondente ao nome solicitado, ou o primeiro se não encontrar
        for (TC tc : tcMap.values()) {
            if (tc.getNome().equalsIgnoreCase(nome)) {
                return tc;
            }
        }
        return tcMap.values().iterator().next();
    }

    // Parser genérico para TCE (ex: TC)
        private TCE parseTCEGenerico(String[] campos) {
            String id = campos[3].trim();
            String nome = campos[4].trim();
            return new TCE(id, nome) {
                @Override
                public boolean isValido() {
                    return nome != null && !nome.isEmpty();
                }
                @Override
                public String toString() {
                    return "TCE Generico{" +
                            "id=" + id +
                            ", nome='" + nome + '\'' +
                            '}';
                }
            };
        }

    @Override
    public TO parseTO(String[] campos) throws IllegalArgumentException, NullPointerException {
        if (campos == null) {
            throw new NullPointerException("Os campos do TO não podem ser nulos.");
        }
        if (campos.length < 16) {
            throw new IllegalArgumentException("O TO necessita de pelo menos 16 campos.");
        }
        try {
            String id = campos[0].trim();
            String nome = campos[4].trim();
            ModoTransporteEnum modo = ModoTransporteEnum.valueOf(campos[6].trim().toUpperCase(Locale.ROOT));
            Double distancia = Double.parseDouble(campos[7].trim());
            Double carga = Double.parseDouble(campos[8].trim());
            String tipoVeiculo = campos[9].trim();
            TipoCombustivelEnum combustivel = TipoCombustivelEnum.valueOf(campos[10].trim().toUpperCase(Locale.ROOT));
            Double fatorCarga = Double.parseDouble(campos[11].trim());
            Double fatorRetornoVazio = Double.parseDouble(campos[12].trim());
            TO to = new TO(id, nome, modo, distancia, carga, tipoVeiculo, combustivel, fatorCarga, fatorRetornoVazio);
            // Fator de emissão da linha (colunas 15 e 16)
            List<FatorEmissao> fatores = new ArrayList<>();
            String fatorTipo = campos[15].trim();
            String fatorValorStr = campos[16].trim();
            if (!fatorTipo.isEmpty() && !fatorValorStr.isEmpty()) {
                try {
                    TipoFatorEmissaoEnum tipoFator = TipoFatorEmissaoEnum.valueOf(fatorTipo.toUpperCase(Locale.ROOT));
                    Double fatorValor = Double.parseDouble(fatorValorStr);
                    FatorEmissao fator = new FatorEmissao(tipoFator, fatorValor);
                    fatores.add(fator);
                } catch (Exception ignored) {}
            }
            to.setFatoresEmissao(fatores);
            return to;
        } catch (RuntimeException ex) {
            throw new IllegalArgumentException("Não foi possível interpretar os campos do TO.", ex);
        }
    }

    @Override
    public HO parseHO(String[] campos) throws IllegalArgumentException, NullPointerException {
        if (campos == null) {
            throw new NullPointerException("Os campos do HO não podem ser nulos.");
        }
        if (campos.length < 16) {
            throw new IllegalArgumentException("O HO necessita de pelo menos 16 campos.");
        }
        try {
            String id = campos[0].trim();
            String nome = campos[4].trim();
            Double consumoEnergia = Double.parseDouble(campos[13].trim());
            Double fatorProdutividade = Double.parseDouble(campos[14].trim());
            HO ho = new HO(id, nome, consumoEnergia, fatorProdutividade);
            // Fator de emissão da linha (colunas 15 e 16)
            String fatorTipo = campos[15].trim();
            String fatorValorStr = campos[16].trim();
            if (!fatorTipo.isEmpty() && !fatorValorStr.isEmpty()) {
                try {
                    TipoFatorEmissaoEnum tipoFator = TipoFatorEmissaoEnum.valueOf(fatorTipo.toUpperCase(Locale.ROOT));
                    Double fatorValor = Double.parseDouble(fatorValorStr);
                    FatorEmissao fator = new FatorEmissao(tipoFator, fatorValor);
                    ho.setFatorEmissao(fator);
                } catch (Exception ignored) {}
            }
            return ho;
        } catch (RuntimeException ex) {
            throw new IllegalArgumentException("Não foi possível interpretar os campos do HO.", ex);
        }
    }

    @Override
    public FatorEmissao parseFator(String[] campos) throws IllegalArgumentException, NullPointerException {
        if (campos == null) {
            throw new NullPointerException("Os campos do fator de emissão não podem ser nulos.");
        }
        if (campos.length < CAMPOS_MIN_FATOR) {
            throw new IllegalArgumentException("O fator de emissão necessita de 5 campos.");
        }

        try {
            TipoFatorEmissaoEnum tipo = TipoFatorEmissaoEnum.valueOf(campos[2].trim().toUpperCase(Locale.ROOT));
            Double valor = Double.parseDouble(campos[4].trim());
            return new FatorEmissao(tipo, valor);
        } catch (RuntimeException ex) {
            throw new IllegalArgumentException("Não foi possível interpretar os campos do fator de emissão.", ex);
        }
    }

    private String[] sanitizeTokens(String... tokens) {
        for (int i = 0; i < tokens.length; i++) {
            tokens[i] = tokens[i].trim();
        }
        return tokens;
    }
}
