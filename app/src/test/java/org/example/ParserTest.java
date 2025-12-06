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
        nomeCadeiaValido = "Cadeia Rodoviaria";
        dadosCadeiaValidos = Arrays.asList(
                "TO;1;Transporte Rodoviario;ROAD;150.5;20.0;Camiao;DIESEL;0.85;0.2",
                "HO;2;Hub Principal;500.0;1.1;3;Fator Eletrico;WTT;Eletricidade;0.6"
        );
        camposTOValidos = new String[]{"1", "Transporte Rodoviario", "ROAD", "150.5", "20.0", "Camiao", "DIESEL", "0.85", "0.2"};
        camposHOValidos = new String[]{"2", "Hub Principal", "500.0", "1.1", "3", "Fator Eletrico", "WTT", "Eletricidade", "0.6"};
        camposFatorValidos = new String[]{"3", "Fator Eletrico", "WTT", "Eletricidade", "0.6"};
    }

    /**
     * TC034: Recebe uma lista válida e um nome da cadeia.
     * Resultado Esperado: Retorna uma cadeia preenchida com os elementos extraídos.
     */
    @Test
    public void TC034_parseCadeia_dadosValidos() {
        TC cadeia = parser.parseCadeia(dadosCadeiaValidos, nomeCadeiaValido);
        assertNotNull(cadeia);
        assertEquals(nomeCadeiaValido, cadeia.getNome());
        assertEquals(2, cadeia.getElementos().size());
        assertTrue(cadeia.getElementos().get(0) instanceof TO);
        assertTrue(cadeia.getElementos().get(1) instanceof HO);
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
    public void TC038_parseTO_arrayValido() {
        TO to = parser.parseTO(camposTOValidos);
        assertNotNull(to);
        assertEquals(1, to.getId());
        assertEquals("Transporte Rodoviario", to.getNome());
        assertEquals("Camiao", to.getTipoVeiculo());
        assertEquals(Double.valueOf(150.5), to.getDistancia());
        assertEquals(Double.valueOf(20.0), to.getCarga());
        assertEquals(Double.valueOf(0.85), to.getFatorCarga());
        assertEquals(Double.valueOf(0.2), to.getFatorRetornoVazio());
    }

    /**
     * TC039: Recebe um array inválido.
     * Resultado Esperado: Lança uma exceção IllegalArgumentException.
     */
    @Test(expected = IllegalArgumentException.class)
    public void TC039_parseTO_arrayIncompleto() {
        parser.parseTO(new String[]{"1", "TO invalido"});
    }

    /**
     * TC040: Recebe um array nulo.
     * Resultado Esperado: Lança uma exceção NullPointerException.
     */
    @Test(expected = NullPointerException.class)
    public void TC040_parseTO_arrayNulo() {
        parser.parseTO(null);
    }

    /**
     * TC041: Recebe um array válido.
     * Resultado Esperado: Retorna uma operação em hubs válida (HO).
     */
    @Test
    public void TC041_parseHO_arrayValido() {
        HO ho = parser.parseHO(camposHOValidos);
        assertNotNull(ho);
        assertEquals(2, ho.getId());
        assertEquals("Hub Principal", ho.getNome());
        assertEquals(Double.valueOf(500.0), ho.getConsumoEnergia());
        assertEquals(Double.valueOf(1.1), ho.getFatorProdutividade());
        assertNotNull(ho.getFatorEmissao());
        assertEquals(3, ho.getFatorEmissao().getId());
        assertEquals(Double.valueOf(0.6), ho.getFatorEmissao().getValor());
    }

    /**
     * TC042: Recebe um array inválido.
     * Resultado Esperado: Lança uma exceção IllegalArgumentException.
     */
    @Test(expected = IllegalArgumentException.class)
    public void TC042_parseHO_arrayIncompleto() {
        parser.parseHO(new String[]{"2", "HO invalido", "100.0"});
    }

    /**
     * TC043: Recebe um array nulo.
     * Resultado Esperado: Lança uma exceção NullPointerException.
     */
    @Test(expected = NullPointerException.class)
    public void TC043_parseHO_arrayNulo() {
        parser.parseHO(null);
    }

    /**
     * TC044: Recebe um array válido.
     * Resultado Esperado: Retorna um fator de emissão válido.
     */
    @Test
    public void TC044_parseFator_arrayValido() {
        FatorEmissao fator = parser.parseFator(camposFatorValidos);
        assertNotNull(fator);
        assertEquals(3, fator.getId());
        assertEquals(Double.valueOf(0.6), fator.getValor());
    }

    /**
     * TC045: Recebe um array inválido.
     * Resultado Esperado: Lança uma exceção IllegalArgumentException.
     */
    @Test(expected = IllegalArgumentException.class)
    public void TC045_parseFator_arrayIncompleto() {
        parser.parseFator(new String[]{"3", "Fator incompleto"});
    }

    /**
     * TC046: Recebe um array nulo.
     * Resultado Esperado: Lança uma exceção NullPointerException.
     */
    @Test(expected = NullPointerException.class)
    public void TC046_parseFator_arrayNulo() {
        parser.parseFator(null);
    }
}
