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
 * Testes unitários da classe {@link Parser}, de acordo com os casos TC039 a TC099.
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
     * TC040: Recebe uma lista válida e um nome da cadeia.
     * Resultado Esperado: O nome da cadeia corresponde ao esperado.
     */
    @Test
    public void TC040_parseCadeia_DadosValidos_NomeCorreto() {
        TC cadeia = parser.parseCadeia(dadosCadeiaValidos, nomeCadeiaValido);
        assertEquals("O nome da cadeia não corresponde ao esperado", nomeCadeiaValido, cadeia.getNome());
    }

    /**
     * TC041: Recebe uma lista válida e um nome da cadeia.
     * Resultado Esperado: A cadeia contém exatamente 2 elementos.
     */
    @Test
    public void TC041_parseCadeia_DadosValidos_NumeroElementosCorreto() {
        TC cadeia = parser.parseCadeia(dadosCadeiaValidos, nomeCadeiaValido);
        assertEquals("A cadeia deve conter 2 elementos", 2, cadeia.getElementos().size());
    }

    /**
     * TC042: Recebe uma lista válida e um nome da cadeia.
     * Resultado Esperado: O primeiro elemento é uma operação de transporte (TO).
     */
    @Test
    public void TC042_parseCadeia_DadosValidos_PrimeiroElementoEhTO() {
        TC cadeia = parser.parseCadeia(dadosCadeiaValidos, nomeCadeiaValido);
        assertTrue("O primeiro elemento da cadeia deve ser um TO", cadeia.getElementos().get(0) instanceof TO);
    }

    /**
     * TC043: Recebe uma lista válida e um nome da cadeia.
     * Resultado Esperado: O segundo elemento é uma operação em hubs (HO).
     */
    @Test
    public void TC043_parseCadeia_DadosValidos_SegundoElementoEhHO() {
        TC cadeia = parser.parseCadeia(dadosCadeiaValidos, nomeCadeiaValido);
        assertTrue("O segundo elemento da cadeia deve ser um HO", cadeia.getElementos().get(1) instanceof HO);
    }

    /**
     * TC044: Recebe uma lista nula, mas um nome válido.
     * Resultado Esperado: Lança uma exceção NullPointerException.
     */
    @Test(expected = NullPointerException.class)
    public void TC044_parseCadeia_ListaNula_LancaNullPointerException() {
        parser.parseCadeia(null, nomeCadeiaValido);
    }

    /**
     * TC045: Recebe uma lista válida, mas um nome nulo.
     * Resultado Esperado: Lança uma exceção NullPointerException.
     */
    @Test(expected = NullPointerException.class)
    public void TC045_parseCadeia_NomeNulo_LancaNullPointerException() {
        parser.parseCadeia(dadosCadeiaValidos, null);
    }

    /**
     * TC046: Recebe uma lista vazia.
     * Resultado Esperado: Lança uma exceção IllegalArgumentException.
     */
    @Test(expected = IllegalArgumentException.class)
    public void TC046_parseCadeia_ListaVazia_LancaIllegalArgumentException() {
        parser.parseCadeia(Collections.emptyList(), nomeCadeiaValido);
    }

    /**
     * TC047: Recebe um array válido.
     * Resultado Esperado: Retorna um objeto TO não nulo.
     */
    @Test
    public void TC047_parseTO_ArrayValido_NaoNulo() {
        TO to = parser.parseTO(camposTOValidos);
        assertNotNull("O objeto TO não deve ser nulo", to);
    }

    /**
     * TC048: Recebe um array válido.
     * Resultado Esperado: O id do TO corresponde ao esperado.
     */
    @Test
    public void TC048_parseTO_ArrayValido_IdCorreto() {
        TO to = parser.parseTO(camposTOValidos);
        assertEquals("O id do TO não corresponde ao esperado", "1", to.getId());
    }

    /**
     * TC049: Recebe um array válido.
     * Resultado Esperado: O nome do TO corresponde ao esperado.
     */
    @Test
    public void TC049_parseTO_ArrayValido_NomeCorreto() {
        TO to = parser.parseTO(camposTOValidos);
        assertEquals("O nome do TO não corresponde ao esperado", "Transporte Rodoviario", to.getNome());
    }

    /**
     * TC050: Recebe um array válido.
     * Resultado Esperado: O tipo de veículo do TO corresponde ao esperado.
     */
    @Test
    public void TC050_parseTO_ArrayValido_TipoVeiculoCorreto() {
        TO to = parser.parseTO(camposTOValidos);
        assertEquals("O tipo de veículo não corresponde ao esperado", "Camiao", to.getTipoVeiculo());
    }

    /**
     * TC051: Recebe um array válido.
     * Resultado Esperado: A distância do TO corresponde ao esperado.
     */
    @Test
    public void TC051_parseTO_ArrayValido_DistanciaCorreta() {
        TO to = parser.parseTO(camposTOValidos);
        assertEquals("A distância não corresponde ao esperado", Double.valueOf(150.5), to.getDistancia());
    }

    /**
     * TC052: Recebe um array válido.
     * Resultado Esperado: A carga do TO corresponde ao esperado.
     */
    @Test
    public void TC052_parseTO_ArrayValido_CargaCorreta() {
        TO to = parser.parseTO(camposTOValidos);
        assertEquals("A carga não corresponde ao esperado", Double.valueOf(20.0), to.getCarga());
    }

    /**
     * TC053: Recebe um array válido.
     * Resultado Esperado: O fator de carga do TO corresponde ao esperado.
     */
    @Test
    public void TC053_parseTO_ArrayValido_FatorCargaCorreto() {
        TO to = parser.parseTO(camposTOValidos);
        assertEquals("O fator de carga não corresponde ao esperado", Double.valueOf(0.85), to.getFatorCarga());
    }

    /**
     * TC054: Recebe um array válido.
     * Resultado Esperado: O fator de retorno vazio do TO corresponde ao esperado.
     */
    @Test
    public void TC054_parseTO_ArrayValido_FatorRetornoCorreto() {
        TO to = parser.parseTO(camposTOValidos);
        assertEquals("O fator de retorno vazio não corresponde ao esperado", Double.valueOf(0.2), to.getFatorRetornoVazio());
    }

    /**
     * TC055: Recebe um array inválido.
     * Resultado Esperado: Lança uma exceção IllegalArgumentException.
     */
    @Test(expected = IllegalArgumentException.class)
    public void TC055_parseTO_ArrayIncompleto_LancaIllegalArgumentException() {
        parser.parseTO("1", "TO invalido");
    }

    /**
     * TC056: Recebe um array nulo.
     * Resultado Esperado: Lança uma exceção NullPointerException.
     */
    @Test(expected = NullPointerException.class)
    public void TC056_parseTO_ArrayNulo_LancaNullPointerException() {
        parser.parseTO((String[]) null);
    }

    /**
     * TC057: Recebe um array válido.
     * Resultado Esperado: Retorna um objeto HO não nulo.
     */
    @Test
    public void TC057_parseHO_ArrayValido_NaoNulo() {
        HO ho = parser.parseHO(camposHOValidos);
        assertNotNull("O objeto HO não deve ser nulo", ho);
    }

    /**
     * TC058: Recebe um array válido.
     * Resultado Esperado: O id do HO corresponde ao esperado.
     */
    @Test
    public void TC058_parseHO_ArrayValido_IdCorreto() {
        HO ho = parser.parseHO(camposHOValidos);
        assertEquals("O id do HO não corresponde ao esperado", "2", ho.getId());
    }

    /**
     * TC059: Recebe um array válido.
     * Resultado Esperado: O nome do HO corresponde ao esperado.
     */
    @Test
    public void TC059_parseHO_ArrayValido_NomeCorreto() {
        HO ho = parser.parseHO(camposHOValidos);
        assertEquals("O nome do HO não corresponde ao esperado", "Hub Principal", ho.getNome());
    }

    /**
     * TC060: Recebe um array válido.
     * Resultado Esperado: O consumo de energia do HO corresponde ao esperado.
     */
    @Test
    public void TC060_parseHO_ArrayValido_ConsumoCorreto() {
        HO ho = parser.parseHO(camposHOValidos);
        assertEquals("O consumo de energia não corresponde ao esperado", Double.valueOf(500.0), ho.getConsumoEnergia());
    }

    /**
     * TC061: Recebe um array válido.
     * Resultado Esperado: O fator de produtividade do HO corresponde ao esperado.
     */
    @Test
    public void TC061_parseHO_ArrayValido_FatorProdutividadeCorreto() {
        HO ho = parser.parseHO(camposHOValidos);
        assertEquals("O fator de produtividade não corresponde ao esperado", Double.valueOf(1.1), ho.getFatorProdutividade());
    }

    /**
     * TC062: Recebe um array válido.
     * Resultado Esperado: O HO possui um fator de emissão associado.
     */
    @Test
    public void TC062_parseHO_ArrayValido_FatorEmissaoNaoNulo() {
        HO ho = parser.parseHO(camposHOValidos);
        boolean fatoresValidos = ho.getFatorEmissao() != null;
        assertTrue("O fator de emissão deve estar presente", fatoresValidos);
    }

    /**
     * TC063: Recebe um array válido.
     * Resultado Esperado: O valor do fator de emissão do HO corresponde ao esperado.
     */
    @Test
    public void TC063_parseHO_ArrayValido_FatorEmissaoValorCorreto() {
        HO ho = parser.parseHO(camposHOValidos);
        assertEquals("O valor do fator de emissão não corresponde ao esperado", Double.valueOf(FATOR_VALOR), ho.getFatorEmissao().getValor());
    }

    /**
     * TC064: Recebe um array inválido.
     * Resultado Esperado: Lança uma exceção IllegalArgumentException.
     */
    @Test(expected = IllegalArgumentException.class)
    public void TC064_parseHO_ArrayIncompleto_LancaIllegalArgumentException() {
        parser.parseHO("2", "HO invalido", "100.0");
    }

    /**
     * TC065: Recebe um array nulo.
     * Resultado Esperado: Lança uma exceção NullPointerException.
     */
    @Test(expected = NullPointerException.class)
    public void TC065_parseHO_ArrayNulo_LancaNullPointerException() {
        parser.parseHO((String[]) null);
    }

    /**
     * TC066: Recebe um array válido.
     * Resultado Esperado: Retorna um fator de emissão não nulo.
     */
    @Test
    public void TC066_parseFator_ArrayValido_NaoNulo() {
        FatorEmissao fator = parser.parseFator(camposFatorValidos);
        assertNotNull("O fator de emissão não deve ser nulo", fator);
    }

    /**
     * TC067: Recebe um array válido.
     * Resultado Esperado: O id do fator de emissão corresponde ao esperado.
     */
    @Test
    public void TC067_parseFator_ArrayValido_IdCorreto() {
        FatorEmissao fator = parser.parseFator(camposFatorValidos);
        assertEquals("O id do fator de emissão não corresponde ao esperado", 3, fator.getId());
    }

    /**
     * TC068: Recebe um array válido.
     * Resultado Esperado: O valor do fator de emissão corresponde ao esperado.
     */
    @Test
    public void TC068_parseFator_ArrayValido_ValorCorreto() {
        FatorEmissao fator = parser.parseFator(camposFatorValidos);
        assertEquals("O valor do fator de emissão não corresponde ao esperado", Double.valueOf(FATOR_VALOR), fator.getValor());
    }

    /**
     * TC069: Recebe um array inválido.
     * Resultado Esperado: Lança uma exceção IllegalArgumentException.
     */
    @Test(expected = IllegalArgumentException.class)
    public void TC069_parseFator_ArrayIncompleto_LancaIllegalArgumentException() {
        parser.parseFator("3", "Fator incompleto");
    }

    /**
     * TC070: Recebe um array nulo.
     * Resultado Esperado: Lança uma exceção NullPointerException.
     */
    @Test(expected = NullPointerException.class)
    public void TC070_parseFator_ArrayNulo_LancaNullPointerException() {
        parser.parseFator((String[]) null);
    }

    /**
     * TC071: Recebe duas linhas TO com mesmo id e nome.
     * Resultado Esperado: Combina os fatores de emissão, mantendo apenas um TO na cadeia.
     */
    @Test
    public void TC071_parseCadeia_TOsRepetidos_CombinaQuantidadeFatores() {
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
     * TC072: Recebe duas linhas TO com mesmo id e nome.
     * Resultado Esperado: O TO resultante contém a lista combinada de fatores de emissão.
     */
    @Test
    public void TC072_parseCadeia_TOsRepetidos_CombinaListaFatores() {
        String[] to1 = new String[]{
            "1", NOME_CADEIA, DESC, "1", TO_NOME, TO_TIPO, TO_MODO, TO_DIST, "10", TO_VEICULO, TO_COMBUSTIVEL, TO_FATORVAL, TO_RET, "0", "0", TO_FATOR, "0.5"
        };
        String[] to2 = new String[]{
            "1", NOME_CADEIA, DESC, "1", TO_NOME, TO_TIPO, TO_MODO, TO_DIST, "10", TO_VEICULO, TO_COMBUSTIVEL, TO_FATORVAL, TO_RET, "0", "0", "TTW", "1.2"
        };
        List<String> linhas = Arrays.asList(montarLinha(to1), montarLinha(to2));
        TC cadeia = parser.parseCadeia(linhas, nomeCadeiaValido);
        assertEquals("Deve combinar 2 fatores de emissão", 2, ((TO) cadeia.getElementos().get(0)).getFatoresEmissao().size());
    }

    /**
     * TC073: Recebe linhas válidas misturadas com linhas em branco e nulas.
     * Resultado Esperado: Apenas as linhas válidas são consideradas na cadeia.
     */
    @Test
    public void TC073_parseCadeia_LinhasBrancasOuNulas_SaoIgnoradas() {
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
     * TC074: Recebe um TO com valor numérico inválido.
     * Resultado Esperado: Lança uma exceção IllegalArgumentException.
     */
    @Test(expected = IllegalArgumentException.class)
    public void TC074_parseTO_ValorNumericoInvalido_LancaIllegalArgumentException() {
        String[] camposInvalidos = Arrays.copyOf(camposTOValidos, camposTOValidos.length);
        camposInvalidos[7] = "abc";
        parser.parseTO(camposInvalidos);
    }

    /**
     * TC075: Recebe um TO com modo de transporte inválido.
     * Resultado Esperado: Lança uma exceção IllegalArgumentException.
     */
    @Test(expected = IllegalArgumentException.class)
    public void TC075_parseTO_ModoTransporteInvalido_LancaIllegalArgumentException() {
        String[] camposInvalidos = Arrays.copyOf(camposTOValidos, camposTOValidos.length);
        camposInvalidos[6] = INVALIDO;
        parser.parseTO(camposInvalidos);
    }

    /**
     * TC076: Recebe um TO com tipo de combustível inválido.
     * Resultado Esperado: Lança uma exceção IllegalArgumentException.
     */
    @Test(expected = IllegalArgumentException.class)
    public void TC076_parseTO_TipoCombustivelInvalido_LancaIllegalArgumentException() {
        String[] camposInvalidos = Arrays.copyOf(camposTOValidos, camposTOValidos.length);
        camposInvalidos[10] = INVALIDO;
        parser.parseTO(camposInvalidos);
    }

    /**
     * TC077: Recebe um fator de emissão com tipo inválido.
     * Resultado Esperado: Lança uma exceção IllegalArgumentException.
     */
    @Test(expected = IllegalArgumentException.class)
    public void TC077_parseFator_TipoInvalido_LancaIllegalArgumentException() {
        String[] camposInvalidos = Arrays.copyOf(camposFatorValidos, camposFatorValidos.length);
        camposInvalidos[15] = INVALIDO;
        parser.parseFator(camposInvalidos);
    }

    /**
     * TC078: Recebe apenas linhas vazias/nulas ou inválidas.
     * Resultado Esperado: Lança uma exceção IllegalArgumentException por não existir nenhum elemento válido.
     */
    @Test(expected = IllegalArgumentException.class)
    public void TC078_parseCadeia_NenhumElementoValido_LancaIllegalArgumentException() {
        List<String> linhas = Arrays.asList("", "   ", null);
        parser.parseCadeia(linhas, nomeCadeiaValido);
    }

    /**
     * TC079: Recebe um TO no formato CSV com campos válidos.
     * Resultado Esperado: O nome do TO é lido corretamente.
     */
    @Test
    public void TC079_parseTOFormatoCSV_CamposValidos_NomeCorreto() {
        String[] camposCSV = {TO_TIPO, "1", TO_NOME, TO_MODO, TO_DIST, "10", TO_VEICULO, TO_COMBUSTIVEL, TO_FATORVAL, TO_RET};
        TO to = parser.parseTO(camposCSV);
        assertEquals("Nome do TO no formato CSV incorreto", TO_NOME, to.getNome());
    }
    /**
     * TC080: Recebe um TO no formato CSV com campos válidos.
     * Resultado Esperado: O modo de transporte do TO é lido corretamente.
     */
    @Test
    public void TC080_parseTOFormatoCSV_CamposValidos_ModoCorreto() {
        String[] camposCSV = {TO_TIPO, "1", TO_NOME, TO_MODO, TO_DIST, "10", TO_VEICULO, TO_COMBUSTIVEL, TO_FATORVAL, TO_RET};
        TO to = parser.parseTO(camposCSV);
        assertEquals("Modo do TO no formato CSV incorreto", TO_MODO, to.getModoTransporte().name());
    }
    /**
     * TC081: Recebe um TO no formato CSV com campos válidos.
     * Resultado Esperado: A distância do TO é lida corretamente.
     */
    @Test
    public void TC081_parseTOFormatoCSV_CamposValidos_DistanciaCorreta() {
        String[] camposCSV = {TO_TIPO, "1", TO_NOME, TO_MODO, TO_DIST, "10", TO_VEICULO, TO_COMBUSTIVEL, TO_FATORVAL, TO_RET};
        TO to = parser.parseTO(camposCSV);
        assertEquals("Distância do TO no formato CSV incorreta", Double.valueOf(TO_DIST), to.getDistancia());
    }

    /**
     * TC082: Recebe um TO no formato compacto com dados inválidos.
     * Resultado Esperado: Lança uma exceção IllegalArgumentException.
     */
    @Test(expected = IllegalArgumentException.class)
    public void TC082_parseTO_FormatoCompactoInvalido_LancaIllegalArgumentException() {
        // O formato compacto precisa ter pelo menos 9 campos, mas o parser pode exigir campos específicos.
        // Se o parser não suportar, o teste espera IllegalArgumentException.
        String[] camposCompacto = {TO_TIPO, "1", TO_NOME, TO_MODO, TO_DIST, "10", TO_VEICULO, TO_COMBUSTIVEL, TO_FATORVAL};
        parser.parseTO(camposCompacto);
    }

    /**
     * TC083: Recebe um HO no formato CSV com dados inválidos.
     * Resultado Esperado: Lança uma exceção IllegalArgumentException.
     */
    @Test(expected = IllegalArgumentException.class)
    public void TC083_parseHO_FormatoCSVInvalido_LancaIllegalArgumentException() {
        // O formato CSV para HO pode não ser suportado pelo parser, então espera IllegalArgumentException.
        String[] camposCSV = {"HO", "2", HUB_PRINCIPAL, "", "0", "0", "", ELETRICIDADE, "1", "500.0"};
        parser.parseHO(camposCSV);
    }

    /**
     * TC084: Recebe um HO no formato compacto com dados inválidos.
     * Resultado Esperado: Lança uma exceção IllegalArgumentException.
     */
    @Test(expected = IllegalArgumentException.class)
    public void TC084_parseHO_FormatoCompactoInvalido_LancaIllegalArgumentException() {
        String[] camposCompacto = {"HO", "2", HUB_PRINCIPAL, "", "0", "0", "", ELETRICIDADE, "1"};
        parser.parseHO(camposCompacto);
    }

    /**
     * TC085: Recebe um fator de emissão no formato CSV com campos válidos.
     * Resultado Esperado: O tipo do fator é lido corretamente.
     */
    @Test
    public void TC085_parseFatorFormatoCSV_CamposValidos_TipoCorreto() {
        String[] camposCSV = {"Fator", "3", TO_FATOR, ELETRICIDADE, FATOR_VALOR};
        FatorEmissao fator = parser.parseFator(camposCSV);
        assertEquals("Tipo do fator no formato CSV incorreto", TO_FATOR, fator.getTipo().name());
    }

    /**
     * TC086: Recebe um fator de emissão no formato CSV com campos válidos.
     * Resultado Esperado: O valor do fator é lido corretamente.
     */
    @Test
    public void TC086_parseFatorFormatoCSV_CamposValidos_ValorCorreto() {
        String[] camposCSV = {"Fator", "3", TO_FATOR, ELETRICIDADE, FATOR_VALOR};
        FatorEmissao fator = parser.parseFator(camposCSV);
        assertEquals("Valor do fator no formato CSV incorreto", Double.valueOf(FATOR_VALOR), fator.getValor());
    }

    /**
     * TC087: Recebe um fator de emissão no formato completo com campos extra.
     * Resultado Esperado: Lança uma exceção IllegalArgumentException.
     */
    @Test(expected = IllegalArgumentException.class)
    public void TC087_parseFator_FormatoCompletoInvalido_LancaIllegalArgumentException() {
        String[] camposCompleto = {"Fator", "3", TO_FATOR, ELETRICIDADE, FATOR_VALOR, "extra1", "extra2", "extra3", "extra4", "extra5", "extra6", "extra7", "extra8", "extra9", "extra10", "extra11", "extra12"};
        parser.parseFator(camposCompleto);
    }

    /**
     * TC088: Recebe um HO no formato compacto com dados válidos.
     * Resultado Esperado: Retorna um HO não nulo.
     */
    @Test
    public void TC088_parseHOFormatoCompacto_CamposValidos_NaoNulo() {
        String[] camposCompacto = {"2", HUB_PRINCIPAL, HO_CONSUMO, "1.1", "0", "0", "ENERGIA", "0", FATOR_VALOR};
        HO ho = parser.parseHOFormatoCompacto(camposCompacto);
        assertNotNull("O objeto HO não deve ser nulo no formato compacto", ho);
    }
    /**
     * TC089: Recebe um HO no formato compacto com dados válidos.
     * Resultado Esperado: O nome do HO corresponde ao esperado.
     */
    @Test
    public void TC089_parseHOFormatoCompacto_CamposValidos_NomeCorreto() {
        String[] camposCompacto = {"2", HUB_PRINCIPAL, HO_CONSUMO, "1.1", "0", "0", "ENERGIA", "0", FATOR_VALOR};
        HO ho = parser.parseHOFormatoCompacto(camposCompacto);
        assertEquals("O nome do HO não corresponde ao esperado no formato compacto", HUB_PRINCIPAL, ho.getNome());
    }

    /**
     * TC090: Recebe um HO no formato compacto com dados inválidos.
     * Resultado Esperado: Lança uma exceção IllegalArgumentException.
     */
    @Test(expected = IllegalArgumentException.class)
    public void TC090_parseHOFormatoCompacto_CamposInvalidos_LancaIllegalArgumentException() {
        String[] camposCompacto = {"HO", "2"};
        parser.parseHOFormatoCompacto(camposCompacto);
    }

    /**
     * TC091: Recebe um TO no formato compacto com dados válidos.
     * Resultado Esperado: Retorna um TO não nulo.
     */
    @Test
    public void TC091_parseTOFormatoCompacto_CamposValidos_NaoNulo() {
        String[] camposCompacto = {"1", TO_NOME, TO_MODO, TO_DIST, "10", TO_VEICULO, TO_COMBUSTIVEL, TO_FATORVAL, TO_RET};
        TO to = parser.parseTOFormatoCompacto(camposCompacto);
        assertNotNull("O objeto TO não deve ser nulo no formato compacto", to);
    }
    /**
     * TC092: Recebe um TO no formato compacto com dados válidos.
     * Resultado Esperado: O nome do TO corresponde ao esperado.
     */
    @Test
    public void TC092_parseTOFormatoCompacto_CamposValidos_NomeCorreto() {
        String[] camposCompacto = {"1", TO_NOME, TO_MODO, TO_DIST, "10", TO_VEICULO, TO_COMBUSTIVEL, TO_FATORVAL, TO_RET};
        TO to = parser.parseTOFormatoCompacto(camposCompacto);
        assertEquals("O nome do TO não corresponde ao esperado no formato compacto", TO_NOME, to.getNome());
    }

    /**
     * TC093: Recebe um TO no formato compacto com dados inválidos.
     * Resultado Esperado: Lança uma exceção IllegalArgumentException.
     */
    @Test(expected = IllegalArgumentException.class)
    public void TC093_parseTOFormatoCompacto_CamposInvalidos_LancaIllegalArgumentException() {
        String[] camposCompacto = {TO_TIPO, "1"}; // Muito curto
        parser.parseTOFormatoCompacto(camposCompacto);
    }

    /**
     * TC094: Recebe um tipo de combustível válido.
     * Resultado Esperado: Retorna o enum correspondente.
     */
    @Test
    public void TC094_parseTipoCombustivel_ValorValido_EnumCorreto() {
        assertEquals("Enum de combustível não corresponde ao esperado", "DIESEL", parser.parseTipoCombustivel("DIESEL").name());
    }

    /**
     * TC095: Recebe um tipo de combustível inválido.
     * Resultado Esperado: Lança uma exceção IllegalArgumentException.
     */
    @Test(expected = IllegalArgumentException.class)
    public void TC095_parseTipoCombustivel_ValorInvalido_LancaIllegalArgumentException() {
        parser.parseTipoCombustivel("INVALIDO");
    }

    /**
     * TC096: Recebe um modo de transporte válido.
     * Resultado Esperado: Retorna o enum correspondente.
     */
    @Test
    public void TC096_parseModoTransporte_ValorValido_EnumCorreto() {
        assertEquals("Enum de modo de transporte não corresponde ao esperado", TO_MODO, parser.parseModoTransporte(TO_MODO).name());
    }

    /**
     * TC097: Recebe um modo de transporte inválido.
     * Resultado Esperado: Lança uma exceção IllegalArgumentException.
     */
    @Test(expected = IllegalArgumentException.class)
    public void TC097_parseModoTransporte_ValorInvalido_LancaIllegalArgumentException() {
        parser.parseModoTransporte("INVALIDO");
    }

    /**
     * TC098: Recebe um tipo de registro válido.
     * Resultado Esperado: Retorna o tipo de registro correspondente.
     */
    @Test
    public void TC098_identificarTipoRegistro_ValorValido_RetornaTipo() {
        assertEquals("Tipo de registro não corresponde ao esperado", TO_TIPO, parser.identificarTipoRegistro("TO"));
    }

    /**
     * TC099: Recebe um tipo de registro inválido.
     * Resultado Esperado: Retorna uma string vazia.
     */
    @Test
    public void TC099_identificarTipoRegistro_ValorInvalido_RetornaStringVazia() {
        String tipo = parser.identificarTipoRegistro(INVALIDO);
        assertEquals("Tipo de registro inválido deve retornar vazio", "", tipo);
    }
}
