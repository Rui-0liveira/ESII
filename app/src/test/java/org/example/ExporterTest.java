package org.example;
import org.example.models.HO;
import org.example.models.TC;
import org.example.models.TO;
import org.example.services.Exporter;
import org.example.enums.ModoTransporteEnum;
import org.example.enums.TipoCombustivelEnum;
import org.example.enums.TipoFatorEmissaoEnum;
import org.example.models.FatorEmissao;

import org.junit.Before;
import org.junit.Test;

import java.util.ArrayList;
import java.io.File;
import java.util.List;

import static org.junit.Assert.*;

/**
 * Classe de testes para a classe Exporter.
 */
public class ExporterTest {

    private Exporter exporter;
    private TC cadeiaTransporteValida;
    private TC cadeiaTransporteComListaNula;
    private TC cadeiaComElementosTO;
    private TC cadeiaComElementosHO;
    private TC cadeiaComElementosMistos;

    private static final String REPORTS_DIR = "relatorios";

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

        // Cadeia com elementos TO
        cadeiaComElementosTO = new TC(3, "Cadeia TO", "Cadeia com operações de transporte");
        List<org.example.models.TCE> elementosTO = new ArrayList<>();
        
        TO to1 = new TO("TO1", "Transporte Rodoviário", ModoTransporteEnum.RODOVIARIO, 100.0, 15.0, 
                       "Caminhão", TipoCombustivelEnum.DIESEL, 0.8, 0.5);
        FatorEmissao fe1 = new FatorEmissao(TipoFatorEmissaoEnum.TTW, "DIESEL", 2.68);
        to1.setFatoresEmissao(List.of(fe1));
        elementosTO.add(to1);
        
        TO to2 = new TO("TO2", "Transporte Marítimo", ModoTransporteEnum.MARITIMO, 500.0, 50.0, 
                       "Navio", TipoCombustivelEnum.DIESEL, 0.9, 0.3);
        FatorEmissao fe2 = new FatorEmissao(TipoFatorEmissaoEnum.WTW, "DIESEL", 3.2);
        to2.setFatoresEmissao(List.of(fe2));
        elementosTO.add(to2);
        
        cadeiaComElementosTO.setElementos(elementosTO);

         // Cadeia com elementos HO
        cadeiaComElementosHO = new TC(4, "Cadeia HO", "Cadeia com operações de hub");
        List<org.example.models.TCE> elementosHO = new ArrayList<>();
        
        HO ho1 = new HO("HO1", "Hub Central", 150.0, 0.85);
        FatorEmissao feHub1 = new FatorEmissao(TipoFatorEmissaoEnum.TTW, "ELETRICIDADE", 0.5);
        ho1.setFatorEmissao(feHub1);
        elementosHO.add(ho1);
        
        HO ho2 = new HO("HO2", "Hub Regional", 80.0, 0.75);
        FatorEmissao feHub2 = new FatorEmissao(TipoFatorEmissaoEnum.WTW, "ELETRICIDADE", 0.6);
        ho2.setFatorEmissao(feHub2);
        elementosHO.add(ho2);
        
        cadeiaComElementosHO.setElementos(elementosHO);
        
        // Cadeia com elementos mistos
        cadeiaComElementosMistos = new TC(5, "Cadeia Mista", "Cadeia com TO e HO");
        List<org.example.models.TCE> elementosMistos = new ArrayList<>();
        
        TO to3 = new TO("TO3", "Transporte Ferroviário", ModoTransporteEnum.FERROVIARIO, 200.0, 30.0, 
                       "Trem", TipoCombustivelEnum.ELETRICIDADE, 0.85, 0.4);
        FatorEmissao fe3 = new FatorEmissao(TipoFatorEmissaoEnum.TTW, "ELETRICIDADE", 0.8);
        to3.setFatoresEmissao(List.of(fe3));
        elementosMistos.add(to3);
        
        HO ho3 = new HO("HO3", "Hub Intermediário", 100.0, 0.9);
        FatorEmissao feHub3 = new FatorEmissao(TipoFatorEmissaoEnum.TTW, "ELETRICIDADE", 0.55);
        ho3.setFatorEmissao(feHub3);
        elementosMistos.add(ho3);
        
        TO to4 = new TO("TO4", "Transporte Aéreo", ModoTransporteEnum.AEREO, 1500.0, 20.0, 
                       "Avião", TipoCombustivelEnum.QUEROSENE, 0.7, 0.6);
        FatorEmissao fe4 = new FatorEmissao(TipoFatorEmissaoEnum.WTW, "QUEROSENE", 3.5);
        to4.setFatoresEmissao(List.of(fe4));
        elementosMistos.add(to4);
        
        cadeiaComElementosMistos.setElementos(elementosMistos);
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
     * TC058: Gera relatório por elemento com cadeia contendo elementos TO.
     * Resultado Esperado: Documento criado com sucesso e arquivo existe.
     */
    @Test
    public void TC058_gerarRelatorioPorElemento_cadeiaComTO() {
        try {
            exporter.gerarRelatorioPorElemento(cadeiaComElementosTO);
            
            // Verificar se o diretório foi criado
            File reportsDir = new File(REPORTS_DIR);
            assertTrue("Diretório de relatórios deve existir", reportsDir.exists());
            assertTrue("Deve ser um diretório", reportsDir.isDirectory());
            
            // Verificar se pelo menos um arquivo foi criado
            File[] files = reportsDir.listFiles((dir, name) -> name.startsWith("relatorio_por_elemento"));
            assertNotNull("Deve haver arquivos no diretório", files);
            assertTrue("Deve ter criado pelo menos um arquivo", files.length > 0);
        } catch (Exception e) {
            fail("Não deveria lançar exceção: " + e.getMessage());
        }
    }
    
    /**
     * TC059: Gera relatório por elemento com cadeia contendo elementos HO.
     * Resultado Esperado: Documento criado com sucesso.
     */
    @Test
    public void TC059_gerarRelatorioPorElemento_cadeiaComHO() {
        try {
            exporter.gerarRelatorioPorElemento(cadeiaComElementosHO);
            
            File reportsDir = new File(REPORTS_DIR);
            assertTrue("Diretório de relatórios deve existir", reportsDir.exists());
            
            File[] files = reportsDir.listFiles((dir, name) -> name.startsWith("relatorio_por_elemento"));
            assertNotNull("Deve haver arquivos no diretório", files);
            assertTrue("Deve ter criado pelo menos um arquivo", files.length > 0);
        } catch (Exception e) {
            fail("Não deveria lançar exceção: " + e.getMessage());
        }
    }
    
    /**
     * TC060: Gera relatório por elemento com cadeia contendo elementos mistos (TO e HO).
     * Resultado Esperado: Documento criado com sucesso processando ambos os tipos.
     */
    @Test
    public void TC060_gerarRelatorioPorElemento_cadeiaComElementosMistos() {
        try {
            exporter.gerarRelatorioPorElemento(cadeiaComElementosMistos);
            
            File reportsDir = new File(REPORTS_DIR);
            File[] files = reportsDir.listFiles((dir, name) -> name.startsWith("relatorio_por_elemento"));
            assertNotNull(files);
            assertTrue(files.length > 0);
            
            // Verificar que o arquivo tem conteúdo
            assertTrue("Arquivo deve ter conteúdo", files[0].length() > 0);
        } catch (Exception e) {
            fail("Não deveria lançar exceção: " + e.getMessage());
        }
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
     * TC061: Gera relatório por tipo de elemento com cadeia contendo apenas TO.
     * Resultado Esperado: Documento criado agrupando corretamente.
     */
    @Test
    public void TC061_gerarRelatorioPorTipoDeElemento_cadeiaComTO() {
        try {
            exporter.gerarRelatorioPorTipoDeElemento(cadeiaComElementosTO);
            
            File reportsDir = new File(REPORTS_DIR);
            File[] files = reportsDir.listFiles((dir, name) -> name.startsWith("relatorio_por_tipo_elemento"));
            assertNotNull("Deve haver arquivos criados", files);
            assertTrue("Deve ter criado pelo menos um arquivo", files.length > 0);
        } catch (Exception e) {
            fail("Não deveria lançar exceção: " + e.getMessage());
        }
    }
    
    /**
     * TC062: Gera relatório por tipo de elemento com cadeia contendo apenas HO.
     * Resultado Esperado: Documento criado agrupando corretamente.
     */
    @Test
    public void TC062_gerarRelatorioPorTipoDeElemento_cadeiaComHO() {
        try {
            exporter.gerarRelatorioPorTipoDeElemento(cadeiaComElementosHO);
            
            File reportsDir = new File(REPORTS_DIR);
            File[] files = reportsDir.listFiles((dir, name) -> name.startsWith("relatorio_por_tipo_elemento"));
            assertNotNull(files);
            assertTrue(files.length > 0);
        } catch (Exception e) {
            fail("Não deveria lançar exceção: " + e.getMessage());
        }
    }
    
    /**
     * TC063: Gera relatório por tipo de elemento com cadeia mista.
     * Resultado Esperado: Documento criado separando TO e HO corretamente.
     */
    @Test
    public void TC063_gerarRelatorioPorTipoDeElemento_cadeiaComElementosMistos() {
        try {
            exporter.gerarRelatorioPorTipoDeElemento(cadeiaComElementosMistos);
            
            File reportsDir = new File(REPORTS_DIR);
            File[] files = reportsDir.listFiles((dir, name) -> name.startsWith("relatorio_por_tipo_elemento"));
            assertNotNull(files);
            assertTrue(files.length > 0);
            assertTrue("Arquivo deve ter conteúdo significativo", files[0].length() > 100);
        } catch (Exception e) {
            fail("Não deveria lançar exceção: " + e.getMessage());
        }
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
