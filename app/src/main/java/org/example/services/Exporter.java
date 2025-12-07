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
    private static final String SEPARATOR = "----------------------------";
    private static final String FORMAT_DECIMAL = "%.2f";
    private static final String UNIT_CO2 = " kg CO\u2082";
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
        validarCadeia(cadeiaTransporte);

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
                writer.println(SEPARATOR);
                writer.println("RELATÓRIO DE EMISSÕES POR ELEMENTO");
                writer.println(SEPARATOR);
                writer.println();
                writer.println("Cadeia de Transporte: " + cadeiaTransporte.getNome());
                writer.println("ID: " + cadeiaTransporte.getId());
                writer.println("Descrição: " + cadeiaTransporte.getDescricao());
                writer.println("Data de geração: " + LocalDateTime.now().format(
                    DateTimeFormatter.ofPattern("dd/MM/yyyy HH:mm:ss")));
                writer.println();
                writer.println(SEPARATOR);
                writer.println();

                // Lista de elementos
                if (cadeiaTransporte.getElementos().isEmpty()) {
                    writer.println("Nenhum elemento encontrado nesta cadeia de transporte.");
                } else {
                    writer.println("Total de elementos: " + cadeiaTransporte.getElementos().size());
                    writer.println();
                    writer.println(SEPARATOR);
                    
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
                                writer.println("  Emissões: " + String.format(FORMAT_DECIMAL, emissao) + UNIT_CO2);
                                emissaoTotal += emissao;
                            } else {
                                writer.println("  Emissões: N/A");
                            }
                        } catch (Exception e) {
                            writer.println("  Emissões: Erro - " + e.getMessage());
                        }
                        
                        writer.println(SEPARATOR);
                        contador++;
                    }
                    
                    writer.println();
                    writer.println("TOTAL DE EMISSÕES: " + String.format(FORMAT_DECIMAL, emissaoTotal) + UNIT_CO2);
                }
                
                writer.println();
                writer.println(SEPARATOR);
                writer.println("FIM DO RELATÓRIO");
                writer.println(SEPARATOR);
            }
            
        } catch (IOException e) {
            throw new RuntimeException("Erro ao gerar relatório: " + e.getMessage(), e);
        }
    }

    @Override
    public void gerarRelatorioPorTipoDeElemento(TC cadeiaTransporte) throws NullPointerException {
        validarCadeia(cadeiaTransporte);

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
                writer.println(SEPARATOR);
                writer.println("RELATÓRIO DE EMISSÕES POR TIPO DE ELEMENTO");
                writer.println(SEPARATOR);
                writer.println();
                writer.println("Cadeia de Transporte: " + cadeiaTransporte.getNome());
                writer.println("ID: " + cadeiaTransporte.getId());
                writer.println("Descrição: " + cadeiaTransporte.getDescricao());
                writer.println("Data de geração: " + LocalDateTime.now().format(
                    DateTimeFormatter.ofPattern("dd/MM/yyyy HH:mm:ss")));
                writer.println();
                writer.println(SEPARATOR);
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
                    writer.println(SEPARATOR);
                    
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
                                    writer.println("    Emissões: " + String.format(FORMAT_DECIMAL, emissao) + UNIT_CO2);
                                    emissaoTotalTO += emissao;
                                } else {
                                    writer.println("    Emissões: N/A");
                                }
                            } catch (Exception e) {
                                writer.println("    Emissões: Erro - " + e.getMessage());
                            }
                        }
                        writer.println();
                        writer.println("Total (TO): " + String.format(FORMAT_DECIMAL, emissaoTotalTO) + UNIT_CO2);
                        writer.println(SEPARATOR);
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
                                    writer.println("    Emissões: " + String.format(FORMAT_DECIMAL, emissao) + UNIT_CO2);
                                    emissaoTotalHO += emissao;
                                } else {
                                    writer.println("    Emissões: N/A");
                                }
                            } catch (Exception e) {
                                writer.println("    Emissões: Erro - " + e.getMessage());
                            }
                        }
                        writer.println();
                        writer.println("Total (HO): " + String.format(FORMAT_DECIMAL, emissaoTotalHO) + UNIT_CO2);
                        writer.println(SEPARATOR);
                    }
                    
                    writer.println();
                    writer.println("TOTAL GERAL: " + String.format(FORMAT_DECIMAL, emissaoTotalTO + emissaoTotalHO) + UNIT_CO2);
                }
                
                writer.println();
                writer.println(SEPARATOR);
                writer.println("FIM DO RELATÓRIO");
                writer.println(SEPARATOR);
            }
            
        } catch (IOException e) {
            throw new RuntimeException("Erro ao gerar relatório: " + e.getMessage(), e);
        }
    }

    @Override
    public void gerarRelatorioPorCaracteristicas(TC cadeiaTransporte) throws NullPointerException {
        validarCadeia(cadeiaTransporte);
        
        try {
            criarDiretorioRelatorios();
            
            String timestamp = LocalDateTime.now().format(DateTimeFormatter.ofPattern("dd-MM-yyyy_HH-mm-ss"));
            String nomeArquivo = String.format("%s/relatorio_por_caracteristicas_%s_%s.txt", 
                                              REPORTS_DIR, 
                                              cadeiaTransporte.getNome().replaceAll("\\s+", "_"), 
                                              timestamp);
            
            try (PrintWriter writer = new PrintWriter(new FileWriter(nomeArquivo))) {
                // Cabeçalho do relatório
                writer.println(SEPARATOR);
                writer.println("RELATÓRIO DE EMISSÕES POR CARACTERÍSTICAS");
                writer.println(SEPARATOR);
                writer.println();
                writer.println("Cadeia de Transporte: " + cadeiaTransporte.getNome());
                writer.println("ID: " + cadeiaTransporte.getId());
                writer.println("Descrição: " + cadeiaTransporte.getDescricao());
                writer.println("Data de geração: " + LocalDateTime.now().format(
                    DateTimeFormatter.ofPattern("dd/MM/yyyy HH:mm:ss")));
                writer.println();
                writer.println(SEPARATOR);
                writer.println();
                
                if (cadeiaTransporte.getElementos().isEmpty()) {
                    writer.println("Nenhum elemento encontrado nesta cadeia de transporte.");
                } else {
                    // Filtrar apenas operações de transporte (TO)
                    java.util.List<TO> operacoesTO = new java.util.ArrayList<>();
                    for (TCE elemento : cadeiaTransporte.getElementos()) {
                        if (elemento instanceof TO) {
                            operacoesTO.add((TO) elemento);
                        }
                    }
                    
                    if (operacoesTO.isEmpty()) {
                        writer.println("Nenhuma operação de transporte (TO) encontrada nesta cadeia.");
                    } else {
                        // Agrupamento por Modo de Transporte
                        writer.println("═════════════════════════════════════════════");
                        writer.println("1. AGRUPAMENTO POR MODO DE TRANSPORTE");
                        writer.println("═════════════════════════════════════════════");
                        writer.println();
                        agruparPorModo(operacoesTO, writer);
                        
                        // Agrupamento por Faixas de Distância
                        writer.println();
                        writer.println("═════════════════════════════════════════════");
                        writer.println("2. AGRUPAMENTO POR FAIXAS DE DISTÂNCIA");
                        writer.println("═════════════════════════════════════════════");
                        writer.println();
                        agruparPorDistancia(operacoesTO, writer);
                        
                        // Agrupamento por Faixas de Carga
                        writer.println();
                        writer.println("═════════════════════════════════════════════");
                        writer.println("3. AGRUPAMENTO POR FAIXAS DE CARGA");
                        writer.println("═════════════════════════════════════════════");
                        writer.println();
                        agruparPorCarga(operacoesTO, writer);
                        
                        // Agrupamento por Intervalos de Emissões
                        writer.println();
                        writer.println("═════════════════════════════════════════════");
                        writer.println("4. AGRUPAMENTO POR INTERVALOS DE EMISSÕES");
                        writer.println("═════════════════════════════════════════════");
                        writer.println();
                        agruparPorEmissoes(operacoesTO, writer);
                    }
                }
                
                writer.println();
                writer.println(SEPARATOR);
                writer.println("FIM DO RELATÓRIO");
                writer.println(SEPARATOR);
            }
            
        } catch (IOException e) {
            throw new RuntimeException("Erro ao gerar relatório por características: " + e.getMessage(), e);
        }
    }
    
    private void agruparPorModo(java.util.List<TO> operacoes, PrintWriter writer) {
        java.util.Map<String, java.util.List<TO>> agrupamento = new java.util.HashMap<>();
        
        for (TO to : operacoes) {
            String modo = to.getModoTransporte() != null ? to.getModoTransporte().name() : "INDEFINIDO";
            agrupamento.computeIfAbsent(modo, k -> new java.util.ArrayList<>()).add(to);
        }
        
        for (java.util.Map.Entry<String, java.util.List<TO>> entry : agrupamento.entrySet()) {
            writer.println("Modo: " + entry.getKey());
            writer.println(SEPARATOR);
            
            double totalEmissoes = 0.0;
            for (TO to : entry.getValue()) {
                writer.println("  • " + to.getNome() + " (ID: " + to.getId() + ")");
                writer.println("    Distância: " + (to.getDistancia() != null ? String.format("%.2f km", to.getDistancia()) : "N/A"));
                writer.println("    Carga: " + (to.getCarga() != null ? String.format("%.2f ton", to.getCarga()) : "N/A"));
                
                try {
                    Double emissao = calculadora.calcularEmissoesTO(to);
                    if (emissao != null) {
                        writer.println("    Emissões: " + String.format(FORMAT_DECIMAL, emissao) + UNIT_CO2);
                        totalEmissoes += emissao;
                    } else {
                        writer.println("    Emissões: N/A");
                    }
                } catch (Exception e) {
                    writer.println("    Emissões: Erro - " + e.getMessage());
                }
                writer.println();
            }
            
            writer.println("  Total " + entry.getKey() + ": " + String.format(FORMAT_DECIMAL, totalEmissoes) + UNIT_CO2);
            writer.println("  Quantidade de operações: " + entry.getValue().size());
            writer.println();
        }
    }
    
    private void agruparPorDistancia(java.util.List<TO> operacoes, PrintWriter writer) {
        java.util.Map<String, java.util.List<TO>> agrupamento = new java.util.HashMap<>();
        
        for (TO to : operacoes) {
            Double dist = to.getDistancia();
            String faixa;
            if (dist == null) {
                faixa = "Distância não especificada";
            } else if (dist < 100) {
                faixa = "< 100 km (Curta distância)";
            } else if (dist < 500) {
                faixa = "100-500 km (Média distância)";
            } else if (dist < 1000) {
                faixa = "500-1000 km (Longa distância)";
            } else {
                faixa = "> 1000 km (Muito longa distância)";
            }
            
            agrupamento.computeIfAbsent(faixa, k -> new java.util.ArrayList<>()).add(to);
        }
        
        String[] ordemFaixas = {
            "< 100 km (Curta distância)",
            "100-500 km (Média distância)",
            "500-1000 km (Longa distância)",
            "> 1000 km (Muito longa distância)",
            "Distância não especificada"
        };
        
        for (String faixa : ordemFaixas) {
            if (!agrupamento.containsKey(faixa)) continue;
            
            writer.println("Faixa: " + faixa);
            writer.println(SEPARATOR);
            
            double totalEmissoes = 0.0;
            for (TO to : agrupamento.get(faixa)) {
                writer.println("  • " + to.getNome() + " (ID: " + to.getId() + ")");
                writer.println("    Modo: " + (to.getModoTransporte() != null ? to.getModoTransporte().name() : "N/A"));
                writer.println("    Distância: " + (to.getDistancia() != null ? String.format("%.2f km", to.getDistancia()) : "N/A"));
                
                try {
                    Double emissao = calculadora.calcularEmissoesTO(to);
                    if (emissao != null) {
                        writer.println("    Emissões: " + String.format(FORMAT_DECIMAL, emissao) + UNIT_CO2);
                        totalEmissoes += emissao;
                    } else {
                        writer.println("    Emissões: N/A");
                    }
                } catch (Exception e) {
                    writer.println("    Emissões: Erro - " + e.getMessage());
                }
                writer.println();
            }
            
            writer.println("  Total faixa: " + String.format(FORMAT_DECIMAL, totalEmissoes) + UNIT_CO2);
            writer.println("  Quantidade de operações: " + agrupamento.get(faixa).size());
            writer.println();
        }
    }
    
    private void agruparPorCarga(java.util.List<TO> operacoes, PrintWriter writer) {
        java.util.Map<String, java.util.List<TO>> agrupamento = new java.util.HashMap<>();
        
        for (TO to : operacoes) {
            Double carga = to.getCarga();
            String faixa;
            if (carga == null) {
                faixa = "Carga não especificada";
            } else if (carga < 10) {
                faixa = "< 10 ton (Carga leve)";
            } else if (carga < 25) {
                faixa = "10-25 ton (Carga média)";
            } else if (carga < 50) {
                faixa = "25-50 ton (Carga pesada)";
            } else {
                faixa = "> 50 ton (Carga muito pesada)";
            }
            
            agrupamento.computeIfAbsent(faixa, k -> new java.util.ArrayList<>()).add(to);
        }
        
        String[] ordemFaixas = {
            "< 10 ton (Carga leve)",
            "10-25 ton (Carga média)",
            "25-50 ton (Carga pesada)",
            "> 50 ton (Carga muito pesada)",
            "Carga não especificada"
        };
        
        for (String faixa : ordemFaixas) {
            if (!agrupamento.containsKey(faixa)) continue;
            
            writer.println("Faixa: " + faixa);
            writer.println(SEPARATOR);
            
            double totalEmissoes = 0.0;
            for (TO to : agrupamento.get(faixa)) {
                writer.println("  • " + to.getNome() + " (ID: " + to.getId() + ")");
                writer.println("    Modo: " + (to.getModoTransporte() != null ? to.getModoTransporte().name() : "N/A"));
                writer.println("    Carga: " + (to.getCarga() != null ? String.format("%.2f ton", to.getCarga()) : "N/A"));
                
                try {
                    Double emissao = calculadora.calcularEmissoesTO(to);
                    if (emissao != null) {
                        writer.println("    Emissões: " + String.format(FORMAT_DECIMAL, emissao) + UNIT_CO2);
                        totalEmissoes += emissao;
                    } else {
                        writer.println("    Emissões: N/A");
                    }
                } catch (Exception e) {
                    writer.println("    Emissões: Erro - " + e.getMessage());
                }
                writer.println();
            }
            
            writer.println("  Total faixa: " + String.format(FORMAT_DECIMAL, totalEmissoes) + UNIT_CO2);
            writer.println("  Quantidade de operações: " + agrupamento.get(faixa).size());
            writer.println();
        }
    }
    
    private void agruparPorEmissoes(java.util.List<TO> operacoes, PrintWriter writer) {
        java.util.Map<String, java.util.List<TO>> agrupamento = new java.util.HashMap<>();
        
        for (TO to : operacoes) {
            try {
                Double emissao = calculadora.calcularEmissoesTO(to);
                String faixa;
                if (emissao == null) {
                    faixa = "Emissões não calculáveis";
                } else if (emissao < 50) {
                    faixa = "< 50 kg CO₂ (Baixas emissões)";
                } else if (emissao < 100) {
                    faixa = "50-100 kg CO₂ (Emissões moderadas)";
                } else if (emissao < 200) {
                    faixa = "100-200 kg CO₂ (Emissões elevadas)";
                } else {
                    faixa = "> 200 kg CO₂ (Emissões muito elevadas)";
                }
                
                agrupamento.computeIfAbsent(faixa, k -> new java.util.ArrayList<>()).add(to);
            } catch (Exception e) {
                agrupamento.computeIfAbsent("Erro no cálculo", k -> new java.util.ArrayList<>()).add(to);
            }
        }
        
        String[] ordemFaixas = {
            "< 50 kg CO₂ (Baixas emissões)",
            "50-100 kg CO₂ (Emissões moderadas)",
            "100-200 kg CO₂ (Emissões elevadas)",
            "> 200 kg CO₂ (Emissões muito elevadas)",
            "Emissões não calculáveis",
            "Erro no cálculo"
        };
        
        for (String faixa : ordemFaixas) {
            if (!agrupamento.containsKey(faixa)) continue;
            
            writer.println("Intervalo: " + faixa);
            writer.println(SEPARATOR);
            
            double totalEmissoes = 0.0;
            for (TO to : agrupamento.get(faixa)) {
                writer.println("  • " + to.getNome() + " (ID: " + to.getId() + ")");
                writer.println("    Modo: " + (to.getModoTransporte() != null ? to.getModoTransporte().name() : "N/A"));
                writer.println("    Distância: " + (to.getDistancia() != null ? String.format("%.2f km", to.getDistancia()) : "N/A"));
                writer.println("    Carga: " + (to.getCarga() != null ? String.format("%.2f ton", to.getCarga()) : "N/A"));
                
                try {
                    Double emissao = calculadora.calcularEmissoesTO(to);
                    if (emissao != null) {
                        writer.println("    Emissões: " + String.format(FORMAT_DECIMAL, emissao) + UNIT_CO2);
                        totalEmissoes += emissao;
                    } else {
                        writer.println("    Emissões: N/A");
                    }
                } catch (Exception e) {
                    writer.println("    Emissões: Erro - " + e.getMessage());
                }
                writer.println();
            }
            
            writer.println("  Total intervalo: " + String.format(FORMAT_DECIMAL, totalEmissoes) + UNIT_CO2);
            writer.println("  Quantidade de operações: " + agrupamento.get(faixa).size());
            writer.println();
        }
    }

    @Override
    public void gerarRelatorioGateToDate(TC cadeiaTransporte) throws NullPointerException {
        validarCadeia(cadeiaTransporte);
        
        try {
            criarDiretorioRelatorios();
            
            String timestamp = LocalDateTime.now().format(DateTimeFormatter.ofPattern("dd-MM-yyyy_HH-mm-ss"));
            String nomeArquivo = String.format("%s/relatorio_gate_to_date_%s_%s.csv", 
                                              REPORTS_DIR, 
                                              cadeiaTransporte.getNome().replaceAll("\\s+", "_"), 
                                              timestamp);
            
            try (PrintWriter writer = new PrintWriter(new FileWriter(nomeArquivo))) {
                // Cabeçalho CSV
                writer.println("Tipo,ID,Nome,Emissoes_kg_CO2");
                
                double emissaoTotal = 0.0;
                double atividadeTotal = 0.0;
                
                // Processar cada elemento
                if (!cadeiaTransporte.getElementos().isEmpty()) {
                    for (TCE elemento : cadeiaTransporte.getElementos()) {
                        String tipo = elemento.getClass().getSimpleName();
                        int id = elemento.getId();
                        String nome = elemento.getNome();
                        
                        try {
                            Double emissao = null;
                            Double atividade = null;
                            
                            if (elemento instanceof TO) {
                                TO to = (TO) elemento;
                                emissao = calculadora.calcularEmissoesTO(to);
                                atividade = calculadora.calcularAtividadeTO(to);
                            } else if (elemento instanceof HO) {
                                HO ho = (HO) elemento;
                                emissao = calculadora.calcularEmissoesHO(ho);
                                atividade = calculadora.calcularAtividadeHO(ho);
                            }
                            
                            if (emissao != null) {
                                writer.printf("%s,%d,%s,%.2f%n", tipo, id, nome, emissao);
                                emissaoTotal += emissao;
                                if (atividade != null) {
                                    atividadeTotal += atividade;
                                }
                            } else {
                                writer.printf("%s,%d,%s,N/A%n", tipo, id, nome);
                            }
                        } catch (Exception e) {
                            writer.printf("%s,%d,%s,ERRO%n", tipo, id, nome);
                        }
                    }
                }
                
                // Linha em branco
                writer.println();
                
                // Total WTW (emissões globais da cadeia)
                writer.printf("TOTAL_WTW_kg_CO2,,,%.2f%n", emissaoTotal);
                
                // Intensidade global da cadeia
                if (atividadeTotal > 0) {
                    double intensidade = calculadora.calcularIntensidade(emissaoTotal > 0 ? emissaoTotal : 0.01, atividadeTotal);
                    writer.printf("INTENSIDADE_GLOBAL_kg_CO2_por_unidade,,,%.4f%n", intensidade);
                } else {
                    writer.println("INTENSIDADE_GLOBAL_kg_CO2_por_unidade,,,N/A");
                }
            }
            
        } catch (IOException e) {
            throw new RuntimeException("Erro ao gerar relatório Gate-to-Date: " + e.getMessage(), e);
        }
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
