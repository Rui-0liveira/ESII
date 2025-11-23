package org.example.services;

import org.example.interfaces.IImporter;
import org.example.interfaces.IParser;

public class Importer implements IImporter {

    public Importer() {
    }

    @Override
    public void loadData(String filePath) throws IllegalArgumentException, NullPointerException {
        throw new UnsupportedOperationException("Unimplemented method 'loadData'");
    }
}
