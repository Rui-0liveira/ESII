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

        List<TCE> elementos = new ArrayList<>();
        for (String linha : data) {
            if (linha == null || linha.trim().isEmpty()) {
                continue;
            }

            String[] tokens = sanitizeTokens(linha.split(DELIMITADOR));
            if (tokens.length == 0) {
                continue;
            }

            String tipo = tokens[0].toUpperCase(Locale.ROOT);
            String[] campos = Arrays.copyOfRange(tokens, 1, tokens.length);

            switch (tipo) {
                case TOKEN_TO:
                    elementos.add(parseTO(campos));
                    break;
                case TOKEN_HO:
                    elementos.add(parseHO(campos));
                    break;
                default:
                    throw new IllegalArgumentException("Tipo de elemento desconhecido: " + tipo);
            }
        }

        if (elementos.isEmpty()) {
            throw new IllegalArgumentException("Nenhum elemento válido foi encontrado.");
        }

        TC cadeia = new TC(0, nome, "Cadeia importada: " + nome);
        cadeia.setElementos(elementos);
        return cadeia;
    }

    @Override
    public TO parseTO(String[] campos) throws IllegalArgumentException, NullPointerException {
        if (campos == null) {
            throw new NullPointerException("Os campos do TO não podem ser nulos.");
        }
        if (campos.length < CAMPOS_MIN_TO) {
            throw new IllegalArgumentException("O TO necessita de 9 campos.");
        }

        try {
            int id = Integer.parseInt(campos[0].trim());
            String nome = campos[1].trim();
            ModoTransporteEnum modo = ModoTransporteEnum.valueOf(campos[2].trim().toUpperCase(Locale.ROOT));
            Double distancia = Double.parseDouble(campos[3].trim());
            Double carga = Double.parseDouble(campos[4].trim());
            String tipoVeiculo = campos[5].trim();
            TipoCombustivelEnum combustivel = TipoCombustivelEnum.valueOf(campos[6].trim().toUpperCase(Locale.ROOT));
            Double fatorCarga = Double.parseDouble(campos[7].trim());
            Double fatorRetornoVazio = Double.parseDouble(campos[8].trim());

            return new TO(id, nome, modo, distancia, carga, tipoVeiculo, combustivel, fatorCarga, fatorRetornoVazio);
        } catch (RuntimeException ex) {
            throw new IllegalArgumentException("Não foi possível interpretar os campos do TO.", ex);
        }
    }

    @Override
    public HO parseHO(String[] campos) throws IllegalArgumentException, NullPointerException {
        if (campos == null) {
            throw new NullPointerException("Os campos do HO não podem ser nulos.");
        }
        if (campos.length < CAMPOS_MIN_HO) {
            throw new IllegalArgumentException("O HO necessita de pelo menos 9 campos.");
        }

        try {
            int id = Integer.parseInt(campos[0].trim());
            String nome = campos[1].trim();
            Double consumoEnergia = Double.parseDouble(campos[2].trim());
            Double fatorProdutividade = Double.parseDouble(campos[3].trim());
            String[] camposFator = Arrays.copyOfRange(campos, INDICE_INICIO_FATOR, campos.length);
            FatorEmissao fatorEmissao = parseFator(camposFator);

            HO ho = new HO(id, nome, consumoEnergia, fatorProdutividade);
            ho.setFatorEmissao(Arrays.asList(fatorEmissao));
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
            int id = Integer.parseInt(campos[0].trim());
            String nome = campos[1].trim();
            TipoFatorEmissaoEnum tipo = TipoFatorEmissaoEnum.valueOf(campos[2].trim().toUpperCase(Locale.ROOT));
            String combustivelOuEnergia = campos[3].trim();
            Double valor = Double.parseDouble(campos[4].trim());
            return new FatorEmissao(id, nome, tipo, combustivelOuEnergia, valor);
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
