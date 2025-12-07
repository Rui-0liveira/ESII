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

        camposTOValidos = new String[]{
            "1", "Cadeia Rodoviaria", "Descricao", "1", "Transporte Rodoviario", "TO", "RODOVIARIO", "150.5", "20.0", "Camiao", "DIESEL", "0.85", "0.2", "0", "0", "WTT", "0.6"
        };

        camposHOValidos = new String[]{
            "1", "Cadeia Rodoviaria", "Descricao", "2", "Hub Principal", "HO", "NENHUM", "0", "0", "NENHUM", "ELETRICIDADE", "1", "0", "500.0", "1.1", "ENERGIA", "0.6"
        };

        camposFatorValidos = new String[]{
            "1", "Cadeia Rodoviaria", "Descricao", "3", "Fator Eletrico", "WTT", "NENHUM", "0", "0", "NENHUM", "ELETRICIDADE", "1", "0", "0", "0", "WTT", "0.6"
        };

        dadosCadeiaValidos = Arrays.asList(
            montarLinha("TO", camposTOValidos),
            montarLinha("HO", camposHOValidos),
            montarLinha("TO",
                "3", "Transporte Maritimo", "SEA", "980.0", "200.0",
                "Navio", "GASOLINE", "0.75", "0.05"
            ),
            montarLinha("HO",
                "4", "Hub Secundario", "800.0", "1.2",
                "4", "Fator Diesel", "TTW", "Diesel", "0.3"
            )
        );
    }

    private String montarLinha(String tipo, String... campos) {
        // O tipo já está incluído nos campos, não precisa prefixar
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
        assertEquals("A cadeia deve conter 4 elementos", 4, cadeia.getElementos().size());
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

    @Test
    public void TC034_parseCadeia_dadosValidos_terceiroElementoTO() {
        TC cadeia = parser.parseCadeia(dadosCadeiaValidos, nomeCadeiaValido);
        assertTrue("O terceiro elemento da cadeia deve ser um TO", cadeia.getElementos().get(2) instanceof TO);
    }

    @Test
    public void TC034_parseCadeia_dadosValidos_quartoElementoHO() {
        TC cadeia = parser.parseCadeia(dadosCadeiaValidos, nomeCadeiaValido);
        assertTrue("O quarto elemento da cadeia deve ser um HO", cadeia.getElementos().get(3) instanceof HO);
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
        parser.parseTO(new String[]{"1", "TO invalido"});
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
        parser.parseHO(new String[]{"2", "HO invalido", "100.0"});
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
        parser.parseFator(new String[]{"3", "Fator incompleto"});
    }

    /**
     * TC046: Recebe um array nulo.
     * Resultado Esperado: Lança uma exceção NullPointerException.
     */
    @Test(expected = NullPointerException.class)
    public void TC046_parseFator_arrayNulo() {
        parser.parseFator((String[]) null);
    }
}
