package org.example.services;

import org.example.interfaces.IExporter;
import org.example.models.TC;

public class Exporter implements IExporter {

    @Override
    public void gerarRelatorioPorElemento(TC cadeiaTransporte) throws NullPointerException {
        validarCadeia(cadeiaTransporte);
        // Implementação futura: gerar documento detalhado por elemento.
    }

    @Override
    public void gerarRelatorioPorTipoDeElemento(TC cadeiaTransporte) throws NullPointerException {
        validarCadeia(cadeiaTransporte);
        // Implementação futura: agrupar emissões por tipo de elemento e exportar.
    }

    @Override
    public void gerarRelatorioPorCaracteristicas(TC cadeiaTransporte) throws NullPointerException {
        validarCadeia(cadeiaTransporte);
        // Implementação futura: relatório baseado em características específicas.
    }

    @Override
    public void gerarRelatorioGateToDate(TC cadeiaTransporte) throws NullPointerException {
        validarCadeia(cadeiaTransporte);
        // Implementação futura: relatório consolidado Gate-to-Date.
    }

    private void validarCadeia(TC cadeiaTransporte) {
        if (cadeiaTransporte == null) {
            throw new NullPointerException("A cadeia de transporte não pode ser nula.");
        }
        if (cadeiaTransporte.getElementos() == null) {
            throw new NullPointerException("A lista de elementos da cadeia não pode ser nula.");
        }
    }
}
