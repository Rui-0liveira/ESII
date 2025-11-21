package org.example.interfaces;

import org.example.models.TC;

/**
 * Interface responsável pela exportação dos documentos dos relatórios
 */
public interface IExporter {

    /**
     * Método responsável por gerar um relatório de emissões por cada elemento
     * @param cadeiaTransporte cadeia de transportes a qual se que exportar o relatorio por cada elemento
     * @throws NullPointerException caso a cadeia de transportes seja nula
     */
    void gerarRelatorioPorElemento(TC cadeiaTransporte) throws NullPointerException;
    
    /**
     * Método responsável por gerar um relatório de emissões por cada tipo de elemento
     * @param cadeiaTransporte cadeia de transportes a qual se que exportar o relatorio de emissões por cada tipo de elemento
     * @throws NullPointerException caso a cadeia de transportes seja nula
     */
    void gerarRelatorioPorTipoDeElemento(TC cadeiaTransporte) throws NullPointerException;
    
    /**
     * Método responsável por gerar um relatório emissões por cada caracteristica
     * @param cadeiaTransporte cadeia de transportes a qual se que exportar o relatorio de emissões por caracteristica
     * @throws NullPointerException caso a cadeia de transportes seja nula
     */
    void gerarRelatorioPorCaracteristicas(TC cadeiaTransporte) throws NullPointerException;
    
    /**
     * Método responsável por gerar um relatório geral de emissões
     * @param cadeiaTransporte cadeia de transportes a qual se que exportar o relatorio geral de emissões
     * @throws NullPointerException caso a cadeia de transportes seja nula
     */
    void gerarRelatorioGateToDate(TC cadeiaTransporte) throws NullPointerException;
}
