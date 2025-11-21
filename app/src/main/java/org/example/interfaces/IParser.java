package org.example.interfaces;

import java.util.List;

/**
 * Interface responsável pelo processamento e dos dados brutos importados
 */
public interface IParser {

    /**
     * Método responsável por conversão os dados brutos em objetos da nosso projeto
     * @param data Data importada dos ficheiros através do Importer
     * @param nome Nome da cadeia de transporte de modo a distinguir umas cadeias das outras
     * @throws IllegalArgumentException caso os dados ou o nome sejam inválidos
     * @throws NullPointerException caso os dados ou o nome da cadeia de transporte sejam nulos
     */
    void parse(List<String> data, String nome) throws IllegalArgumentException, NullPointerException;
}
