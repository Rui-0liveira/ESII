package org.example;

import org.example.models.TC;
import org.example.services.Exporter;
import org.junit.Before;
import org.junit.Test;

import java.util.ArrayList;

import static org.junit.Assert.*;

/**
 * Classe de testes para a classe Exporter.
 */
public class ExporterTest {

    private Exporter exporter;
    private TC cadeiaTransporteValida;
    private TC cadeiaTransporteComListaNula;

    /**
     * Configuração inicial executada antes de cada teste.
     * Inicializa as classes necessárias para os cenários de teste.
     */
    @Before
    public void setUp() {
        exporter = new Exporter();
        
        cadeiaTransporteValida = new TC(1, "Cadeia Teste", "Descrição de teste");
        cadeiaTransporteValida.setElementos(new ArrayList<>());
        
        cadeiaTransporteComListaNula = new TC(2, "Cadeia Lista Nula", "Lista TCE é nula");
        cadeiaTransporteComListaNula.setElementos(null);
    }

    /**
     * TC055: Recebe uma cadeia de transporte válida.
     * Resultado Esperado: Documento criado com sucesso.
     */
    @Test
    public void TC055_gerarRelatorioPorElemento_cadeiaValida() {
        try {
            exporter.gerarRelatorioPorElemento(cadeiaTransporteValida);
        } catch (Exception e) {
            fail(e.getMessage());
        }
    }

    /**
     * TC056: Recebe uma cadeia de transporte inválida (Null).
     * Resultado Esperado: Lança uma exceção NullPointerException.
     */
    @Test(expected = NullPointerException.class)
    public void TC056_gerarRelatorioPorElemento_cadeiaNula() {
        exporter.gerarRelatorioPorElemento(null);
    }

    /**
     * TC057: Recebe uma cadeia de transporte inválida (lista de TCE Null).
     * Resultado Esperado: Lança uma exceção NullPointerException.
     */
    @Test(expected = NullPointerException.class)
    public void TC057_gerarRelatorioPorElemento_listaTCENula() {
        exporter.gerarRelatorioPorElemento(cadeiaTransporteComListaNula);
    }

    /**
     * TC058: Recebe uma cadeia de transporte válida.
     * Resultado Esperado: Documento criado com sucesso.
     */
    @Test
    public void TC058_gerarRelatorioPorTipoDeElemento_cadeiaValida() {
        try {
            exporter.gerarRelatorioPorTipoDeElemento(cadeiaTransporteValida);
            // TODO: Quando implementado, verificar se o arquivo foi criado
        } catch (Exception e) {
            fail(e.getMessage());
        }
    }

    /**
     * TC059: Recebe uma cadeia de transporte inválida (Null).
     * Resultado Esperado: Lança uma exceção NullPointerException.
     */
    @Test(expected = NullPointerException.class)
    public void TC059_gerarRelatorioPorTipoDeElemento_cadeiaNula() {
        exporter.gerarRelatorioPorTipoDeElemento(null);
    }

    /**
     * TC060: Recebe uma cadeia de transporte inválida (lista de TCE Null).
     * Resultado Esperado: Lança uma exceção NullPointerException.
     */
    @Test(expected = NullPointerException.class)
    public void TC060_gerarRelatorioPorTipoDeElemento_listaTCENula() {
        exporter.gerarRelatorioPorTipoDeElemento(cadeiaTransporteComListaNula);
    }

    /**
     * TC061: Recebe uma cadeia de transporte válida.
     * Resultado Esperado: Documento criado com sucesso.
     */
    @Test
    public void TC061_gerarRelatorioPorCaracteristicas_cadeiaValida() {
        try {
            exporter.gerarRelatorioPorCaracteristicas(cadeiaTransporteValida);
        } catch (Exception e) {
            fail(e.getMessage());
        }
    }

    /**
     * TC062: Recebe uma cadeia de transporte inválida (Null).
     * Resultado Esperado: Lança uma exceção NullPointerException.
     */
    @Test(expected = NullPointerException.class)
    public void TC062_gerarRelatorioPorCaracteristicas_cadeiaNula() {
        exporter.gerarRelatorioPorCaracteristicas(null);
    }

    /**
     * TC063: Recebe uma cadeia de transporte inválida (lista de TCE Null).
     * Resultado Esperado: Lança uma exceção NullPointerException.
     */
    @Test(expected = NullPointerException.class)
    public void TC063_gerarRelatorioPorCaracteristicas_listaTCENula() {
        exporter.gerarRelatorioPorCaracteristicas(cadeiaTransporteComListaNula);
    }

    /**
     * TC064: Recebe uma cadeia de transporte válida.
     * Resultado Esperado: Documento criado com sucesso.
     */
    @Test
    public void TC064_gerarRelatorioGateToDate_cadeiaValida() {
        try {
            exporter.gerarRelatorioGateToDate(cadeiaTransporteValida);
        } catch (Exception e) {
            fail(e.getMessage());
        }
    }

    /**
     * TC065: Recebe uma cadeia de transporte inválida (Null).
     * Resultado Esperado: Lança uma exceção NullPointerException.
     */
    @Test(expected = NullPointerException.class)
    public void TC065_gerarRelatorioGateToDate_cadeiaNula() {
        exporter.gerarRelatorioGateToDate(null);
    }

    /**
     * TC066: Recebe uma cadeia de transporte inválida (lista de TCE Null).
     * Resultado Esperado: Lança uma exceção NullPointerException.
     */
    @Test(expected = NullPointerException.class)
    public void TC066_gerarRelatorioGateToDate_listaTCENula() {
        exporter.gerarRelatorioGateToDate(cadeiaTransporteComListaNula);
    }
}
