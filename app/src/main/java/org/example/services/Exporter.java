package org.example.services;

import org.example.interfaces.IExporter;
import org.example.models.TC;
import org.example.models.TCE;
import org.example.models.TO;
import org.example.models.HO;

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
    private final Calculadora calculadora;

    public Exporter() {
        this.calculadora = new Calculadora();
    }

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
                    double emissaoTotal = 0.0;
                    
                    for (TCE elemento : cadeiaTransporte.getElementos()) {
                        writer.println("Elemento #" + contador);
                        writer.println("  ID: " + elemento.getId());
                        writer.println("  Nome: " + elemento.getNome());
                        writer.println("  Tipo: " + elemento.getClass().getSimpleName());
                        
                        try {
                            Double emissao = null;
                            if (elemento instanceof TO) {
                                emissao = calculadora.calcularEmissoesTO((TO) elemento);
                            } else if (elemento instanceof HO) {
                                emissao = calculadora.calcularEmissoesHO((HO) elemento);
                            }
                            
                            if (emissao != null) {
                                writer.println("  Emissões: " + String.format("%.2f", emissao) + " kg CO₂");
                                emissaoTotal += emissao;
                            } else {
                                writer.println("  Emissões: N/A");
                            }
                        } catch (Exception e) {
                            writer.println("  Emissões: Erro - " + e.getMessage());
                        }
                        
                        writer.println("----------------------------");
                        contador++;
                    }
                    
                    writer.println();
                    writer.println("TOTAL DE EMISSÕES: " + String.format("%.2f", emissaoTotal) + " kg CO₂");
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
                    java.util.List<TO> operacoesTO = new java.util.ArrayList<>();
                    java.util.List<HO> operacoesHO = new java.util.ArrayList<>();
                    
                    for (TCE elemento : cadeiaTransporte.getElementos()) {
                        if (elemento instanceof TO) {
                            operacoesTO.add((TO) elemento);
                        } else if (elemento instanceof HO) {
                            operacoesHO.add((HO) elemento);
                        }
                    }
                    
                    writer.println("Total de elementos: " + cadeiaTransporte.getElementos().size());
                    writer.println("  • Operações de Transporte (TO): " + operacoesTO.size());
                    writer.println("  • Operações de Hub (HO): " + operacoesHO.size());
                    writer.println();
                    writer.println("----------------------------");
                    
                    double emissaoTotalTO = 0.0;
                    double emissaoTotalHO = 0.0;
                    
                    if (!operacoesTO.isEmpty()) {
                        writer.println();
                        writer.println("OPERAÇÕES DE TRANSPORTE (TO)");
                        writer.println();
                        
                        for (TO to : operacoesTO) {
                            writer.println("  • " + to.getNome() + " (ID: " + to.getId() + ")");
                            try {
                                Double emissao = calculadora.calcularEmissoesTO(to);
                                if (emissao != null) {
                                    writer.println("    Emissões: " + String.format("%.2f", emissao) + " kg CO₂");
                                    emissaoTotalTO += emissao;
                                } else {
                                    writer.println("    Emissões: N/A");
                                }
                            } catch (Exception e) {
                                writer.println("    Emissões: Erro - " + e.getMessage());
                            }
                        }
                        writer.println();
                        writer.println("Total (TO): " + String.format("%.2f", emissaoTotalTO) + " kg CO₂");
                        writer.println("----------------------------");
                    }
                    
                    if (!operacoesHO.isEmpty()) {
                        writer.println();
                        writer.println("OPERAÇÕES DE HUB (HO)");
                        writer.println();
                        
                        for (HO ho : operacoesHO) {
                            writer.println("  • " + ho.getNome() + " (ID: " + ho.getId() + ")");
                            try {
                                Double emissao = calculadora.calcularEmissoesHO(ho);
                                if (emissao != null) {
                                    writer.println("    Emissões: " + String.format("%.2f", emissao) + " kg CO₂");
                                    emissaoTotalHO += emissao;
                                } else {
                                    writer.println("    Emissões: N/A");
                                }
                            } catch (Exception e) {
                                writer.println("    Emissões: Erro - " + e.getMessage());
                            }
                        }
                        writer.println();
                        writer.println("Total (HO): " + String.format("%.2f", emissaoTotalHO) + " kg CO₂");
                        writer.println("----------------------------");
                    }
                    
                    writer.println();
                    writer.println("TOTAL GERAL: " + String.format("%.2f", emissaoTotalTO + emissaoTotalHO) + " kg CO₂");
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
