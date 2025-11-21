package org.example.services;

import org.example.interfaces.IExporter;
import org.example.models.TC;

public class Exporter implements IExporter {
    
    @Override
    public String gerarRelatorio_por_Elemento(TC cadeiaTransporte) {
        return null;
    }

    @Override
    public String gerarRelatorioPorTipo_de_Elemento(TC cadeiaTransporte) {
        return null;
    }

    @Override
    public String gerarRelatorio_por_Caracteristicas(TC cadeiaTransporte) {
        return null;
    }

    @Override
    public String gerarRelatorio_Grade_to_Gate(TC cadeiaTransporte) {
        return null;
    }
}
