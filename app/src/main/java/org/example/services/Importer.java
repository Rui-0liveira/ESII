package org.example.services;

import org.example.interfaces.IImporter;
import org.example.interfaces.IParser;
import org.example.models.TC;

import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.List;
import java.util.Locale;
import java.util.stream.Collectors;

public class Importer implements IImporter {
    private static final String CSV_EXTENSION = ".csv";
    private static final long TAMANHO_MAXIMO_BYTES = 10 * 1024 * 1024L;
    private static final String HEADER_PREFIXO = "tipo";
    private static final String HEADER_ALTERNATIVO = "tcid";
    private static final int HEADER_MIN_COLUNAS = 5;
    private static final String EOF_LITERAL = "EOF";
    private static final String DELIMITADOR = ";";

    private final IParser parser;

    public Importer(IParser parser) {
        if (parser == null) {
            throw new IllegalArgumentException("O parser não pode ser nulo.");
        }
        this.parser = parser;
    }

    @Override
    public TC loadData(String filePath) throws IllegalArgumentException, NullPointerException {
        if (filePath == null) {
            throw new NullPointerException("O caminho do ficheiro não pode ser nulo.");
        }

        String trimmedPath = filePath.trim();
        if (trimmedPath.isEmpty()) {
            throw new IllegalArgumentException("O caminho do ficheiro não pode ser vazio.");
        }

        Path path = Paths.get(trimmedPath);
        if (!Files.exists(path) || !Files.isRegularFile(path)) {
            throw new IllegalArgumentException("O ficheiro especificado não existe ou não é válido: " + filePath);
        }

        validarExtensao(path);
        validarTamanho(path);

        List<String> linhas;
        try {
            linhas = Files.readAllLines(path, StandardCharsets.UTF_8);
        } catch (IOException e) {
            throw new IllegalArgumentException("Não foi possível ler o ficheiro: " + filePath, e);
        }

        if (linhas.isEmpty()) {
            throw new IllegalArgumentException("O ficheiro não contém dados.");
        }

        String header = linhas.get(0);
        validarHeader(header);

        List<String> dados = extrairDados(linhas.subList(1, linhas.size()));
        if (dados.isEmpty()) {
            throw new IllegalArgumentException("O ficheiro não contém linhas de dados.");
        }

        validarEstruturaLinhas(dados);

        String nomeCadeia = extrairNomeCadeia(path.getFileName().toString());
        parser.parse(dados, nomeCadeia);
        try {
            return parser.parseCadeia(dados, nomeCadeia);
        } catch (UnsupportedOperationException ex) {
            return null;
        }
    }

    private String extrairNomeCadeia(String fileName) {
        int ponto = fileName.lastIndexOf('.');
        if (ponto > 0) {
            return fileName.substring(0, ponto);
        }
        return fileName;
    }

    private void validarExtensao(Path path) {
        String fileName = path.getFileName().toString().toLowerCase(Locale.ROOT);
        if (!fileName.endsWith(CSV_EXTENSION)) {
            throw new IllegalArgumentException("O ficheiro deve ter a extensão .csv");
        }
    }

    private void validarTamanho(Path path) {
        try {
            long tamanho = Files.size(path);
            if (tamanho > TAMANHO_MAXIMO_BYTES) {
                throw new IllegalArgumentException("O ficheiro excede o tamanho máximo permitido de 10MB.");
            }
        } catch (IOException e) {
            throw new IllegalArgumentException("Não foi possível determinar o tamanho do ficheiro.", e);
        }
    }

    private void validarHeader(String header) {
        if (header == null || header.trim().isEmpty()) {
            throw new IllegalArgumentException("O ficheiro não contém header.");
        }

        String headerNormalizado = header.trim().toLowerCase(Locale.ROOT);
        if (!headerNormalizado.startsWith(HEADER_PREFIXO) && !headerNormalizado.startsWith(HEADER_ALTERNATIVO)) {
            throw new IllegalArgumentException("Header inválido ou inexistente.");
        }

        String[] colunas = header.split(DELIMITADOR);
        if (colunas.length < HEADER_MIN_COLUNAS) {
            throw new IllegalArgumentException("Header deve conter pelo menos 5 colunas.");
        }
    }

    private List<String> extrairDados(List<String> linhas) {
        if (linhas == null || linhas.isEmpty()) {
            return List.of();
        }

        List<String> dados = linhas.stream()
                .filter(l -> l != null && !l.trim().isEmpty())
                .collect(Collectors.toList());

        if (dados.isEmpty()) {
            return dados;
        }

        String ultimo = dados.get(dados.size() - 1).trim();
        if (EOF_LITERAL.equalsIgnoreCase(ultimo)) {
            dados = dados.subList(0, dados.size() - 1);
        } else if (dados.stream().anyMatch(l -> EOF_LITERAL.equalsIgnoreCase(l.trim()))) {
            throw new IllegalArgumentException("EOF inválido: deve ser a última linha do ficheiro.");
        }

        return dados;
    }

    private void validarEstruturaLinhas(List<String> dados) {
        for (String linha : dados) {
            if (!linha.contains(DELIMITADOR)) {
                throw new IllegalArgumentException("Linha inválida: " + linha);
            }
        }
    }
}
