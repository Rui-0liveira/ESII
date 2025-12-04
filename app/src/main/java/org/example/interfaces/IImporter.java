package org.example.interfaces;

/**
 * Interface responsável por importar dados para o sistema
 */
@FunctionalInterface
public interface IImporter {
    
    /**
     * Método responsável por ler o conteudo de um ficheiro '.csv'
     * @param filePath Path do ficheiro que queremos importar (este ficheiro deve ser da extensão '.csv')
     * @throws IllegalArgumentException caso o argumetno seja inválido
     * @throws NullPointerException caso o argumento seja nulo
     */
    void loadData(String filePath) throws IllegalArgumentException, NullPointerException;
}
