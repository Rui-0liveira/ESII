package org.example;

import org.example.models.FatorEmissao;
import org.example.models.HO;
import org.example.models.TC;
import org.example.models.TO;
import org.example.services.Parser;
import org.junit.Before;
import org.junit.Test;

import java.util.Arrays;
import java.util.Collections;
import java.util.List;

import static org.junit.Assert.*;

/**
 * Testes unitários da classe {@link Parser}, de acordo com os casos TC039 a TC072.
 */
public class ParserTest {

    private static final String NOME_CADEIA = "Nome"; 
    private static final String DESC = "Descricao";
    private static final String TO_NOME = "Transporte Rodoviario";
    private static final String TO_TIPO = "TO";
    private static final String TO_VEICULO = "Camiao";
    private static final String TO_FATOR = "WTT";
    private static final String TO_MODO = "RODOVIARIO";
    private static final String TO_COMBUSTIVEL = "DIESEL";
    private static final String TO_DIST = "100";
    private static final String TO_FATORVAL = "0.8";
    private static final String TO_RET = "0.1";
    private static final String FATOR_VALOR = "0.6";
    private static final String HUB_PRINCIPAL = "Hub Principal";
    private static final String ELETRICIDADE = "ELETRICIDADE";
    private static final String HO_CONSUMO = "500.0";
    private static final String INVALIDO = "INVALIDO";

    private Parser parser;
    private List<String> dadosCadeiaValidos;
    private String nomeCadeiaValido;
    private String[] camposTOValidos;
    private String[] camposHOValidos;
    private String[] camposFatorValidos;

    /**
     * Configura dados reutilizados entre os testes.
     */
    @Before
    public void setUp() {
        parser = new Parser();
        nomeCadeiaValido = NOME_CADEIA;

        camposTOValidos = new String[]{
            "1", NOME_CADEIA, DESC, "1", TO_NOME, TO_TIPO, TO_MODO, "150.5", "20.0", TO_VEICULO, TO_COMBUSTIVEL, "0.85", "0.2", "0", "0", TO_FATOR, FATOR_VALOR
        };

        camposHOValidos = new String[]{
            "1", NOME_CADEIA, DESC, "2", "Hub Principal", "HO", "", "0", "0", "", "ELETRICIDADE", "1", "0", "500.0", "1.1", "ENERGIA", FATOR_VALOR
        };

        camposFatorValidos = new String[]{
            "1", NOME_CADEIA, DESC, "3", "Fator Eletrico", TO_FATOR, "", "0", "0", "", "ELETRICIDADE", "1", "0", "0", "0", TO_FATOR, FATOR_VALOR
        };

        dadosCadeiaValidos = Arrays.asList(
            montarLinha(camposTOValidos),
            montarLinha(camposHOValidos)
        );
    }

    private String montarLinha(String... campos) {
        return String.join(";", campos);
    }

    /**
     * TC039: Recebe uma lista válida e um nome da cadeia.
     * Resultado Esperado: A cadeia devolvida não é nula.
     */
    @Test
    public void TC039_parseCadeia_DadosValidos_CadeiaNaoNula() {
        TC cadeia = parser.parseCadeia(dadosCadeiaValidos, nomeCadeiaValido);
        assertNotNull("A cadeia devolvida não deve ser nula", cadeia);
    }

    /**
     * TC040: Recebe uma lista nula, mas um nome válido.
     * Resultado Esperado: Lança uma exceção NullPointerException.
     */
    @Test(expected = NullPointerException.class)
    public void TC040_parseCadeia_ListaNula_LancaNullPointerException() {
        parser.parseCadeia(null, nomeCadeiaValido);
    }

    /**
     * TC041: Recebe uma lista válida, mas um nome nulo.
     * Resultado Esperado: Lança uma exceção NullPointerException.
     */
    @Test(expected = NullPointerException.class)
    public void TC041_parseCadeia_NomeNulo_LancaNullPointerException() {
        parser.parseCadeia(dadosCadeiaValidos, null);
    }

    /**
     * TC042: Recebe uma lista vazia.
     * Resultado Esperado: Lança uma exceção IllegalArgumentException.
     */
    @Test(expected = IllegalArgumentException.class)
    public void TC042_parseCadeia_ListaVazia_LancaIllegalArgumentException() {
        parser.parseCadeia(Collections.emptyList(), nomeCadeiaValido);
    }

    /**
     * TC043: Recebe duas linhas TO com mesmo id e nome.
     * Resultado Esperado: Combina os fatores de emissão, mantendo apenas um TO na cadeia.
     */
    @Test
    public void TC043_parseCadeia_TOsRepetidos_CombinaQuantidadeFatores() {
        String[] to1 = new String[]{
            "1", NOME_CADEIA, DESC, "1", TO_NOME, TO_TIPO, TO_MODO, TO_DIST, "10", TO_VEICULO, TO_COMBUSTIVEL, TO_FATORVAL, TO_RET, "0", "0", TO_FATOR, "0.5"
        };
        String[] to2 = new String[]{
            "1", NOME_CADEIA, DESC, "1", TO_NOME, TO_TIPO, TO_MODO, TO_DIST, "10", TO_VEICULO, TO_COMBUSTIVEL, TO_FATORVAL, TO_RET, "0", "0", "TTW", "1.2"
        };
        List<String> linhas = Arrays.asList(montarLinha(to1), montarLinha(to2));
        TC cadeia = parser.parseCadeia(linhas, nomeCadeiaValido);
        assertEquals("Deve haver apenas um TO", 1, cadeia.getElementos().size());
    }

    /**
     * TC044: Recebe linhas válidas misturadas com linhas em branco e nulas.
     * Resultado Esperado: Apenas as linhas válidas são consideradas na cadeia.
     */
    @Test
    public void TC044_parseCadeia_LinhasBrancasOuNulas_SaoIgnoradas() {
        List<String> linhas = Arrays.asList(
            montarLinha(camposTOValidos),
            "   ",
            null,
            montarLinha(camposHOValidos)
        );
        TC cadeia = parser.parseCadeia(linhas, nomeCadeiaValido);
        assertEquals("Deve conter 2 elementos válidos", 2, cadeia.getElementos().size());
    }

    /**
     * TC045: Recebe apenas linhas vazias/nulas ou inválidas.
     * Resultado Esperado: Lança uma exceção IllegalArgumentException por não existir nenhum elemento válido.
     */
    @Test(expected = IllegalArgumentException.class)
    public void TC045_parseCadeia_NenhumElementoValido_LancaIllegalArgumentException() {
        List<String> linhas = Arrays.asList("", "   ", null);
        parser.parseCadeia(linhas, nomeCadeiaValido);
    }

    /**
     * TC046: Recebe um array válido.
     * Resultado Esperado: Retorna um objeto TO não nulo.
     */
    @Test
    public void TC046_parseTO_ArrayValido_NaoNulo() {
        TO to = parser.parseTO(camposTOValidos);
        assertNotNull("O objeto TO não deve ser nulo", to);
    }

    /**
     * TC047: Recebe um array inválido.
     * Resultado Esperado: Lança uma exceção IllegalArgumentException.
     */
    @Test(expected = IllegalArgumentException.class)
    public void TC047_parseTO_ArrayIncompleto_LancaIllegalArgumentException() {
        parser.parseTO("1", "TO invalido");
    }

    /**
     * TC048: Recebe um array nulo.
     * Resultado Esperado: Lança uma exceção NullPointerException.
     */
    @Test(expected = NullPointerException.class)
    public void TC048_parseTO_ArrayNulo_LancaNullPointerException() {
        parser.parseTO((String[]) null);
    }

    /**
     * TC049: Recebe um TO com valor numérico inválido.
     * Resultado Esperado: Lança uma exceção IllegalArgumentException.
     */
    @Test(expected = IllegalArgumentException.class)
    public void TC049_parseTO_ValorNumericoInvalido_LancaIllegalArgumentException() {
        String[] camposInvalidos = Arrays.copyOf(camposTOValidos, camposTOValidos.length);
        camposInvalidos[7] = "abc";
        parser.parseTO(camposInvalidos);
    }

    /**
     * TC050: Recebe um TO com modo de transporte inválido.
     * Resultado Esperado: Lança uma exceção IllegalArgumentException.
     */
    @Test(expected = IllegalArgumentException.class)
    public void TC050_parseTO_ModoTransporteInvalido_LancaIllegalArgumentException() {
        String[] camposInvalidos = Arrays.copyOf(camposTOValidos, camposTOValidos.length);
        camposInvalidos[6] = INVALIDO;
        parser.parseTO(camposInvalidos);
    }

    /**
     * TC051: Recebe um TO com tipo de combustível inválido.
     * Resultado Esperado: Lança uma exceção IllegalArgumentException.
     */
    @Test(expected = IllegalArgumentException.class)
    public void TC051_parseTO_TipoCombustivelInvalido_LancaIllegalArgumentException() {
        String[] camposInvalidos = Arrays.copyOf(camposTOValidos, camposTOValidos.length);
        camposInvalidos[10] = INVALIDO;
        parser.parseTO(camposInvalidos);
    }

    /**
     * TC052: Recebe um TO no formato CSV com campos válidos.
     * Resultado Esperado: O nome do TO é lido corretamente.
     */
    @Test
    public void TC052_parseTOFormatoCSV_CamposValidos_NomeCorreto() {
        String[] camposCSV = {TO_TIPO, "1", TO_NOME, TO_MODO, TO_DIST, "10", TO_VEICULO, TO_COMBUSTIVEL, TO_FATORVAL, TO_RET};
        TO to = parser.parseTO(camposCSV);
        assertEquals("Nome do TO no formato CSV incorreto", TO_NOME, to.getNome());
    }

    /**
     * TC053: Recebe um TO no formato compacto com dados inválidos.
     * Resultado Esperado: Lança uma exceção IllegalArgumentException.
     */
    @Test(expected = IllegalArgumentException.class)
    public void TC053_parseTO_FormatoCompactoInvalido_LancaIllegalArgumentException() {
        String[] camposCompacto = {TO_TIPO, "1", TO_NOME, TO_MODO, TO_DIST, "10", TO_VEICULO, TO_COMBUSTIVEL, TO_FATORVAL};
        parser.parseTO(camposCompacto);
    }

    /**
     * TC054: Recebe um array válido.
     * Resultado Esperado: Retorna um objeto HO não nulo.
     */
    @Test
    public void TC054_parseHO_ArrayValido_NaoNulo() {
        HO ho = parser.parseHO(camposHOValidos);
        assertNotNull("O objeto HO não deve ser nulo", ho);
    }

    /**
     * TC055: Recebe um array inválido.
     * Resultado Esperado: Lança uma exceção IllegalArgumentException.
     */
    @Test(expected = IllegalArgumentException.class)
    public void TC055_parseHO_ArrayIncompleto_LancaIllegalArgumentException() {
        parser.parseHO("2", "HO invalido", "100.0");
    }

    /**
     * TC056: Recebe um array nulo.
     * Resultado Esperado: Lança uma exceção NullPointerException.
     */
    @Test(expected = NullPointerException.class)
    public void TC056_parseHO_ArrayNulo_LancaNullPointerException() {
        parser.parseHO((String[]) null);
    }

    /**
     * TC057: Recebe um HO no formato CSV com dados inválidos.
     * Resultado Esperado: Lança uma exceção IllegalArgumentException.
     */
    @Test(expected = IllegalArgumentException.class)
    public void TC057_parseHO_FormatoCSVInvalido_LancaIllegalArgumentException() {
        String[] camposCSV = {"HO", "2", HUB_PRINCIPAL, "", "0", "0", "", ELETRICIDADE, "1", "500.0"};
        parser.parseHO(camposCSV);
    }

    /**
     * TC058: Recebe um HO no formato compacto com dados inválidos.
     * Resultado Esperado: Lança uma exceção IllegalArgumentException.
     */
    @Test(expected = IllegalArgumentException.class)
    public void TC058_parseHO_FormatoCompactoInvalido_LancaIllegalArgumentException() {
        String[] camposCompacto = {"HO", "2", HUB_PRINCIPAL, "", "0", "0", "", ELETRICIDADE, "1"};
        parser.parseHO(camposCompacto);
    }

    /**
     * TC059: Recebe um array válido.
     * Resultado Esperado: Retorna um fator de emissão não nulo.
     */
    @Test
    public void TC059_parseFator_ArrayValido_NaoNulo() {
        FatorEmissao fator = parser.parseFator(camposFatorValidos);
        assertNotNull("O fator de emissão não deve ser nulo", fator);
    }

    /**
     * TC060: Recebe um array inválido.
     * Resultado Esperado: Lança uma exceção IllegalArgumentException.
     */
    @Test(expected = IllegalArgumentException.class)
    public void TC060_parseFator_ArrayIncompleto_LancaIllegalArgumentException() {
        parser.parseFator("3", "Fator incompleto");
    }

    /**
     * TC061: Recebe um array nulo.
     * Resultado Esperado: Lança uma exceção NullPointerException.
     */
    @Test(expected = NullPointerException.class)
    public void TC061_parseFator_ArrayNulo_LancaNullPointerException() {
        parser.parseFator((String[]) null);
    }

    /**
     * TC062: Recebe um fator de emissão com tipo inválido.
     * Resultado Esperado: Lança uma exceção IllegalArgumentException.
     */
    @Test(expected = IllegalArgumentException.class)
    public void TC062_parseFator_TipoInvalido_LancaIllegalArgumentException() {
        String[] camposInvalidos = Arrays.copyOf(camposFatorValidos, camposFatorValidos.length);
        camposInvalidos[15] = INVALIDO;
        parser.parseFator(camposInvalidos);
    }

    /**
     * TC063: Recebe um fator de emissão no formato CSV com campos válidos.
     * Resultado Esperado: O tipo do fator é lido corretamente.
     */
    @Test
    public void TC063_parseFatorFormatoCSV_CamposValidos_TipoCorreto() {
        String[] camposCSV = {"Fator", "3", TO_FATOR, ELETRICIDADE, FATOR_VALOR};
        FatorEmissao fator = parser.parseFator(camposCSV);
        assertEquals("Tipo do fator no formato CSV incorreto", TO_FATOR, fator.getTipo().name());
    }

    /**
     * TC064: Recebe um fator de emissão no formato completo com campos extra.
     * Resultado Esperado: Lança uma exceção IllegalArgumentException.
     */
    @Test(expected = IllegalArgumentException.class)
    public void TC064_parseFator_FormatoCompletoInvalido_LancaIllegalArgumentException() {
        String[] camposCompleto = {"Fator", "3", TO_FATOR, ELETRICIDADE, FATOR_VALOR, "extra1", "extra2", "extra3", "extra4", "extra5", "extra6", "extra7", "extra8", "extra9", "extra10", "extra11", "extra12"};
        parser.parseFator(camposCompleto);
    }

    /**
     * TC065: Recebe um HO no formato compacto com dados válidos.
     * Resultado Esperado: Retorna um HO não nulo.
     */
    @Test
    public void TC065_parseHOFormatoCompacto_CamposValidos_NaoNulo() {
        String[] camposCompacto = {"2", HUB_PRINCIPAL, HO_CONSUMO, "1.1", "0", "0", "ENERGIA", "0", FATOR_VALOR};
        HO ho = parser.parseHOFormatoCompacto(camposCompacto);
        assertNotNull("O objeto HO não deve ser nulo no formato compacto", ho);
    }

    /**
     * TC066: Recebe um HO no formato compacto com dados inválidos.
     * Resultado Esperado: Lança uma exceção IllegalArgumentException.
     */
    @Test(expected = IllegalArgumentException.class)
    public void TC066_parseHOFormatoCompacto_CamposInvalidos_LancaIllegalArgumentException() {
        String[] camposCompacto = {"HO", "2"};
        parser.parseHOFormatoCompacto(camposCompacto);
    }

    /**
     * TC067: Recebe um TO no formato compacto com dados válidos.
     * Resultado Esperado: Retorna um TO não nulo.
     */
    @Test
    public void TC067_parseTOFormatoCompacto_CamposValidos_NaoNulo() {
        String[] camposCompacto = {"1", TO_NOME, TO_MODO, TO_DIST, "10", TO_VEICULO, TO_COMBUSTIVEL, TO_FATORVAL, TO_RET};
        TO to = parser.parseTOFormatoCompacto(camposCompacto);
        assertNotNull("O objeto TO não deve ser nulo no formato compacto", to);
    }

    /**
     * TC068: Recebe um TO no formato compacto com dados inválidos.
     * Resultado Esperado: Lança uma exceção IllegalArgumentException.
     */
    @Test(expected = IllegalArgumentException.class)
    public void TC068_parseTOFormatoCompacto_CamposInvalidos_LancaIllegalArgumentException() {
        String[] camposCompacto = {TO_TIPO, "1"};
        parser.parseTOFormatoCompacto(camposCompacto);
    }

    /**
     * TC069: Recebe um tipo de combustível inválido.
     * Resultado Esperado: Lança uma exceção IllegalArgumentException.
     */
    @Test(expected = IllegalArgumentException.class)
    public void TC069_parseTipoCombustivel_ValorInvalido_LancaIllegalArgumentException() {
        parser.parseTipoCombustivel("INVALIDO");
    }

    /**
     * TC070: Recebe um modo de transporte inválido.
     * Resultado Esperado: Lança uma exceção IllegalArgumentException.
     */
    @Test(expected = IllegalArgumentException.class)
    public void TC070_parseModoTransporte_ValorInvalido_LancaIllegalArgumentException() {
        parser.parseModoTransporte("INVALIDO");
    }

    /**
     * TC071: Recebe um tipo de registro válido.
     * Resultado Esperado: Retorna o tipo de registro correspondente.
     */
    @Test
    public void TC071_identificarTipoRegistro_ValorValido_RetornaTipo() {
        assertEquals("Tipo de registro não corresponde ao esperado", TO_TIPO, parser.identificarTipoRegistro("TO"));
    }

    /**
     * TC072: Recebe um tipo de registro inválido.
     * Resultado Esperado: Retorna uma string vazia.
     */
    @Test
    public void TC072_identificarTipoRegistro_ValorInvalido_RetornaStringVazia() {
        String tipo = parser.identificarTipoRegistro(INVALIDO);
        assertEquals("Tipo de registro inválido deve retornar vazio", "", tipo);
    }
}
