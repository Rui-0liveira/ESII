package org.example.services;

import org.example.interfaces.IImporter;
import org.example.interfaces.IParser;
import java.util.List;

public class Importer implements IImporter {
    private IParser parser;

    public Importer(IParser parser) {
        this.parser = parser;
    }

    @Override
    public void loadData(String filePath) {
    }

    @Override
    public void processContent(List<String> content) {
    }
}
