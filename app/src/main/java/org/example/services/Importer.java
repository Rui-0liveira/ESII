package org.example.services;

import org.example.interfaces.IImporter;
import org.example.interfaces.IParser;

import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.List;

public class Importer implements IImporter {
    private final IParser parser;

    public Importer(IParser parser) {
        if (parser == null) {
            throw new IllegalArgumentException("O parser não pode ser nulo.");
        }
        this.parser = parser;
    }

    @Override
    public void loadData(String filePath) throws IllegalArgumentException, NullPointerException {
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

        List<String> linhas;
        try {
            linhas = Files.readAllLines(path, StandardCharsets.UTF_8);
        } catch (IOException e) {
            throw new IllegalArgumentException("Não foi possível ler o ficheiro: " + filePath, e);
        }

        String nomeCadeia = extrairNomeCadeia(path.getFileName().toString());
        parser.parse(linhas, nomeCadeia);
    }

    private String extrairNomeCadeia(String fileName) {
        int ponto = fileName.lastIndexOf('.');
        if (ponto > 0) {
            return fileName.substring(0, ponto);
        }
        return fileName;
    }
}
