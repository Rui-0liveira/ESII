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
 * Testes unitários da classe {@link Parser}, de acordo com os casos TC034 a TC046.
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
            "1", NOME_CADEIA, DESC, "1", TO_NOME, TO_TIPO, TO_MODO, "150.5", "20.0", TO_VEICULO, TO_COMBUSTIVEL, "0.85", "0.2", "0", "0", TO_FATOR, "0.6"
        };

        camposHOValidos = new String[]{
            "1", NOME_CADEIA, DESC, "2", "Hub Principal", "HO", "", "0", "0", "", "ELETRICIDADE", "1", "0", "500.0", "1.1", "ENERGIA", "0.6"
        };

        camposFatorValidos = new String[]{
            "1", NOME_CADEIA, DESC, "3", "Fator Eletrico", TO_FATOR, "", "0", "0", "", "ELETRICIDADE", "1", "0", "0", "0", TO_FATOR, "0.6"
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
     * TC034: Recebe uma lista válida e um nome da cadeia.
     * Resultado Esperado: Retorna uma cadeia preenchida com os elementos extraídos.
     */
    @Test
    public void TC034_parseCadeia_dadosValidos_cadeiaNaoNula() {
        TC cadeia = parser.parseCadeia(dadosCadeiaValidos, nomeCadeiaValido);
        assertNotNull("A cadeia devolvida não deve ser nula", cadeia);
    }

    @Test
    public void TC034_parseCadeia_dadosValidos_nomeCorreto() {
        TC cadeia = parser.parseCadeia(dadosCadeiaValidos, nomeCadeiaValido);
        assertEquals("O nome da cadeia não corresponde ao esperado", nomeCadeiaValido, cadeia.getNome());
    }

    @Test
    public void TC034_parseCadeia_dadosValidos_numeroElementos() {
        TC cadeia = parser.parseCadeia(dadosCadeiaValidos, nomeCadeiaValido);
        assertEquals("A cadeia deve conter 2 elementos", 2, cadeia.getElementos().size());
    }

    @Test
    public void TC034_parseCadeia_dadosValidos_primeiroElementoTO() {
        TC cadeia = parser.parseCadeia(dadosCadeiaValidos, nomeCadeiaValido);
        assertTrue("O primeiro elemento da cadeia deve ser um TO", cadeia.getElementos().get(0) instanceof TO);
    }

    @Test
    public void TC034_parseCadeia_dadosValidos_segundoElementoHO() {
        TC cadeia = parser.parseCadeia(dadosCadeiaValidos, nomeCadeiaValido);
        assertTrue("O segundo elemento da cadeia deve ser um HO", cadeia.getElementos().get(1) instanceof HO);
    }

    /**
     * TC035: Recebe uma lista nula, mas um nome válido.
     * Resultado Esperado: Lança uma exceção NullPointerException.
     */
    @Test(expected = NullPointerException.class)
    public void TC035_parseCadeia_listaNula() {
        parser.parseCadeia(null, nomeCadeiaValido);
    }

    /**
     * TC036: Recebe uma lista válida, mas um nome nulo.
     * Resultado Esperado: Lança uma exceção NullPointerException.
     */
    @Test(expected = NullPointerException.class)
    public void TC036_parseCadeia_nomeNulo() {
        parser.parseCadeia(dadosCadeiaValidos, null);
    }

    /**
     * TC037: Recebe uma lista vazia.
     * Resultado Esperado: Lança uma exceção IllegalArgumentException.
     */
    @Test(expected = IllegalArgumentException.class)
    public void TC037_parseCadeia_listaVazia() {
        parser.parseCadeia(Collections.emptyList(), nomeCadeiaValido);
    }

    /**
     * TC038: Recebe um array válido.
     * Resultado Esperado: Retorna uma operação de transporte (TO).
     */
    @Test
    public void TC038_parseTO_arrayValido_naoNulo() {
        TO to = parser.parseTO(camposTOValidos);
        assertNotNull("O objeto TO não deve ser nulo", to);
    }

    @Test
    public void TC038_parseTO_arrayValido_idCorreto() {
        TO to = parser.parseTO(camposTOValidos);
        assertEquals("O id do TO não corresponde ao esperado", "1", to.getId());
    }

    @Test
    public void TC038_parseTO_arrayValido_nomeCorreto() {
        TO to = parser.parseTO(camposTOValidos);
        assertEquals("O nome do TO não corresponde ao esperado", "Transporte Rodoviario", to.getNome());
    }

    @Test
    public void TC038_parseTO_arrayValido_tipoVeiculoCorreto() {
        TO to = parser.parseTO(camposTOValidos);
        assertEquals("O tipo de veículo não corresponde ao esperado", "Camiao", to.getTipoVeiculo());
    }

    @Test
    public void TC038_parseTO_arrayValido_distanciaCorreta() {
        TO to = parser.parseTO(camposTOValidos);
        assertEquals("A distância não corresponde ao esperado", Double.valueOf(150.5), to.getDistancia());
    }

    @Test
    public void TC038_parseTO_arrayValido_cargaCorreta() {
        TO to = parser.parseTO(camposTOValidos);
        assertEquals("A carga não corresponde ao esperado", Double.valueOf(20.0), to.getCarga());
    }

    @Test
    public void TC038_parseTO_arrayValido_fatorCargaCorreto() {
        TO to = parser.parseTO(camposTOValidos);
        assertEquals("O fator de carga não corresponde ao esperado", Double.valueOf(0.85), to.getFatorCarga());
    }

    @Test
    public void TC038_parseTO_arrayValido_fatorRetornoCorreto() {
        TO to = parser.parseTO(camposTOValidos);
        assertEquals("O fator de retorno vazio não corresponde ao esperado", Double.valueOf(0.2), to.getFatorRetornoVazio());
    }

    /**
     * TC039: Recebe um array inválido.
     * Resultado Esperado: Lança uma exceção IllegalArgumentException.
     */
    @Test(expected = IllegalArgumentException.class)
    public void TC039_parseTO_arrayIncompleto() {
        parser.parseTO("1", "TO invalido");
    }

    /**
     * TC040: Recebe um array nulo.
     * Resultado Esperado: Lança uma exceção NullPointerException.
     */
    @Test(expected = NullPointerException.class)
    public void TC040_parseTO_arrayNulo() {
        parser.parseTO((String[]) null);
    }

    /**
     * TC041: Recebe um array válido.
     * Resultado Esperado: Retorna uma operação em hubs válida (HO).
     */
    @Test
    public void TC041_parseHO_arrayValido_naoNulo() {
        HO ho = parser.parseHO(camposHOValidos);
        assertNotNull("O objeto HO não deve ser nulo", ho);
    }

    @Test
    public void TC041_parseHO_arrayValido_idCorreto() {
        HO ho = parser.parseHO(camposHOValidos);
        assertEquals("O id do HO não corresponde ao esperado", "2", ho.getId());
    }

    @Test
    public void TC041_parseHO_arrayValido_nomeCorreto() {
        HO ho = parser.parseHO(camposHOValidos);
        assertEquals("O nome do HO não corresponde ao esperado", "Hub Principal", ho.getNome());
    }

    @Test
    public void TC041_parseHO_arrayValido_consumoCorreto() {
        HO ho = parser.parseHO(camposHOValidos);
        assertEquals("O consumo de energia não corresponde ao esperado", Double.valueOf(500.0), ho.getConsumoEnergia());
    }

    @Test
    public void TC041_parseHO_arrayValido_fatorProdutividadeCorreto() {
        HO ho = parser.parseHO(camposHOValidos);
        assertEquals("O fator de produtividade não corresponde ao esperado", Double.valueOf(1.1), ho.getFatorProdutividade());
    }

    @Test
    public void TC041_parseHO_arrayValido_fatorEmissaoNaoNulo() {
        HO ho = parser.parseHO(camposHOValidos);
        boolean fatoresValidos = ho.getFatorEmissao() != null;
        assertTrue("O fator de emissão deve estar presente", fatoresValidos);
    }

    @Test
    public void TC041_parseHO_arrayValido_fatorEmissaoValorCorreto() {
        HO ho = parser.parseHO(camposHOValidos);
        assertEquals("O valor do fator de emissão não corresponde ao esperado", Double.valueOf(0.6), ho.getFatorEmissao().getValor());
    }

    /**
     * TC042: Recebe um array inválido.
     * Resultado Esperado: Lança uma exceção IllegalArgumentException.
     */
    @Test(expected = IllegalArgumentException.class)
    public void TC042_parseHO_arrayIncompleto() {
        parser.parseHO("2", "HO invalido", "100.0");
    }

    /**
     * TC043: Recebe um array nulo.
     * Resultado Esperado: Lança uma exceção NullPointerException.
     */
    @Test(expected = NullPointerException.class)
    public void TC043_parseHO_arrayNulo() {
        parser.parseHO((String[]) null);
    }

    /**
     * TC044: Recebe um array válido.
     * Resultado Esperado: Retorna um fator de emissão válido.
     */
    @Test
    public void TC044_parseFator_arrayValido_naoNulo() {
        FatorEmissao fator = parser.parseFator(camposFatorValidos);
        assertNotNull("O fator de emissão não deve ser nulo", fator);
    }

    @Test
    public void TC044_parseFator_arrayValido_idCorreto() {
        FatorEmissao fator = parser.parseFator(camposFatorValidos);
        assertEquals("O id do fator de emissão não corresponde ao esperado", 3, fator.getId());
    }

    @Test
    public void TC044_parseFator_arrayValido_valorCorreto() {
        FatorEmissao fator = parser.parseFator(camposFatorValidos);
        assertEquals("O valor do fator de emissão não corresponde ao esperado", Double.valueOf(0.6), fator.getValor());
    }

    /**
     * TC045: Recebe um array inválido.
     * Resultado Esperado: Lança uma exceção IllegalArgumentException.
     */
    @Test(expected = IllegalArgumentException.class)
    public void TC045_parseFator_arrayIncompleto() {
        parser.parseFator("3", "Fator incompleto");
    }

    /**
     * TC046: Recebe um array nulo.
     * Resultado Esperado: Lança uma exceção NullPointerException.
     */
    @Test(expected = NullPointerException.class)
    public void TC046_parseFator_arrayNulo() {
        parser.parseFator((String[]) null);
    }

    /**
     * Testa se múltiplos TOs com mesmo id+nome combinam fatores de emissão (quantidade).
     */
    @Test
    public void testCombinaFatoresEmissaoParaTOsRepetidosQuantidade() {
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
     * Testa se múltiplos TOs com mesmo id+nome combinam fatores de emissão (conteúdo).
     */
    @Test
    public void testCombinaFatoresEmissaoParaTOsRepetidosFatores() {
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
     * Testa se linhas em branco ou nulas são ignoradas.
     */
    @Test
    public void testIgnoraLinhasEmBrancoOuNulas() {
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
     * Testa se valores numéricos inválidos lançam IllegalArgumentException.
     */
    @Test(expected = IllegalArgumentException.class)
    public void testValorNumericoInvalido() {
        String[] camposInvalidos = Arrays.copyOf(camposTOValidos, camposTOValidos.length);
        camposInvalidos[7] = "abc";
        parser.parseTO(camposInvalidos);
    }

    /**
     * Testa se enums inválidos lançam IllegalArgumentException.
     */
    @Test(expected = IllegalArgumentException.class)
    public void testModoTransporteInvalido() {
        String[] camposInvalidos = Arrays.copyOf(camposTOValidos, camposTOValidos.length);
        camposInvalidos[6] = "INVALIDO";
        parser.parseTO(camposInvalidos);
    }

    @Test(expected = IllegalArgumentException.class)
    public void testTipoCombustivelInvalido() {
        String[] camposInvalidos = Arrays.copyOf(camposTOValidos, camposTOValidos.length);
        camposInvalidos[10] = "INVALIDO";
        parser.parseTO(camposInvalidos);
    }

    @Test(expected = IllegalArgumentException.class)
    public void testTipoFatorEmissaoInvalido() {
        String[] camposInvalidos = Arrays.copyOf(camposFatorValidos, camposFatorValidos.length);
        camposInvalidos[15] = "INVALIDO";
        parser.parseFator(camposInvalidos);
    }

    /**
     * Testa se o parser lança IllegalArgumentException se nenhum TO ou HO válido for encontrado.
     */
    @Test(expected = IllegalArgumentException.class)
    public void testNenhumElementoValido() {
        List<String> linhas = Arrays.asList("", "   ", null);
        parser.parseCadeia(linhas, nomeCadeiaValido);
    }
}
