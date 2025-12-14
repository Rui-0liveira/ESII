package org.example;

import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.logging.Level;
import java.util.logging.Logger;
import org.example.services.Importer;
import org.example.services.Parser;
import org.example.models.TC;

public class App {

    private static final Logger LOG = Logger.getLogger(App.class.getName());
    private static final String DEFAULT_FILE_NAME = "Test.csv";



    public static void main(String[] args) {
        Path caminhoCsv = resolverCaminho(args);
        if (caminhoCsv == null) {
            if (LOG.isLoggable(Level.SEVERE)) {
                LOG.severe("Caminho do ficheiro não fornecido ou inválido.");
            }
            return;
        }

        if (!Files.exists(caminhoCsv)) {
            if (LOG.isLoggable(Level.SEVERE)) {
                LOG.severe("O ficheiro especificado não existe: " + caminhoCsv);
            }
            return;
        }

        String filePath = caminhoCsv.toString();
        if (LOG.isLoggable(Level.INFO)) {
            LOG.info("Iniciando importação para o ficheiro configurado: " + filePath);
        }
        try {
            Importer importer = new Importer(new Parser());
            TC cadeia = importer.loadData(filePath);
            org.example.services.Exporter exporter = new org.example.services.Exporter();
            exporter.gerarRelatorioPorElemento(cadeia);
            exporter.gerarRelatorioPorTipoDeElemento(cadeia);
            exporter.gerarRelatorioPorCaracteristicas(cadeia);
            exporter.gerarRelatorioGateToDate(cadeia);
        } catch (Exception e) {
            LOG.log(Level.SEVERE, "Erro ao importar ou exportar", e);
        }
    }

    private static Path resolverCaminho(String... args) {
        Path argumento = extrairArgumento(args);
        if (argumento != null) {
            return argumento;
        }

        Path fallbackAtual = candidatePath(DEFAULT_FILE_NAME);
        if (Files.exists(fallbackAtual)) {
            return fallbackAtual;
        }

        Path fallbackPai = candidatePath("..", DEFAULT_FILE_NAME);
        if (Files.exists(fallbackPai)) {
            return fallbackPai;
        }

        return null;
    }

    private static Path extrairArgumento(String... args) {
        if (args == null || args.length == 0) {
            return null;
        }
        String informado = args[0];
        if (informado == null || informado.trim().isEmpty()) {
            return null;
        }
        return Paths.get(informado.trim()).toAbsolutePath().normalize();
    }

    private static Path candidatePath(String primeiro, String... restantes) {
        return Paths.get(primeiro, restantes).toAbsolutePath().normalize();
    }
}
