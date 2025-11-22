package org.example;

import org.example.enums.TipoFatorEmissaoEnum;
import org.example.models.*;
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
        Double resultado = calc.calcularEmissoesCadeia(cadeia);
        Assert.assertEquals("Passou!!",  0.9d, resultado, 0.0001);
    }

    /**
     * TC002: Recebe uma cadeia de transporte com uma lista de elementos vazia.
     * Resultado Esperado: Lançamento de uma exceção IllegalArgumentException.
     */
    @Test(expected = IllegalArgumentException.class)
    public void TC002_calcularEmissoesListaVazia() {
        TC cadeia = new TC(0, "logistica batata", "");
        calc.calcularEmissoesCadeia(cadeia);
    }

    /**
     * TC003: Recebe um cadeia de transporte com uma lsita de elemntos nula.
     * Resultado Esperado: Lançamento de uma exceção NullPointerException.
     */
    @Test(expected = NullPointerException.class)
    public void TC003_calcularEmissoesCadeiaListaNula() {
        TC cadeia = new TC(0, "logistica batata", "");
        calc.calcularEmissoesCadeia(cadeia);
    }

    /**
     * TC004: Recebe uma operação de transporte válida.
     * Resultado Esperado: O valor do cálculo correto.
     */
    @Test
    public void TC004_calcularEmissaoTOValido() {
        TO to = new TO();
        to.setDistancia(100.0);
        FatorEmissao fator = new FatorEmissao(1, "f", null, 1.2);
        to.setFatoresEmissao(Arrays.asList(fator));

        Double resultado = calc.calcularEmissoesTO(to);

        Assert.assertEquals("Passou", 120.0, resultado, 0.0001);
    }

    /**
     * TC005: Recebe uma operação de transporte com uma lista de fatores de emissões vazia
     * Resultado Esperado: Lança uma exceção IllegalArgumentException
     */
    @Test(expected = IllegalArgumentException.class)
    public void TC005_calcularEmissaoTOListaVazia() {
        TO to = new TO();
        List<FatorEmissao> fatoresEmissao = new LinkedList<FatorEmissao>(); 
        to.setFatoresEmissao(fatoresEmissao);
    }

    /**
     * TC006: Recebe uma operação de transporte com uma lista de fatores de emissões nula
     * Resultado Esperado: Lança uma exceção IllegalArgumentException
     */
    @Test(expected = NullPointerException.class)
    public void TC006_calcularEmissaoTOListaNula() {
        TO to = new TO();
        List<FatorEmissao> fatoresEmissao = null; 
        to.setFatoresEmissao(fatoresEmissao);
    }

     /**
     * TC007: Recebe uma operação em hub válida.
     * Resultado Esperado: O valor do cálculo correto.
     */
    @Test
    public void TC007_calcularEmissaoHOValido() {
        HO ho = new HO();
        FatorEmissao fator = new FatorEmissao(1, "f", null, 1.2);
        ho.setFatorEmissao(fator);

        Double resultado = calc.calcularEmissoesHO(ho);

        Assert.assertEquals("Passou", 120.0, resultado, 0.0001);
    }

    /**
     * TC008: Recebe uma operação em hub com um fator de emissão vazia
     * Resultado Esperado: Lança uma exceção IllegalArgumentException
     */
    @Test(expected = IllegalArgumentException.class)
    public void TC008_calcularEmissaoHOListaVazia() {
        HO ho = new HO();
        FatorEmissao fatorEmissao = new FatorEmissao(); 
        ho.setFatorEmissao(fatorEmissao);
    }

    /**
     * TC009: Recebe uma operação em hub com um fator de emissão nula
     * Resultado Esperado: Lança uma exceção IllegalArgumentException
     */
    @Test(expected = NullPointerException.class)
    public void TC009_calcularEmissaoHOListaNula() {
        HO ho = new HO();
        FatorEmissao fatorEmissao = null; 
        ho.setFatorEmissao(fatorEmissao);
    }

    /**
     * TC010: Recebe o volares válidos
     * Resultado Esperado: O resultado do calculo correto das  emissões da cadeia de transporte
     */
    @Test
    public void TC010_calcularWTWValido() {
        Double ttw = 15.6d;
        Double wtt = 12.1d;

        double resultado = calc.calcularWTW(ttw, wtt);

        Assert.assertEquals("WTW correto", 27.7d, resultado, 0.0001);
    }

    /**
     * TC011: Recebe o valor de emissões provenientes do consumo de combustível dos veículos nas respetivas atividades de transporte nulos e emissões decorrentes de todo o ciclo de vida de um determinado combustível válido
     * Resultado Esperado: Lança uma exceção NullPointerException
     */
    @Test(expected = NullPointerException.class)
    public void TC011_calcularWTWInvalidoTTWNulo() {
        Double wtt = 12.1d;

        calc.calcularWTW(null, wtt);
    }

    /**
     * TC012: Recebe o valor de emissões provenientes do consumo de combustível dos veículos nas respetivas atividades de transporte válidos e emissões decorrentes de todo o ciclo de vida de um determinado combustível nulo
     * Resultado Esperado: Lança uma exceção NullPointerException
     */
    @Test(expected = NullPointerException.class)
    public void TC012_calcularWTWInvalidoWTTNulo() {
        Double ttw = 15.6d;

        calc.calcularWTW(ttw, null);
    }

    /**
     * TC013: Recebe o valor de emissões provenientes do consumo de combustível dos veículos nas respetivas atividades de transporte abaixo de zero e emissões decorrentes de todo o ciclo de vida de um determinado combustível válido
     * Resultado Esperado: Lança uma exceção IllegalArgumentException
     */
    @Test(expected = IllegalArgumentException.class)
    public void TC013_calcularWTWInvalidoWTTAbaixoZero() {
        Double wtt = 12.1d;

        calc.calcularWTW(-13d, wtt);
    }

    /**
     * TC014: Recebe o valor de emissões provenientes do consumo de combustível dos veículos nas respetivas atividades de transporte válidos e emissões decorrentes de todo o ciclo de vida de um determinado combustível abaixo de zero
     * Resultado Esperado: Lança uma exceção IllegalArgumentException
     */
    @Test(expected = IllegalArgumentException.class)
    public void TC013_calcularWTWInvalidoTTWAbaixoZero() {
        Double ttw = 15.6d;

        calc.calcularWTW(ttw, -13d);
    }

    /**
     * TC015: Recebe dois valores nulos
     * Resultado Esperado: Lança uma exceção NullPointerException
     */
    @Test(expected = NullPointerException.class)
    public void TC015_calcularWTWInvalidoDoisNulo() {
        calc.calcularWTW(null, null);
    }

    /**
     * TC016: Recebe dois valores negativos
     * Resultado Esperado: Lança uma exceção IllegalArgumentException
     */
    @Test(expected = IllegalArgumentException.class)
    public void TC016_calcularWTWInvalidoDoisAbaixoZero() {
        calc.calcularWTW(-13d, -13d);
    }

    /**
     * TC017: Recebe o valor de emissãoes e das atividade válidos
     * Resultado Esperado: O valor correto do calculo de emissões
     */
    @Test
    public void TC017_calcularIntesidadeValido() {
        Double emissao = 0.234d;
        Double atividade = 12.1d;
        Double resultado = calc.calcularIntensidade(emissao, atividade);

        Assert.assertEquals("Calculo da intessidade correto!!",0.193388d, resultado, 0.0001);
    }

    /**
     * TC018: Recebe uma valor de emissão igual ou menor que zero, mas um valor de atividade válido
     * Resultado Esperado: Lança uma exceção IllegalArgumentException
     */
    @Test(expected = IllegalArgumentException.class)
    public void TC018_calacularIntesidadeInvalidoEmissaoAbaixoZero() {
        calc.calcularIntensidade(0d, 20d);
    }

    /**
     * TC019: Recebe uma valor de emissão válido, mas um valor de atividade igual ou menor que zero
     * Resultado Esperado: Lança uma exceção IllegalArgumentException
     */
    @Test(expected = IllegalArgumentException.class)
    public void TC019_calacularIntesidadeInvalidoAtividadeAbaixoZero() {
        calc.calcularIntensidade(20d, 0d);
    }

    /**
     * TC020: Recebe uma valor de emissão nulo, mas um valor de atividade válido
     * Resultado Esperado: Lança uma exceção NullPointerException
     */
    @Test(expected = NullPointerException.class)
    public void TC020_calacularIntesidadeInvalidoEmissaoNulo() {
        calc.calcularIntensidade(null, 20d);
    }

    /**
     * TC021: Recebe uma valor de emissão válido, mas um valor de atividade nulo
     * Resultado Esperado: Lança uma exceção NullPointerException
     */
    @Test(expected = NullPointerException.class)
    public void TC021_calacularIntesidadeInvalidoAtividadeNulo() {
        calc.calcularIntensidade(20d, null);
    }

    /**
     * TC022: Recebe uma operação de transporte, com uma lista de fatores de emissão
     * Resultado Esperado: Retorna o valor correto do calculo da atividade de operação de transporte
     */
    @Test
    public void TC022_calcularAtividadeTOValido() {
        TO to = new TO();
        List<FatorEmissao> fatoresEmissao = new LinkedList<>();
        FatorEmissao fator = new FatorEmissao(0, "lalala", TipoFatorEmissaoEnum.WTT, 900d);
        fatoresEmissao.add(fator);
        to.setFatoresEmissao(fatoresEmissao);
        Double resultado = calc.calcularAtividadeTO(to);
        Assert.assertEquals("Valor da atividade To válido", 900d, resultado,0.001); 
    }

    /**
     * TC023: Recebe uma operação de transporte, com uma lista de fatores de emissão vazia
     * Resultado Esperado: Lança uma exceção IllegalArgumentException
     */
    @Test(expected = IllegalArgumentException.class)
    public void TC023_calcularAtividadeTOInvalidoListaFatorVazia() {
        TO to = new TO();
        List<FatorEmissao> fatoresEmissao = new LinkedList<>();
        to.setFatoresEmissao(fatoresEmissao);
        calc.calcularAtividadeTO(to);
    }

    /**
     * TC024: Recebe uma operação de transporte, com uma lista de fatores de emissão nula
     * Resultado Esperado: Lança uma exceção NullPointerException
     */
    @Test(expected = IllegalArgumentException.class)
    public void TC024_calcularAtividadeTOInvalidoListaFatorNula() {
        TO to = new TO();
        List<FatorEmissao> fatoresEmissao = null;
        to.setFatoresEmissao(fatoresEmissao);
        calc.calcularAtividadeTO(to);
    }

    /**
     * TC025: Recebe uma operação em Hub, com um fator de emissão
     * Resultado Esperado: Retorna o valor correto do cálculo da atividade de operação em Hub
     */
    @Test
    public void TC025_calcularAtividadeHOValido() {
        HO ho = new HO();
        FatorEmissao fator = new FatorEmissao(0, "lalala", TipoFatorEmissaoEnum.WTT, 900d);
        ho.setFatorEmissao(fator);
        Double resultado = calc.calcularAtividadeHO(ho);
        Assert.assertEquals("Valor da atividade HO válido", 900d, resultado,0.001); 
    }

    /**
     * TC026: Recebe uma operação em hubs, com um fatore de emissão vazio
     * Resultado Esperado: Lança uma exceção IllegalArgumentException
     */
    @Test(expected = IllegalArgumentException.class)
    public void TC026_calcularAtividadeHOInvalidoFatorVazia() {
        HO ho = new HO();
        FatorEmissao fatoresEmissao = new FatorEmissao();
        ho.setFatorEmissao(fatoresEmissao);
        calc.calcularAtividadeHO(ho);
    }

    /**
     * TC027: Recebe uma operação em hubs, com um fator de emissão nulo
     * Resultado Esperado: Lança uma exceção NullPointerException
     */
    @Test(expected = IllegalArgumentException.class)
    public void TC027_calcularAtividadeHOInvalidoFatorNulo() {
        HO ho = new HO();
        FatorEmissao fatorEmissao = null;
        ho.setFatorEmissao(fatorEmissao);
        calc.calcularAtividadeHO(ho);
    }

    /**
     * TC028:
     * Resultado Esperado: Retorna o valor correto do cálculo das emissões provenientes do consumo de combustível dos veículos nas respetivas atividades de transporte
     */
    @Test
 void TC028_calcularTTWValido() {
        Double atividade = 0.9d;
        FatorEmissao fator = new FatorEmissao();
        fator.setValor(7.8d);
        Double resultado = calc.calcularTTW(atividade, fator);
        Assert.assertEquals("Cáculo efetuado com sucesso", 7.02d, resultado, 0.001d);
    }

    /**
     * TC029:
     * Resultado Esperado: Lança uma exceção IllegalArguementException
     */
    @Test(expected = IllegalArgumentException.class)
    void TC029_calcularTTWAtividaInvalidoMenorZero() {
        FatorEmissao fator = new FatorEmissao();
        fator.setValor(7.8d);
        calc.calcularTTW(-1d, fator);
    }

    /**
     * TC030:
     * Resultado Esperado: Lança uma exceção IllegalArguementException
     */
    @Test(expected = IllegalArgumentException.class)
    void TC030_calcularTTWAtividaInvalidoNulo() {
        FatorEmissao fator = new FatorEmissao();
        fator.setValor(7.8d);
        calc.calcularTTW(null, fator);
    }

    /**
     * TC031:
     * Resultado Esperado: Lança uma exceção NullPointerException
     */
    @Test(expected = NullPointerException.class)
    void TC031_calcularTTWFatorInvalidoNulo() {
        calc.calcularTTW(7.8d, null);
    }

    /**
     * TC032:
     * Resultado Esperado: Retorna o valor correto do cálculo das emissões provenientes do consumo de combustível dos veículos nas respetivas atividades de transporte
     */
    @Test
    void TC032_calcularWTTValido() {
        Double atividade = 0.9d;
        FatorEmissao fator = new FatorEmissao();
        fator.setValor(7.8d);
        Double resultado = calc.calcularWTT(atividade, fator);
        Assert.assertEquals("Cáculo efetuado com sucesso", 7.02d, resultado, 0.001d);
    }

    /**
     * TC033:
     * Resultado Esperado: Lança uma exceção IllegalArguementException
     */
    @Test(expected = IllegalArgumentException.class)
    void TC033_calcularWTTAtividaInvalidoMenorZero() {
        FatorEmissao fator = new FatorEmissao();
        fator.setValor(7.8d);
        calc.calcularWTT(-1d, fator);
    }

    /**
     * TC034:
     * Resultado Esperado: Lança uma exceção IllegalArguementException
     */
    @Test(expected = IllegalArgumentException.class)
    void TC034_calcularWTTAtividaInvalidoNulo() {
        FatorEmissao fator = new FatorEmissao();
        fator.setValor(7.8d);
        calc.calcularWTT(null, fator);
    }

    /**
     * TC035:
     * Resultado Esperado: Lança uma exceção NullPointerException
     */
    @Test(expected = NullPointerException.class)
    void TC035_calcularWTTFatorInvalidoNulo() {
        calc.calcularWTT(7.8d, null);
    }
}