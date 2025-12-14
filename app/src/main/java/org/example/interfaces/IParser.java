package org.example.interfaces;

import org.example.models.FatorEmissao;
import org.example.models.HO;
import org.example.models.TC;
import org.example.models.TO;

import java.util.List;

/**
 * Interface responsável por transformar os dados importados em estruturas do domínio.
 */
public interface IParser {

    /**
     * Método responsável por iniciar o processo de conversão através das rotinas especializadas.
     *
     * @param data linhas importadas de ficheiros externos
     * @param nome nome da cadeia de transporte à qual os dados pertencem
     * @throws IllegalArgumentException caso os dados sejam inválidos
     * @throws NullPointerException caso a lista de dados ou o nome sejam nulos
     */
    void parse(List<String> data, String nome) throws IllegalArgumentException, NullPointerException;

    /**
     * Método responsável por gerar uma cadeia de transporte completa a partir de linhas importadas.
     *
     * @param data linhas textuais que descrevem TCEs
     * @param nome nome da cadeia de transporte
     * @return instância da cadeia interpretada
     * @throws IllegalArgumentException caso não existam linhas válidas ou estejam mal formatadas
     * @throws NullPointerException caso os dados ou o nome sejam nulos
     */
    TC parseCadeia(List<String> data, String nome) throws IllegalArgumentException, NullPointerException;

    /**
     * Método responsável por interpretar os campos de um transporte operacional (TO).
     *
     * @param campos array com os valores de um TO
     * @return objeto TO correspondente aos dados fornecidos
     * @throws IllegalArgumentException caso os campos sejam insuficientes ou inválidos
     * @throws NullPointerException caso o array seja nulo
     */
    TO parseTO(String... campos) throws IllegalArgumentException, NullPointerException;

    /**
     * Método responsável por interpretar os campos de um hub operacional (HO).
     *
     * @param campos array com os valores de um HO
     * @return objeto HO correspondente aos dados fornecidos
     * @throws IllegalArgumentException caso os campos sejam insuficientes ou inválidos
     * @throws NullPointerException caso o array seja nulo
     */
    HO parseHO(String... campos) throws IllegalArgumentException, NullPointerException;

    /**
     * Método responsável por interpretar os campos de um fator de emissão.
     *
     * @param campos array com os valores de um fator
     * @return objeto fator de emissão correspondente aos dados fornecidos
     * @throws IllegalArgumentException caso os campos sejam insuficientes ou inválidos
     * @throws NullPointerException caso o array seja nulo
     */
    FatorEmissao parseFator(String... campos) throws IllegalArgumentException, NullPointerException;
}
