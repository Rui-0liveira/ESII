package org.example;

import org.example.enums.TipoFatorEmissaoEnum;
import org.example.models.TC;
import org.example.models.TO;
import org.example.models.HO;
import org.example.models.FatorEmissao;
import org.example.models.TCE;
import org.example.services.Calculadora;
import org.junit.Assert;
import org.junit.Before;
import org.junit.Test;

import java.util.Arrays;
import java.util.LinkedList;
import java.util.List;

/**
 * Casos de teste para a Calculadora, cobrindo cálculos principais e validações.
 */
public class CalculadoraTest {
    
    private Calculadora calc;

    @Before
    public void setUp() {
        calc = new Calculadora();
    }
    
    /**
     * TC001: Recebe uma cadeia válida.
     * Resultado Esperado: Os valores são calculados corretamente.
     */
    @Test
    public void TC001_calcularEmissoesCadeiaValido() {
        TC cadeia = new TC(0, "logistica batata", "");

        TO to = new TO();
        to.setDistancia(5d);
        to.setFatoresEmissao(Arrays.asList(new FatorEmissao(1, null, 2d)));

        HO ho = new HO();
        ho.setConsumoEnergia(10d);
        ho.setFatorEmissao(Arrays.asList(new FatorEmissao(2, TipoFatorEmissaoEnum.WTT, 5d)));

        List<TCE> elementos = new LinkedList<>();
        elementos.add(to);
        elementos.add(ho);
        cadeia.setElementos(elementos);

        Double resultado = calc.calcularEmissoesCadeia(cadeia);
        Assert.assertEquals("Passou!!", 35d, resultado, 0.0001);
    }

    /**
     * TC002: Recebe uma cadeia de transporte com uma lista de elementos vazia.
     * Resultado Esperado: Lançamento de uma exceção IllegalArgumentException.
     */
    @Test(expected = IllegalArgumentException.class)
    public void TC002_calcularEmissoesListaVazia() {
        TC cadeia = new TC(0, "logistica batata", "");
        cadeia.setElementos(new LinkedList<TCE>());
        calc.calcularEmissoesCadeia(cadeia);
    }

    /**
     * TC003: Recebe um cadeia de transporte com uma lsita de elemntos nula.
     * Resultado Esperado: Lançamento de uma exceção NullPointerException.
     */
    @Test(expected = NullPointerException.class)
    public void TC003_calcularEmissoesCadeiaListaNula() {
        TC cadeia = new TC(0, "logistica batata", "");
        cadeia.setElementos(null);
        calc.calcularEmissoesCadeia(cadeia);
    }

    /**
     * TC004: Recebe um cadeia de transporte nula.
     * Resultado Esperado: Lançamento de uma exceção NullPointerException.
     */
    @Test(expected = NullPointerException.class)
    public void TC004_calcularEmissoesCadeiaNula() {
        calc.calcularEmissoesCadeia(null);
    }

    /**
     * TC005: Recebe uma operação de transporte válida.
     * Resultado Esperado: O valor do cálculo correto.
     */
    @Test
    public void TC005_calcularEmissaoTOValido() {
        TO to = new TO();
        to.setDistancia(100.0);
        FatorEmissao fator = new FatorEmissao(1, null, 1.2);
        to.setFatoresEmissao(Arrays.asList(fator));

        Double resultado = calc.calcularEmissoesTO(to);

        Assert.assertEquals("Passou", 120.0, resultado, 0.0001);
    }

    /**
     * TC006: Recebe uma operação de transporte com uma lista de fatores de emissões vazia
     * Resultado Esperado: Lança uma exceção IllegalArgumentException
     */
    @Test(expected = IllegalArgumentException.class)
    public void TC006_calcularEmissaoTOListaVazia() {
        TO to = new TO();
        List<FatorEmissao> fatoresEmissao = new LinkedList<FatorEmissao>(); 
        to.setFatoresEmissao(fatoresEmissao);
        calc.calcularEmissoesTO(to);
    }

    /**
     * TC007: Recebe uma operação de transporte com uma lista de fatores de emissões nula
     * Resultado Esperado: Lança uma exceção IllegalArgumentException
     */
    @Test(expected = NullPointerException.class)
    public void TC007_calcularEmissaoTOListaNula() {
        TO to = new TO();
        List<FatorEmissao> fatoresEmissao = null; 
        to.setFatoresEmissao(fatoresEmissao);
        calc.calcularEmissoesTO(to);
    }

     /**
     * TC008: Recebe uma operação em hub válida.
     * Resultado Esperado: O valor do cálculo correto.
     */
    @Test
    public void TC008_calcularEmissaoHOValido() {
        HO ho = new HO();
        List<FatorEmissao> fatoresEmissao = new LinkedList<FatorEmissao>();
        FatorEmissao fator = new FatorEmissao(1, null, 1.2);
        fatoresEmissao.add(fator);
        ho.setFatorEmissao(fatoresEmissao);

        Double resultado = calc.calcularEmissoesHO(ho);

        Assert.assertEquals("Passou", 120.0, resultado, 0.0001);
    }

    /**
     * TC009: Recebe uma operação em hub com um fator de emissão vazia
     * Resultado Esperado: Lança uma exceção IllegalArgumentException
     */
    @Test(expected = IllegalArgumentException.class)
    public void TC009_calcularEmissaoHOListaVazia() {
        HO ho = new HO();
        FatorEmissao fatorEmissao = new FatorEmissao(); 
        List<FatorEmissao> fatoresEmissao = new LinkedList<>();
        fatoresEmissao.add(fatorEmissao);
        ho.setFatorEmissao(fatoresEmissao);
        calc.calcularEmissoesHO(ho);
    }

    /**
     * TC010: Recebe uma operação em hub com um fator de emissão nula
     * Resultado Esperado: Lança uma exceção IllegalArgumentException
     */
    @Test(expected = NullPointerException.class)
    public void TC010_calcularEmissaoHOListaNula() {
        HO ho = new HO();
        List<FatorEmissao> fatorEmissao = null; 
        ho.setFatorEmissao(fatorEmissao);
        calc.calcularEmissoesHO(ho);
    }

    /**
     * TC011: Recebe o volares válidos
     * Resultado Esperado: O resultado do calculo correto das  emissões da cadeia de transporte
     */
    @Test
    public void TC011_calcularWTWValido() {
        Double ttw = 15.6d;
        Double wtt = 12.1d;

        double resultado = calc.calcularWTW(ttw, wtt);

        Assert.assertEquals("WTW correto", 27.7d, resultado, 0.0001);
    }

    /**
     * TC012: Recebe o valor de emissões provenientes do consumo de combustível dos veículos nas respetivas 
     * atividades de transporte nulos e emissões decorrentes de todo o ciclo de vida de um determinado
     *  combustível válido
     * Resultado Esperado: Lança uma exceção NullPointerException
     */
    @Test(expected = NullPointerException.class)
    public void TC012_calcularWTWInvalidoTTWNulo() {
        Double wtt = 12.1d;

        calc.calcularWTW(null, wtt);
    }

    /**
     * TC013: Recebe o valor de emissões provenientes do consumo de combustível dos veículos nas respetivas atividades 
     * de transporte válidos e emissões decorrentes de todo o ciclo de vida de um determinado combustível nulo
     * Resultado Esperado: Lança uma exceção NullPointerException
     */
    @Test(expected = NullPointerException.class)
    public void TC013_calcularWTWInvalidoWTTNulo() {
        Double ttw = 15.6d;

        calc.calcularWTW(ttw, null);
    }

    /**
     * TC014: Recebe o valor de emissões provenientes do consumo de combustível dos veículos nas respetivas
     *  atividades de transporte abaixo de zero e emissões decorrentes de todo o ciclo de vida de um determinado combustível válido
     * Resultado Esperado: Lança uma exceção IllegalArgumentException
     */
    @Test(expected = IllegalArgumentException.class)
    public void TC014_calcularWTWInvalidoWTTAbaixoZero() {
        Double wtt = 12.1d;

        calc.calcularWTW(-13d, wtt);
    }

    /**
     * TC015: Recebe o valor de emissões provenientes do consumo de combustível dos veículos nas respetivas atividades
     *  de transporte válidos e emissões decorrentes de todo o ciclo de vida de um determinado combustível abaixo de zero
     * Resultado Esperado: Lança uma exceção IllegalArgumentException
     */
    @Test(expected = IllegalArgumentException.class)
    public void TC015_calcularWTWInvalidoTTWAbaixoZero() {
        Double ttw = 15.6d;

        calc.calcularWTW(ttw, -13d);
    }

    /**
     * TC016: Recebe dois valores nulos
     * Resultado Esperado: Lança uma exceção NullPointerException
     */
    @Test(expected = NullPointerException.class)
    public void TC016_calcularWTWInvalidoDoisNulo() {
        calc.calcularWTW(null, null);
    }

    /**
     * TC017: Recebe dois valores negativos
     * Resultado Esperado: Lança uma exceção IllegalArgumentException
     */
    @Test(expected = IllegalArgumentException.class)
    public void TC017_calcularWTWInvalidoDoisAbaixoZero() {
        calc.calcularWTW(-13d, -13d);
    }

    /**
     * TC018: Recebe o valor de emissãoes e das atividade válidos
     * Resultado Esperado: O valor correto do calculo de emissões
     */
    @Test
    public void TC018_calcularIntesidadeValido() {
        Double emissao = 0.234d;
        Double atividade = 12.1d;
        Double resultado = calc.calcularIntensidade(emissao, atividade);

        Assert.assertEquals("Calculo da intessidade correto!!", 0.0193388d, resultado, 0.0001);
    }

    /**
     * TC019: Recebe uma valor de emissão igual ou menor que zero, mas um valor de atividade válido
     * Resultado Esperado: Lança uma exceção IllegalArgumentException
     */
    @Test(expected = IllegalArgumentException.class)
    public void TC019_calacularIntesidadeInvalidoEmissaoAbaixoZero() {
        calc.calcularIntensidade(0d, 20d);
    }

    /**
     * TC020: Recebe uma valor de emissão válido, mas um valor de atividade igual ou menor que zero
     * Resultado Esperado: Lança uma exceção IllegalArgumentException
     */
    @Test(expected = IllegalArgumentException.class)
    public void TC020_calacularIntesidadeInvalidoAtividadeAbaixoZero() {
        calc.calcularIntensidade(20d, 0d);
    }

    /**
     * TC021: Recebe uma valor de emissão nulo, mas um valor de atividade válido
     * Resultado Esperado: Lança uma exceção NullPointerException
     */
    @Test(expected = NullPointerException.class)
    public void TC021_calacularIntesidadeInvalidoEmissaoNulo() {
        calc.calcularIntensidade(null, 20d);
    }

    /**
     * TC022: Recebe uma valor de emissão válido, mas um valor de atividade nulo
     * Resultado Esperado: Lança uma exceção NullPointerException
     */
    @Test(expected = NullPointerException.class)
    public void TC022_calacularIntesidadeInvalidoAtividadeNulo() {
        calc.calcularIntensidade(20d, null);
    }

    /**
     * TC023: Recebe uma operação de transporte, com uma lista de fatores de emissão
     * Resultado Esperado: Retorna o valor correto do calculo da atividade de operação de transporte
     */
    @Test
    public void TC023_calcularAtividadeTOValido() {
        TO to = new TO();
        List<FatorEmissao> fatoresEmissao = new LinkedList<>();
        FatorEmissao fator = new FatorEmissao(0, TipoFatorEmissaoEnum.WTT, 900d);
        fatoresEmissao.add(fator);
        to.setFatoresEmissao(fatoresEmissao);
        Double resultado = calc.calcularAtividadeTO(to);
        Assert.assertEquals("Valor da atividade To válido", 900d, resultado,0.001); 
    }

    /**
     * TC024: Recebe uma operação de transporte, com uma lista de fatores de emissão vazia
     * Resultado Esperado: Lança uma exceção IllegalArgumentException
     */
    @Test(expected = IllegalArgumentException.class)
    public void TC024_calcularAtividadeTOInvalidoListaFatorVazia() {
        TO to = new TO();
        List<FatorEmissao> fatoresEmissao = new LinkedList<>();
        to.setFatoresEmissao(fatoresEmissao);
        calc.calcularAtividadeTO(to);
    }

    /**
     * TC025: Recebe uma operação de transporte, com uma lista de fatores de emissão nula
     * Resultado Esperado: Lança uma exceção NullPointerException
     */
    @Test(expected = IllegalArgumentException.class)
    public void TC025_calcularAtividadeTOInvalidoListaFatorNula() {
        TO to = new TO();
        List<FatorEmissao> fatoresEmissao = null;
        to.setFatoresEmissao(fatoresEmissao);
        calc.calcularAtividadeTO(to);
    }

    /**
     * TC026: Recebe uma operação em Hub, com um fator de emissão
     * Resultado Esperado: Retorna o valor correto do cálculo da atividade de operação em Hub
     */
    @Test
    public void TC026_calcularAtividadeHOValido() {
        HO ho = new HO();
        FatorEmissao fator = new FatorEmissao(0, TipoFatorEmissaoEnum.WTT, 900d);
        ho.setFatorEmissao(Arrays.asList(fator));
        Double resultado = calc.calcularAtividadeHO(ho);
        Assert.assertEquals("Valor da atividade HO válido", 900d, resultado,0.001); 
    }

    /**
     * TC027: Recebe uma operação em hubs, com um fatore de emissão vazio
     * Resultado Esperado: Lança uma exceção IllegalArgumentException
     */
    @Test(expected = IllegalArgumentException.class)
    public void TC027_calcularAtividadeHOInvalidoFatorVazia() {
        HO ho = new HO();
        FatorEmissao fatoresEmissao = new FatorEmissao();
        List<FatorEmissao> lista = new LinkedList<>();
        lista.add(fatoresEmissao);
        ho.setFatorEmissao(lista);
        calc.calcularAtividadeHO(ho);
    }

    /**
     * TC028: Recebe uma operação em hubs, com um fator de emissão nulo
     * Resultado Esperado: Lança uma exceção NullPointerException
     */
    @Test(expected = IllegalArgumentException.class)
    public void TC028_calcularAtividadeHOInvalidoFatorNulo() {
        HO ho = new HO();
        List<FatorEmissao> fatorEmissao = null;
        ho.setFatorEmissao(fatorEmissao);
        calc.calcularAtividadeHO(ho);
    }

    /**
     * TC029: Recebe uma atividade e um fator de emissão válidos
     * Resultado Esperado: Retorna o valor correto do cálculo das emissões provenientes do consumo de combustível dos veículos nas respetivas atividades de transporte
     */
    @Test
    public void TC029_calcularTTWValido() {
        Double atividade = 0.9d;
        FatorEmissao fator = new FatorEmissao();
        fator.setValor(7.8d);
        Double resultado = calc.calcularTTW(atividade, fator);
        Assert.assertEquals("Cáculo efetuado com sucesso", 7.02d, resultado, 0.001d);
    }

    /**
     * TC030: Recebe uma atividade inválida mas um fator de emissão válido
     * Resultado Esperado: Lança uma exceção IllegalArguementException
     */
    @Test(expected = IllegalArgumentException.class)
    public void TC030_calcularTTWAtividaInvalidoMenorZero() {
        FatorEmissao fator = new FatorEmissao();
        fator.setValor(7.8d);
        calc.calcularTTW(-1d, fator);
    }

     /**
     * TC031: Recebe uma atividade válida mas um fator de emissão inválido
     * Resultado Esperado: Lança uma exceção IllegalArguementException
     */
    @Test(expected = IllegalArgumentException.class)
    public void TC031_calcularTTWFatorInvalidoMenorZero() {
        Double atividade = 0.9d;
        FatorEmissao fator = new FatorEmissao();
        fator.setValor(-7.8d);
        calc.calcularTTW(atividade, fator);
    }

    /**
     * TC032: Recebe uma atividade nula mas um fator de emissão válido
     * Resultado Esperado: Lança uma exceção IllegalArguementException
     */
    @Test(expected = NullPointerException.class)
    public void TC032_calcularTTWAtividaInvalidoNulo() {
        FatorEmissao fator = new FatorEmissao();
        fator.setValor(7.8d);
        calc.calcularTTW(null, fator);
    }

    /**
     * TC033: Recebe uma atividade válida mas um fator de emissão nulo
     * Resultado Esperado: Lança uma exceção NullPointerException
     */
    @Test(expected = NullPointerException.class)
    public void TC033_calcularTTWFatorInvalidoNulo() {
        calc.calcularTTW(7.8d, null);
    }

    /**
     * TC034: Recebe uma atividade e um fator de emissão válidos
     * Resultado Esperado: Retorna o valor correto do cálculo das emissões provenientes do consumo de combustível dos veículos nas respetivas atividades de transporte
     */
    @Test
    public void TC034_calcularWTTValido() {
        Double atividade = 0.9d;
        FatorEmissao fator = new FatorEmissao();
        fator.setValor(7.8d);
        Double resultado = calc.calcularWTT(atividade, fator);
        Assert.assertEquals("Cáculo efetuado com sucesso", 7.02d, resultado, 0.001d);
    }

    /**
     * TC035: Recebe uma atividade inválida mas um fator de emissão válido
     * Resultado Esperado: Lança uma exceção IllegalArguementException
     */
    @Test(expected = IllegalArgumentException.class)
    public void TC035_calcularWTTAtividaInvalidoMenorZero() {
        FatorEmissao fator = new FatorEmissao();
        fator.setValor(7.8d);
        calc.calcularWTT(-1d, fator);
    }

    /**
     * TC036: Recebe uma atividade válida mas um fator de emissão inválido
     * Resultado Esperado: Lança uma exceção IllegalArguementException
     */
    @Test(expected = IllegalArgumentException.class)
    public void TC036_calcularWTTFatorInvalidoMenorZero() {
        Double atividade = 0.9d;
        FatorEmissao fator = new FatorEmissao();
        fator.setValor(-7.8d);
        calc.calcularWTT(atividade, fator);
    }

    /**
     * TC037: Recebe uma atividade nula mas um fator de emissão válido
     * Resultado Esperado: Lança uma exceção IllegalArguementException
     */
    @Test(expected = NullPointerException.class)
    public void TC037_calcularWTTAtividaInvalidoNulo() {
        FatorEmissao fator = new FatorEmissao();
        fator.setValor(7.8d);
        calc.calcularWTT(null, fator);
    }

    /**
     * TC038: Recebe uma atividade válida mas um fator de emissão nulo
     * Resultado Esperado: Lança uma exceção NullPointerException
     */
    @Test(expected = NullPointerException.class)
    public void TC038_calcularWTTFatorInvalidoNulo() {
        calc.calcularWTT(7.8d, null);
    }
}