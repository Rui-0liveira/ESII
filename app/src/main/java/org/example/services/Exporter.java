package org.example.services;

import org.example.interfaces.IExporter;
import org.example.models.TC;

public class Exporter implements IExporter {

    @Override
    public void gerarRelatorioPorElemento(TC cadeiaTransporte) throws NullPointerException {
        throw new UnsupportedOperationException("Unimplemented method 'gerarRelatorioPorElemento'");
    }

    @Override
    public void gerarRelatorioPorTipoDeElemento(TC cadeiaTransporte) throws NullPointerException {
        throw new UnsupportedOperationException("Unimplemented method 'gerarRelatorioPorTipoDeElemento'");
    }

    @Override
    public void gerarRelatorioPorCaracteristicas(TC cadeiaTransporte) throws NullPointerException {
        throw new UnsupportedOperationException("Unimplemented method 'gerarRelatorioPorCaracteristicas'");
    }

    @Override
    public void gerarRelatorioGateToDate(TC cadeiaTransporte) throws NullPointerException {
        throw new UnsupportedOperationException("Unimplemented method 'gerarRelatorioGateToDate'");
    }
}
