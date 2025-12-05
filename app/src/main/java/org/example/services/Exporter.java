package org.example.services;

import org.example.interfaces.IExporter;
import org.example.models.TC;
import org.example.models.TCE;

import java.io.FileWriter;
import java.io.IOException;
import java.io.PrintWriter;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

public class Exporter implements IExporter {

    private static final String REPORTS_DIR = "relatorios";

    /**
     * Cria o diretório de relatórios se não existir.
     */
    private void criarDiretorioRelatorios() throws IOException {
        Path path = Paths.get(REPORTS_DIR);
        if (!Files.exists(path)) {
            Files.createDirectories(path);
        }
    }

    @Override
    public void gerarRelatorioPorElemento(TC cadeiaTransporte) throws NullPointerException {
        // TC056: Valida se a cadeia de transporte é nula
        if (cadeiaTransporte == null) {
            throw new NullPointerException("A cadeia de transporte não pode ser nula");
        }

        // TC057: Valida se a lista de elementos é nula
        if (cadeiaTransporte.getElementos() == null) {
            throw new NullPointerException("A lista de elementos da cadeia de transporte não pode ser nula");
        }

        // TC055: Gera o relatório para cadeia válida
        try {
            criarDiretorioRelatorios();
            
            String timestamp = LocalDateTime.now().format(DateTimeFormatter.ofPattern("dd-MM-yyyy_HH-mm-ss"));
            String nomeArquivo = String.format("%s/relatorio_por_elemento_%s_%s.txt", 
                                              REPORTS_DIR, 
                                              cadeiaTransporte.getNome().replaceAll("\\s+", "_"), 
                                              timestamp);
            
            try (PrintWriter writer = new PrintWriter(new FileWriter(nomeArquivo))) {
                // Cabeçalho do relatório
                writer.println("----------------------------");
                writer.println("RELATÓRIO DE EMISSÕES POR ELEMENTO");
                writer.println("----------------------------");
                writer.println();
                writer.println("Cadeia de Transporte: " + cadeiaTransporte.getNome());
                writer.println("ID: " + cadeiaTransporte.getId());
                writer.println("Descrição: " + cadeiaTransporte.getDescricao());
                writer.println("Data de geração: " + LocalDateTime.now().format(
                    DateTimeFormatter.ofPattern("dd/MM/yyyy HH:mm:ss")));
                writer.println();
                writer.println("----------------------------");
                writer.println();

                // Lista de elementos
                if (cadeiaTransporte.getElementos().isEmpty()) {
                    writer.println("Nenhum elemento encontrado nesta cadeia de transporte.");
                } else {
                    writer.println("Total de elementos: " + cadeiaTransporte.getElementos().size());
                    writer.println();
                    writer.println("----------------------------");
                    
                    int contador = 1;
                    for (TCE elemento : cadeiaTransporte.getElementos()) {
                        writer.println("Elemento #" + contador);
                        writer.println("  ID: " + elemento.getId());
                        writer.println("  Nome: " + elemento.getNome());
                        writer.println("  Tipo: " + elemento.getClass().getSimpleName());
                        // TODO: Adicionar cálculo de emissões quando Calculadora estiver integrada
                        writer.println("  Emissões: [A calcular]");
                        writer.println("----------------------------");
                        contador++;
                    }
                }
                
                writer.println();
                writer.println("----------------------------");
                writer.println("FIM DO RELATÓRIO");
                writer.println("----------------------------");
            }
            
            System.out.println("Relatório guardado em: " + nomeArquivo);
            
        } catch (IOException e) {
            throw new RuntimeException("Erro ao gerar relatório: " + e.getMessage(), e);
        }
    }

    @Override
    public void gerarRelatorioPorTipoDeElemento(TC cadeiaTransporte) throws NullPointerException {
        // TC059: Valida se a cadeia de transporte é nula
        if (cadeiaTransporte == null) {
            throw new NullPointerException("A cadeia de transporte não pode ser nula");
        }

        // TC060: Valida se a lista de elementos é nula
        if (cadeiaTransporte.getElementos() == null) {
            throw new NullPointerException("A lista de elementos da cadeia de transporte não pode ser nula");
        }

        // TC058: Gera o relatório para cadeia válida
        try {
            criarDiretorioRelatorios();
            
            String timestamp = LocalDateTime.now().format(DateTimeFormatter.ofPattern("dd-MM-yyyy_HH-mm-ss"));
            String nomeArquivo = String.format("%s/relatorio_por_tipo_elemento_%s_%s.txt", 
                                              REPORTS_DIR, 
                                              cadeiaTransporte.getNome().replaceAll("\\s+", "_"), 
                                              timestamp);
            
            try (PrintWriter writer = new PrintWriter(new FileWriter(nomeArquivo))) {
                // Cabeçalho do relatório
                writer.println("----------------------------");
                writer.println("RELATÓRIO DE EMISSÕES POR TIPO DE ELEMENTO");
                writer.println("----------------------------");
                writer.println();
                writer.println("Cadeia de Transporte: " + cadeiaTransporte.getNome());
                writer.println("ID: " + cadeiaTransporte.getId());
                writer.println("Descrição: " + cadeiaTransporte.getDescricao());
                writer.println("Data de geração: " + LocalDateTime.now().format(
                    DateTimeFormatter.ofPattern("dd/MM/yyyy HH:mm:ss")));
                writer.println();
                writer.println("----------------------------");
                writer.println();

                if (cadeiaTransporte.getElementos().isEmpty()) {
                    writer.println("Nenhum elemento encontrado nesta cadeia de transporte.");
                } else {
                    java.util.Map<String, java.util.List<TCE>> elementosPorTipo = new java.util.HashMap<>();
                    for (TCE elemento : cadeiaTransporte.getElementos()) {
                        String tipo = elemento.getClass().getSimpleName();
                        elementosPorTipo.computeIfAbsent(tipo, k -> new java.util.ArrayList<>()).add(elemento);
                    }
                    
                    writer.println("Total de elementos: " + cadeiaTransporte.getElementos().size());
                    writer.println("Total de tipos diferentes: " + elementosPorTipo.size());
                    writer.println();
                    writer.println("----------------------------");
                    
                    for (java.util.Map.Entry<String, java.util.List<TCE>> entry : elementosPorTipo.entrySet()) {
                        String tipo = entry.getKey();
                        java.util.List<TCE> elementos = entry.getValue();
                        
                        writer.println();
                        writer.println("Tipo: " + tipo);
                        writer.println("Quantidade: " + elementos.size());
                        writer.println();
                        
                        for (TCE elemento : elementos) {
                            writer.println("  - ID: " + elemento.getId() + " | Nome: " + elemento.getNome());
                        }
                        
                        // TODO: Adicionar cálculo de emissões totais por tipo
                        writer.println("  Emissões totais deste tipo: [A calcular]");
                        writer.println("----------------------------");
                    }
                }
                
                writer.println();
                writer.println("----------------------------");
                writer.println("FIM DO RELATÓRIO");
                writer.println("----------------------------");
            }
            
            System.out.println("Relatório guardado em: " + nomeArquivo);
            
        } catch (IOException e) {
            throw new RuntimeException("Erro ao gerar relatório: " + e.getMessage(), e);
        }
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
