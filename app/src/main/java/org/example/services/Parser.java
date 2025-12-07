package org.example.services;

import org.example.interfaces.IParser;
import org.example.models.FatorEmissao;
import org.example.models.HO;
import org.example.models.TC;
import org.example.models.TO;

import java.util.List;

public class Parser implements IParser {

    @Override
    public void parse(List<String> data, String nome) throws IllegalArgumentException, NullPointerException {
        throw new UnsupportedOperationException("Unimplemented method 'parse'");
    }

    @Override
    public TC parseCadeia(List<String> data, String nome) throws IllegalArgumentException, NullPointerException {
        throw new UnsupportedOperationException("Unimplemented method 'parseCadeia'");
    }

    @Override
    public TO parseTO(String... campos) throws IllegalArgumentException, NullPointerException {
        throw new UnsupportedOperationException("Unimplemented method 'parseTO'");
    }

    @Override
    public HO parseHO(String... campos) throws IllegalArgumentException, NullPointerException {
        throw new UnsupportedOperationException("Unimplemented method 'parseHO'");
    }

    @Override
    public FatorEmissao parseFator(String... campos) throws IllegalArgumentException, NullPointerException {
        throw new UnsupportedOperationException("Unimplemented method 'parseFator'");
    }
}
