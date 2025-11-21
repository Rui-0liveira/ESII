package org.example.interfaces;

import org.example.models.TC;

public interface IExporter {
    String gerarRelatorio_por_Elemento(TC cadeiaTransporte);
    
    String gerarRelatorioPorTipo_de_Elemento(TC cadeiaTransporte);
    
    String gerarRelatorio_por_Caracteristicas(TC cadeiaTransporte);
    
    String gerarRelatorio_Grade_to_Gate(TC cadeiaTransporte);
}
