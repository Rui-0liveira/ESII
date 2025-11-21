package org.example;

import org.example.models.FatorEmissao;
import org.example.models.HO;
import org.example.models.TO;
import org.example.services.Calculadora;
import org.junit.Assert;
import org.junit.Test;

import java.util.Arrays;

public class CalculadoraTest {

    @Test
    public void CT_CALC_01_calcularEmissaoTO_valido() {
        TO to = new TO();
        to.setDistancia(100.0);
        FatorEmissao fator = new FatorEmissao(1, "f", null, "Diesel", 1.2);
        to.setFatoresEmissao(Arrays.asList(fator));

        Calculadora calc = new Calculadora();
        Double resultado = calc.calcularEmissoesTO(to);

        Assert.assertEquals(120.0, resultado, 0.0001);
    }

    @Test
    public void CT_CALC_02_calcularEmissaoHO_valido() {
        HO ho = new HO();
        ho.setConsumoEnergia(300.0);
        FatorEmissao fator = new FatorEmissao(1, "f", null, "Electric", 1.5);
        ho.setFatorEmissao(fator);

        Calculadora calc = new Calculadora();
        Double resultado = calc.calcularEmissoesHO(ho);

        Assert.assertEquals(450.0, resultado, 0.0001);
    }

    @Test
    public void CT_CALC_03_calcularEmissaoTO_limiteInferior() {
        TO to = new TO();
        to.setDistancia(1.0);
        FatorEmissao fator = new FatorEmissao(1, "f", null, "Diesel", 1.0);
        to.setFatoresEmissao(Arrays.asList(fator));

        Calculadora calc = new Calculadora();
        Double resultado = calc.calcularEmissoesTO(to);

        Assert.assertEquals(1.0, resultado, 0.0001);
    }

    @Test
    public void CT_CALC_04_calcularEmissaoTO_distanciaMax() {
        TO to = new TO();
        to.setDistancia(1000.0);
        FatorEmissao fator = new FatorEmissao(1, "f", null, "Diesel", 1.0);
        to.setFatoresEmissao(Arrays.asList(fator));

        Calculadora calc = new Calculadora();
        Double resultado = calc.calcularEmissoesTO(to);

        Assert.assertEquals(1000.0, resultado, 0.0001);
    }

    @Test(expected = IllegalArgumentException.class)
    public void calcularIntensidade_atividadeZero_deveLancarExcecao() {
        Calculadora calc = new Calculadora();
        calc.calcularIntensidade(100.0, 0.0);
    }

    @Test(expected = IllegalArgumentException.class)
    public void calcularEmissoesTO_distanciaZero_deveLancarExcecao() {
        TO to = new TO();
        to.setDistancia(0.0);
        FatorEmissao fator = new FatorEmissao(1, "f", null, "Diesel", 1.0);
        to.setFatoresEmissao(Arrays.asList(fator));

        Calculadora calc = new Calculadora();
        calc.calcularEmissoesTO(to);
    }

    @Test(expected = IllegalArgumentException.class)
    public void calcularEmissoesTO_fatorZero_deveLancarExcecao() {
        TO to = new TO();
        to.setDistancia(100.0);
        FatorEmissao fator = new FatorEmissao(1, "f", null, "Diesel", 0.0);
        to.setFatoresEmissao(Arrays.asList(fator));

        Calculadora calc = new Calculadora();
        calc.calcularEmissoesTO(to);
    }

    @Test(expected = IllegalArgumentException.class)
    public void calcularEmissoesTO_semFatores_deveLancarExcecao() {
        TO to = new TO();
        to.setDistancia(100.0);
        to.setFatoresEmissao(Arrays.asList());

        Calculadora calc = new Calculadora();
        calc.calcularEmissoesTO(to);
    }

    @Test(expected = IllegalArgumentException.class)
    public void calcularEmissoesTO_transporteNull_deveLancarExcecao() {
        Calculadora calc = new Calculadora();
        calc.calcularEmissoesTO(null);
    }

    @Test(expected = IllegalArgumentException.class)
    public void calcularEmissoesHO_consumoZero_deveLancarExcecao() {
        HO ho = new HO();
        ho.setConsumoEnergia(0.0);
        FatorEmissao fator = new FatorEmissao(1, "f", null, "Electric", 1.0);
        ho.setFatorEmissao(fator);

        Calculadora calc = new Calculadora();
        calc.calcularEmissoesHO(ho);
    }

    @Test(expected = IllegalArgumentException.class)
    public void calcularEmissoesHO_fatorNull_deveLancarExcecao() {
        HO ho = new HO();
        ho.setConsumoEnergia(100.0);
        ho.setFatorEmissao(null);

        Calculadora calc = new Calculadora();
        calc.calcularEmissoesHO(ho);
    }

    @Test(expected = IllegalArgumentException.class)
    public void calcularEmissoesHO_fatorNegativo_deveLancarExcecao() {
        HO ho = new HO();
        ho.setConsumoEnergia(100.0);
        FatorEmissao fator = new FatorEmissao(1, "f", null, "Electric", -1.0);
        ho.setFatorEmissao(fator);

        Calculadora calc = new Calculadora();
        calc.calcularEmissoesHO(ho);
    }

    @Test
    public void calcularAtividadeTO_toNull_retornaNull() {
        Calculadora calc = new Calculadora();
        Assert.assertNull(calc.calcularAtividadeTO(null));
    }

    @Test
    public void calcularAtividadeHO_hoNull_retornaNull() {
        Calculadora calc = new Calculadora();
        Assert.assertNull(calc.calcularAtividadeHO(null));
    }

    @Test
    public void calcularTTW_WTT_WTW_operacoesSimples() {
        Calculadora calc = new Calculadora();
        FatorEmissao fator1 = new FatorEmissao(1, "f1", null, "Diesel", 2.0);
        Double ttw = calc.calcularTTW(10.0, fator1); // 20
        Assert.assertEquals(20.0, ttw, 0.0001);

        FatorEmissao fator2 = new FatorEmissao(2, "f2", null, "Diesel", 3.0);
        Double wtt = calc.calcularWTT(5.0, fator2); // 15
        Assert.assertEquals(15.0, wtt, 0.0001);

        Double wtw = calc.calcularWTW(ttw, wtt); // 35
        Assert.assertEquals(35.0, wtw, 0.0001);
    }
}