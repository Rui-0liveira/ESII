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
import java.util.List;
import java.util.Locale;

public class Parser implements IParser {

    private static final String DELIMITADOR = ";";
    private static final int CAMPOS_MIN_FATOR = 5;
    private static final int CAMPOS_FORMATO_COMPLETO = 16;
    private static final int CAMPOS_FORMATO_FATOR_COMPLETO = 17;
    private static final int CAMPOS_FORMATO_CSV = 10;
    private static final int CAMPOS_FORMATO_COMPACTO = 9;
    private static final int INDICE_TIPO_SECUNDARIO = 5;
    private static final int INDICE_HEURISTICO = 2;
    private static final int TAMANHO_MIN_HEURISTICO = 3;
    private static final int TAMANHO_LISTA_VAZIA = 0;
    private static final int LIMITE_FATOR_HO_CSV = 9;
    private static final String REGISTRO_TO = "TO";
    private static final String REGISTRO_HO = "HO";
    private static final String VAZIO = "";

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

        TC cadeia = new TC(0, nome, "");
        java.util.Map<String, TO> toMap = new java.util.LinkedHashMap<>();
        java.util.List<HO> hoList = new ArrayList<>();

        for (String linha : data) {
            if (linha == null || linha.trim().isEmpty()) {
                continue;
            }

            String[] tokens = sanitizeTokens(linha.split(DELIMITADOR));
            if (tokens.length == 0) {
                continue;
            }

            String tipo = identificarTipoRegistro(tokens);
            try {
                if (REGISTRO_TO.equals(tipo)) {
                    TO novoTO = parseTO(tokens);
                    String chave = novoTO.getId() + "|" + novoTO.getNome();
                    TO existente = toMap.get(chave);
                    if (existente == null) {
                        toMap.put(chave, novoTO);
                    } else {
                        // Adiciona fatores do novo TO ao existente
                        if (novoTO.getFatoresEmissao() != null) {
                            if (existente.getFatoresEmissao() == null) {
                                existente.setFatoresEmissao(new ArrayList<>());
                            }
                            existente.getFatoresEmissao().addAll(novoTO.getFatoresEmissao());
                        }
                    }
                } else if (REGISTRO_HO.equals(tipo)) {
                    hoList.add(parseHO(tokens));
                }
            } catch (RuntimeException ignored) {
                // Linhas mal formatadas são ignoradas, garantindo resiliência na importação
            }
        }

        java.util.List<TCE> elementos = new ArrayList<>();
        elementos.addAll(toMap.values());
        elementos.addAll(hoList);
        if (elementos.isEmpty()) {
            throw new IllegalArgumentException("Nenhum elemento válido foi encontrado.");
        }
        cadeia.setElementos(elementos);
        return cadeia;
    }

    @Override
    public TO parseTO(String... campos) throws IllegalArgumentException, NullPointerException {
        if (campos == null) {
            throw new NullPointerException("Os campos do TO não podem ser nulos.");
        }

        if (campos.length >= CAMPOS_FORMATO_COMPLETO) {
            return parseTOFormatoCompleto(campos);
        }

        if (campos.length >= CAMPOS_FORMATO_CSV && isTipo(tokensSafe(campos[0]))) {
            return parseTOFormatoCSV(campos);
        }

        if (campos.length >= CAMPOS_FORMATO_COMPACTO) {
            return parseTOFormatoCompacto(campos);
        }

        throw new IllegalArgumentException("O TO não possui campos suficientes para interpretação.");
    }

    @Override
    public HO parseHO(String... campos) throws IllegalArgumentException, NullPointerException {
        if (campos == null) {
            throw new NullPointerException("Os campos do HO não podem ser nulos.");
        }

        if (campos.length >= CAMPOS_FORMATO_COMPLETO) {
            return parseHOFormatoCompleto(campos);
        }

        if (campos.length >= CAMPOS_FORMATO_CSV && isTipo(tokensSafe(campos[0]))) {
            return parseHOFormatoCSV(campos);
        }

        if (campos.length >= CAMPOS_FORMATO_COMPACTO) {
            return parseHOFormatoCompacto(campos);
        }

        throw new IllegalArgumentException("O HO não possui campos suficientes para interpretação.");
    }

    @Override
    public FatorEmissao parseFator(String... campos) throws IllegalArgumentException, NullPointerException {
        if (campos == null) {
            throw new NullPointerException("Os campos do fator de emissão não podem ser nulos.");
        }

        if (campos.length >= CAMPOS_FORMATO_FATOR_COMPLETO) {
            return parseFatorFormatoCompleto(campos);
        }

        if (campos.length >= CAMPOS_MIN_FATOR) {
            return parseFatorFormatoCSV(campos);
        }

        throw new IllegalArgumentException("O fator de emissão necessita de parâmetros suficientes para interpretação.");
    }

    private String[] sanitizeTokens(String... tokens) {
        for (int i = 0; i < tokens.length; i++) {
            tokens[i] = tokens[i].trim();
        }
        return tokens;
    }

    private String identificarTipoRegistro(String... tokens) {
        if (tokens.length == TAMANHO_LISTA_VAZIA) {
            return VAZIO;
        }

        if (isTipo(tokens[0])) {
            return tokens[0].trim().toUpperCase(Locale.ROOT);
        }

        if (tokens.length > INDICE_TIPO_SECUNDARIO && isTipo(tokens[INDICE_TIPO_SECUNDARIO])) {
            return tokens[INDICE_TIPO_SECUNDARIO].trim().toUpperCase(Locale.ROOT);
        }

        if (tokens.length >= TAMANHO_MIN_HEURISTICO) {
            return isNumeric(tokens[INDICE_HEURISTICO]) ? REGISTRO_HO : REGISTRO_TO;
        }

        return VAZIO;
    }

    private boolean isTipo(String valor) {
        if (valor == null) {
            return false;
        }
        String normalizado = valor.trim().toUpperCase(Locale.ROOT);
        return REGISTRO_TO.equals(normalizado) || REGISTRO_HO.equals(normalizado);
    }

    private String tokensSafe(String valor) {
        return valor == null ? "" : valor.trim();
    }

    private boolean isNumeric(String valor) {
        if (valor == null || valor.trim().isEmpty()) {
            return false;
        }
        try {
            Double.parseDouble(valor.trim());
            return true;
        } catch (NumberFormatException ex) {
            return false;
        }
    }

    private TO parseTOFormatoCompleto(String... campos) {
        try {
            String id = campos[3].trim();
            String nome = campos[4].trim();
            ModoTransporteEnum modo = parseModoTransporte(campos[6]);
            Double distancia = Double.parseDouble(campos[7].trim());
            Double carga = Double.parseDouble(campos[8].trim());
            String tipoVeiculo = campos[9].trim();
            TipoCombustivelEnum combustivel = parseTipoCombustivel(campos[10]);
            Double fatorCarga = Double.parseDouble(campos[11].trim());
            Double fatorRetornoVazio = Double.parseDouble(campos[12].trim());
            TO to = new TO(id, nome, modo, distancia, carga, tipoVeiculo, combustivel, fatorCarga, fatorRetornoVazio);

            List<FatorEmissao> fatores = new ArrayList<>();
            String fatorTipo = campos[15].trim();
            String fatorValorStr = campos[16].trim();
            if (!fatorTipo.isEmpty() && !fatorValorStr.isEmpty()) {
                TipoFatorEmissaoEnum tipoFator = TipoFatorEmissaoEnum.valueOf(fatorTipo.toUpperCase(Locale.ROOT));
                Double fatorValor = Double.parseDouble(fatorValorStr);
                fatores.add(new FatorEmissao(tipoFator, fatorValor));
            }
            to.setFatoresEmissao(fatores);
            return to;
        } catch (RuntimeException ex) {
            throw new IllegalArgumentException("Não foi possível interpretar os campos do TO.", ex);
        }
    }

    private TO parseTOFormatoCSV(String... campos) {
        try {
            String id = campos[1].trim();
            String nome = campos[2].trim();
            ModoTransporteEnum modo = parseModoTransporte(campos[3]);
            Double distancia = Double.parseDouble(campos[4].trim());
            Double carga = Double.parseDouble(campos[5].trim());
            String tipoVeiculo = campos[6].trim();
            TipoCombustivelEnum combustivel = parseTipoCombustivel(campos[7]);
            Double fatorCarga = Double.parseDouble(campos[8].trim());
            Double fatorRetornoVazio = Double.parseDouble(campos[9].trim());
            TO to = new TO(id, nome, modo, distancia, carga, tipoVeiculo, combustivel, fatorCarga, fatorRetornoVazio);
            to.setFatoresEmissao(new ArrayList<>());
            return to;
        } catch (RuntimeException ex) {
            throw new IllegalArgumentException("Não foi possível interpretar os campos do TO CSV.", ex);
        }
    }

    private TO parseTOFormatoCompacto(String... campos) {
        try {
            String id = campos[0].trim();
            String nome = campos[1].trim();
            ModoTransporteEnum modo = parseModoTransporte(campos[2]);
            Double distancia = Double.parseDouble(campos[3].trim());
            Double carga = Double.parseDouble(campos[4].trim());
            String tipoVeiculo = campos[5].trim();
            TipoCombustivelEnum combustivel = parseTipoCombustivel(campos[6]);
            Double fatorCarga = Double.parseDouble(campos[7].trim());
            Double fatorRetornoVazio = Double.parseDouble(campos[8].trim());
            TO to = new TO(id, nome, modo, distancia, carga, tipoVeiculo, combustivel, fatorCarga, fatorRetornoVazio);
            to.setFatoresEmissao(new ArrayList<>());
            return to;
        } catch (RuntimeException ex) {
            throw new IllegalArgumentException("Não foi possível interpretar os campos compactos do TO.", ex);
        }
    }

    private HO parseHOFormatoCompleto(String... campos) {
        try {
            String id = campos[3].trim();
            String nome = campos[4].trim();
            Double consumoEnergia = Double.parseDouble(campos[13].trim());
            Double fatorProdutividade = Double.parseDouble(campos[14].trim());
            HO ho = new HO(id, nome, consumoEnergia, fatorProdutividade);
            String fatorTipo = campos[15].trim();
            String fatorValorStr = campos[16].trim();
            if (!fatorTipo.isEmpty() && !fatorValorStr.isEmpty()) {
                TipoFatorEmissaoEnum tipoFator = TipoFatorEmissaoEnum.valueOf(fatorTipo.toUpperCase(Locale.ROOT));
                Double fatorValor = Double.parseDouble(fatorValorStr);
                ho.setFatorEmissao(new FatorEmissao(tipoFator, fatorValor));
            }
            return ho;
        } catch (RuntimeException ex) {
            throw new IllegalArgumentException("Não foi possível interpretar os campos do HO.", ex);
        }
    }

    private HO parseHOFormatoCSV(String... campos) {
        try {
            String id = campos[1].trim();
            String nome = campos[2].trim();
            Double consumoEnergia = Double.parseDouble(campos[3].trim());
            Double fatorProdutividade = Double.parseDouble(campos[4].trim());
            HO ho = new HO(id, nome, consumoEnergia, fatorProdutividade);
            if (campos.length > LIMITE_FATOR_HO_CSV) {
                String fatorTipo = campos[7].trim();
                String fatorValorStr = campos[9].trim();
                if (!fatorTipo.isEmpty() && !fatorValorStr.isEmpty()) {
                    TipoFatorEmissaoEnum tipoFator = TipoFatorEmissaoEnum.valueOf(fatorTipo.toUpperCase(Locale.ROOT));
                    Double fatorValor = Double.parseDouble(fatorValorStr);
                    ho.setFatorEmissao(new FatorEmissao(tipoFator, fatorValor));
                }
            }
            return ho;
        } catch (RuntimeException ex) {
            throw new IllegalArgumentException("Não foi possível interpretar os campos do HO CSV.", ex);
        }
    }

    private HO parseHOFormatoCompacto(String... campos) {
        try {
            String id = campos[0].trim();
            String nome = campos[1].trim();
            Double consumoEnergia = Double.parseDouble(campos[2].trim());
            Double fatorProdutividade = Double.parseDouble(campos[3].trim());
            HO ho = new HO(id, nome, consumoEnergia, fatorProdutividade);
            if (campos.length >= CAMPOS_FORMATO_COMPACTO) {
                String fatorTipo = campos[6].trim();
                String fatorValorStr = campos[8].trim();
                if (!fatorTipo.isEmpty() && !fatorValorStr.isEmpty()) {
                    TipoFatorEmissaoEnum tipoFator = TipoFatorEmissaoEnum.valueOf(fatorTipo.toUpperCase(Locale.ROOT));
                    Double fatorValor = Double.parseDouble(fatorValorStr);
                    ho.setFatorEmissao(new FatorEmissao(tipoFator, fatorValor));
                }
            }
            return ho;
        } catch (RuntimeException ex) {
            throw new IllegalArgumentException("Não foi possível interpretar os campos compactos do HO.", ex);
        }
    }

    private FatorEmissao parseFatorFormatoCompleto(String... campos) {
        try {
            int id = Integer.parseInt(campos[3].trim());
            TipoFatorEmissaoEnum tipo = TipoFatorEmissaoEnum.valueOf(campos[15].trim().toUpperCase(Locale.ROOT));
            Double valor = Double.parseDouble(campos[16].trim());
            return new FatorEmissao(id, tipo, valor);
        } catch (RuntimeException ex) {
            throw new IllegalArgumentException("Não foi possível interpretar os campos do fator de emissão.", ex);
        }
    }

    private FatorEmissao parseFatorFormatoCSV(String... campos) {
        try {
            TipoFatorEmissaoEnum tipo = TipoFatorEmissaoEnum.valueOf(campos[2].trim().toUpperCase(Locale.ROOT));
            Double valor = Double.parseDouble(campos[4].trim());
            if (campos.length > 1 && isNumeric(campos[1])) {
                int id = Integer.parseInt(campos[1].trim());
                return new FatorEmissao(id, tipo, valor);
            }
            return new FatorEmissao(tipo, valor);
        } catch (RuntimeException ex) {
            throw new IllegalArgumentException("Não foi possível interpretar os campos do fator CSV.", ex);
        }
    }

    private ModoTransporteEnum parseModoTransporte(String valor) {
        if (valor == null) {
            throw new IllegalArgumentException("Modo de transporte inválido");
        }
        String normalizado = valor.trim().toUpperCase(Locale.ROOT);
        switch (normalizado) {
            case "RODOVIARIO":
            case "ROAD":
                return ModoTransporteEnum.RODOVIARIO;
            case "FERROVIARIO":
            case "RAIL":
                return ModoTransporteEnum.FERROVIARIO;
            case "MARITIMO":
            case "SEA":
                return ModoTransporteEnum.MARITIMO;
            case "AEREO":
            case "AIR":
                return ModoTransporteEnum.AEREO;
            default:
                return ModoTransporteEnum.valueOf(normalizado);
        }
    }

    private TipoCombustivelEnum parseTipoCombustivel(String valor) {
        if (valor == null) {
            throw new IllegalArgumentException("Tipo de combustível inválido");
        }
        String normalizado = valor.trim().toUpperCase(Locale.ROOT);
        switch (normalizado) {
            case "DIESEL":
                return TipoCombustivelEnum.DIESEL;
            case "ELETRICIDADE":
            case "ELECTRICITY":
                return TipoCombustivelEnum.ELETRICIDADE;
            case "GASOLINA":
            case "GASOLINE":
                return TipoCombustivelEnum.GASOLINA;
            case "QUEROSENE":
            case "KEROSENE":
            case "JETKEROSENE":
            case "JET-KEROSENE":
                return TipoCombustivelEnum.QUEROSENE;
            default:
                return TipoCombustivelEnum.valueOf(normalizado);
        }
    }
}
