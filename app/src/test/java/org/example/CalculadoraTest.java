package org.example;

import org.example.models.*;
import org.example.services.Calculadora;
import org.junit.Assert;
import org.junit.Test;

import java.util.Arrays;
import java.util.LinkedList;
import java.util.List;

/**
 * Casos de teste para a Calculadora, cobrindo cálculos principais e validações.
 */
public class CalculadoraTest {
    
    private Calculadora calc = new Calculadora();
    
    /**
     * TC001: Recebe uma cadeia válida.
     * Resultado Esperado: Os valores são calculados corretamente.
     */
    @Test
    void TC001_calcularEmissoesCadeiaValido() {
        TC cadeia = new TC(0, "logistica batata", "");
        Double resultado = calc.calcularEmissoesCadeia(cadeia);
        Assert.assertEquals("Passou!!",  0.9d, resultado, 0.0001);
    }

    /**
     * TC002: Recebe uma cadeia de transporte com uma lista de elementos vazia.
     * Resultado Esperado: Lançamento de uma exceção IllegalArgumentException.
     */
    @Test(expected = IllegalArgumentException.class)
    void TC002_calcularEmissoesListaVazia() {
        TC cadeia = new TC(0, "logistica batata", "");
        calc.calcularEmissoesCadeia(cadeia);
    }

    /**
     * TC003: Recebe um cadeia de transporte com uma lsita de elemntos nula.
     * Resultado Esperado: Lançamento de uma exceção NullPointerException.
     */
    @Test(expected = NullPointerException.class)
    void TC003_calcularEmissoesCadeiaListaNula() {
        TC cadeia = new TC(0, "logistica batata", "");
        calc.calcularEmissoesCadeia(cadeia);
    }

    /**
     * TC004: Recebe uma operação de transporte válida.
     * Resultado Esperado: O valor do cálculo correto.
     */
    @Test
    void TC004_calcularEmissaoTOValido() {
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
    void TC005_calcularEmissaoTOListaVazia() {
        TO to = new TO();
        List<FatorEmissao> fatoresEmissao = new LinkedList<FatorEmissao>(); 
        to.setFatoresEmissao(fatoresEmissao);
    }

    /**
     * TC006: Recebe uma operação de transporte com uma lista de fatores de emissões nula
     * Resultado Esperado: Lança uma exceção IllegalArgumentException
     */
    @Test(expected = NullPointerException.class)
    void TC006_calcularEmissaoTOListaNula() {
        TO to = new TO();
        List<FatorEmissao> fatoresEmissao = null; 
        to.setFatoresEmissao(fatoresEmissao);
    }

     /**
     * TC007: Recebe uma operação em hub válida.
     * Resultado Esperado: O valor do cálculo correto.
     */
    @Test
    void TC007_calcularEmissaoHOValido() {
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
    void TC008_calcularEmissaoHOListaVazia() {
        HO ho = new HO();
        FatorEmissao fatorEmissao = new FatorEmissao(); 
        ho.setFatorEmissao(fatorEmissao);
    }

    /**
     * TC009: Recebe uma operação em hub com um fator de emissão nula
     * Resultado Esperado: Lança uma exceção IllegalArgumentException
     */
    @Test(expected = NullPointerException.class)
    void TC009_calcularEmissaoHOListaNula() {
        HO ho = new HO();
        FatorEmissao fatorEmissao = null; 
        ho.setFatorEmissao(fatorEmissao);
    }

    /**
     * TC010: Recebe o volares válidos
     * Resultado Esperado: O resultado do calculo correto das  emissões da cadeia de transporte
     */
    @Test
    void TC010_calcularWTWValido() {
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
    void TC011_calcularWTWInvalidoTTWNulo() {
        Double wtt = 12.1d;

        calc.calcularWTW(null, wtt);
    }

    /**
     * TC012: Recebe o valor de emissões provenientes do consumo de combustível dos veículos nas respetivas atividades de transporte válidos e emissões decorrentes de todo o ciclo de vida de um determinado combustível nulo
     * Resultado Esperado: Lança uma exceção NullPointerException
     */
    @Test(expected = NullPointerException.class)
    void TC012_calcularWTWInvalidoWTTNulo() {
        Double ttw = 15.6d;

        calc.calcularWTW(ttw, null);
    }

    /**
     * TC013: Recebe o valor de emissões provenientes do consumo de combustível dos veículos nas respetivas atividades de transporte abaixo de zero e emissões decorrentes de todo o ciclo de vida de um determinado combustível válido
     * Resultado Esperado: Lança uma exceção IllegalArgumentException
     */
    @Test(expected = IllegalArgumentException.class)
    void TC013_calcularWTWInvalidoWTTAbaixoZero() {
        Double wtt = 12.1d;

        calc.calcularWTW(-13d, wtt);
    }

    /**
     * TC014: Recebe o valor de emissões provenientes do consumo de combustível dos veículos nas respetivas atividades de transporte válidos e emissões decorrentes de todo o ciclo de vida de um determinado combustível abaixo de zero
     * Resultado Esperado: Lança uma exceção IllegalArgumentException
     */
    @Test(expected = IllegalArgumentException.class)
    void TC013_calcularWTWInvalidoTTWAbaixoZero() {
        Double ttw = 15.6d;

        calc.calcularWTW(ttw, -13d);
    }

    /**
     * TC015: Recebe dois valores nulos
     * Resultado Esperado: Lança uma exceção NullPointerException
     */
    @Test(expected = NullPointerException.class)
    void TC015_calcularWTWInvalidoDoisNulo() {
        calc.calcularWTW(null, null);
    }

    /**
     * TC016: Recebe dois valores negativos
     * Resultado Esperado: Lança uma exceção IllegalArgumentException
     */
    @Test(expected = IllegalArgumentException.class)
    void TC016_calcularWTWInvalidoDoisAbaixoZero() {
        calc.calcularWTW(-13d, -13d);
    }

    /**
     * TC017: Recebe o valor de emissãoes e das atividade válidos
     * Resultado Esperado: O valor correto do calculo de emissões
     */
    @Test
    void TC017_calcularIntesidadeValido() {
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
    void TC018_calacularIntesidadeInvalidoEmissaoAbaixoZero() {
        calc.calcularIntensidade(0d, 20d);
    }

    /**
     * TC019: Recebe uma valor de emissão válido, mas um valor de atividade igual ou menor que zero
     * Resultado Esperado: Lança uma exceção IllegalArgumentException
     */
    @Test(expected = IllegalArgumentException.class)
    void TC019_calacularIntesidadeInvalidoAtividadeAbaixoZero() {
        calc.calcularIntensidade(20d, 0d);
    }

    /**
     * TC020: Recebe uma valor de emissão nulo, mas um valor de atividade válido
     * Resultado Esperado: Esperado: Lança uma exceção NullPointerException
     */
    @Test(expected = NullPointerException.class)
    void TC020_calacularIntesidadeInvalidoEmissaoNulo() {
        calc.calcularIntensidade(null, 20d);
    }

    /**
     * TC021: Recebe uma valor de emissão válido, mas um valor de atividade nulo
     * Resultado Esperado: Esperado: Lança uma exceção NullPointerException
     */
    @Test(expected = NullPointerException.class)
    void TC021_calacularIntesidadeInvalidoAtividadeNulo() {
        calc.calcularIntensidade(20d, null);
    }










    /**
     * Verifica o cálculo de emissões para HO com dados válidos.
     */
    @Test
    public void CT_CALC_02_calcularEmissaoHO_valido() {
        HO ho = new HO();
        ho.setConsumoEnergia(300.0);
        FatorEmissao fator = new FatorEmissao(1, "f", null, 1.5);
        ho.setFatorEmissao(fator);

        Calculadora calc = new Calculadora();
        Double resultado = calc.calcularEmissoesHO(ho);

        Assert.assertEquals("", 450.0, resultado, 0.0001);
    }

    /**
     * Valida o limite inferior de distância ao calcular emissões de TO.
     */
    @Test
    public void CT_CALC_03_calcularEmissaoTO_limiteInferior() {
        TO to = new TO();
        to.setDistancia(1.0);
        FatorEmissao fator = new FatorEmissao(1, "f", null, 1.0);
        to.setFatoresEmissao(Arrays.asList(fator));

        Calculadora calc = new Calculadora();
        Double resultado = calc.calcularEmissoesTO(to);

        Assert.assertEquals("", 1.0, resultado, 0.0001);
    }

    /**
     * Verifica o cálculo com distância máxima esperada para TO.
     */
    @Test
    public void CT_CALC_04_calcularEmissaoTO_distanciaMax() {
        TO to = new TO();
        to.setDistancia(1000.0);
        FatorEmissao fator = new FatorEmissao(1, "f", null, 1.0);
        to.setFatoresEmissao(Arrays.asList(fator));

        Calculadora calc = new Calculadora();
        Double resultado = calc.calcularEmissoesTO(to);

        Assert.assertEquals("", 1000.0, resultado, 0.0001);
    }

    /**
     * Garante que distância zero em TO dispara validação.
     */
    @Test(expected = IllegalArgumentException.class)
    public void calcularEmissoesTO_distanciaZero_deveLancarExcecao() {
        TO to = new TO();
        to.setDistancia(0.0);
        FatorEmissao fator = new FatorEmissao(1, "f", null, 1.0);
        to.setFatoresEmissao(Arrays.asList(fator));

        Calculadora calc = new Calculadora();
        calc.calcularEmissoesTO(to);
    }

    /**
     * Verifica que fatores com valor zero são rejeitados.
     */
    @Test(expected = IllegalArgumentException.class)
    public void calcularEmissoesTO_fatorZero_deveLancarExcecao() {
        TO to = new TO();
        to.setDistancia(100.0);
        FatorEmissao fator = new FatorEmissao(1, "f", null, 0.0);
        to.setFatoresEmissao(Arrays.asList(fator));

        Calculadora calc = new Calculadora();
        calc.calcularEmissoesTO(to);
    }

    /**
     * Garante que listas vazias de fatores em TO não são aceitas.
     */
    @Test(expected = IllegalArgumentException.class)
    public void calcularEmissoesTO_semFatores_deveLancarExcecao() {
        TO to = new TO();
        to.setDistancia(100.0);
        to.setFatoresEmissao(Arrays.asList());

        Calculadora calc = new Calculadora();
        calc.calcularEmissoesTO(to);
    }

    /**
     * Verifica validação de transporte nulo no cálculo de TO.
     */
    @Test(expected = IllegalArgumentException.class)
    public void calcularEmissoesTO_transporteNull_deveLancarExcecao() {
        Calculadora calc = new Calculadora();
        calc.calcularEmissoesTO(null);
    }

    /**
     * Certifica que consumo zero em HO lança exceção.
     */
    @Test(expected = IllegalArgumentException.class)
    public void calcularEmissoesHO_consumoZero_deveLancarExcecao() {
        HO ho = new HO();
        ho.setConsumoEnergia(0.0);
        FatorEmissao fator = new FatorEmissao(1, "f", null, 1.0);
        ho.setFatorEmissao(fator);

        Calculadora calc = new Calculadora();
        calc.calcularEmissoesHO(ho);
    }

    /**
     * Garante que HO sem fator causa exceção.
     */
    @Test(expected = IllegalArgumentException.class)
    public void calcularEmissoesHO_fatorNull_deveLancarExcecao() {
        HO ho = new HO();
        ho.setConsumoEnergia(100.0);
        ho.setFatorEmissao(null);

        Calculadora calc = new Calculadora();
        calc.calcularEmissoesHO(ho);
    }

    /**
     * Verifica rejeição de fator de emissão negativo em HO.
     */
    @Test(expected = IllegalArgumentException.class)
    public void calcularEmissoesHO_fatorNegativo_deveLancarExcecao() {
        HO ho = new HO();
        ho.setConsumoEnergia(100.0);
        FatorEmissao fator = new FatorEmissao(1, "f", null, -1.0);
        ho.setFatorEmissao(fator);

        Calculadora calc = new Calculadora();
        calc.calcularEmissoesHO(ho);
    }

    /**
     * Assegura que TO nulo gera retorno nulo ao calcular atividade.
     */
    @Test
    public void calcularAtividadeTO_toNull_retornaNull() {
        Calculadora calc = new Calculadora();
        Assert.assertNull("", calc.calcularAtividadeTO(null));
    }

    /**
     * Confere retorno nulo quando HO inexistente é fornecido.
     */
    @Test
    public void calcularAtividadeHO_hoNull_retornaNull() {
        Calculadora calc = new Calculadora();
        Assert.assertNull("",calc.calcularAtividadeHO(null));
    }

    /**
     * Verifica operações simples de TTW, WTT e WTW.
     */
    @Test
    public void calcularTTW_WTT_WTW_operacoesSimples() {
        Calculadora calc = new Calculadora();
        FatorEmissao fator1 = new FatorEmissao(1, "f1", null, 2.0);
        Double ttw = calc.calcularTTW(10.0, fator1); // 20
        Assert.assertEquals(20.0, ttw, 0.0001);

        FatorEmissao fator2 = new FatorEmissao(2, "f2", null, 3.0);
        Double wtt = calc.calcularWTT(5.0, fator2); // 15
        Assert.assertEquals(15.0, wtt, 0.0001);

        Double wtw = calc.calcularWTW(ttw, wtt); // 35
        Assert.assertEquals(35.0, wtw, 0.0001);
    }
}