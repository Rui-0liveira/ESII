package org.example.interfaces;

import org.example.models.TC;
import org.example.models.TO;
import org.example.models.HO;
import org.example.models.FatorEmissao;

/**
 * Interface que representa todas as funcionalidade da calculadora
 */
public interface ICalculadora {

    /**
     * Método responsável pelo calculo de uma atividade em uma operação em hub
     * @param ho operação em hub a ser analisada
     * @return o valor em double da atividade
     * @throws IllegalArgumentException quando a lista de fatores de emissão estiver vazia
     * @throws NullPointerException quando a operação em hubs for nula
     */
    Double calcularAtividadeHO(HO ho) throws IllegalArgumentException, NullPointerException;
    
    /**
     * Método responsável pelo calculo de uma atividade em uma operação em transportes
     * @param to operação de transporte a ser calculada
     * @return o valor em Double da atividade
     * @throws IllegalArgumentException caso a lista de fatores de emissão for vazia
     * @throws NullPointerException caso a operação de transportes for nula
     */
    Double calcularAtividadeTO(TO to) throws IllegalArgumentException, NullPointerException;
    
    /**
     * Método responsável pelo calculo de todas as emissões de uma operação de transporte
     * @param transporte operação de transporte que se quer descobrir o calculo de emissões
     * @return retorna o valor das emissões de uma operação de transporte
     * @throws IllegalArgumentException caso a lista de fatores de emissão for vazia
     * @throws NullPointerException caso a operação de transortes for nulo
     */
    Double calcularEmissoesTO(TO transporte) throws IllegalArgumentException, NullPointerException;
    
    /**
     * Método responsável pelo calculo de todas as emissões de uma operação em Hub
     * @param hub Operação em hub a ser calculada o valor das emissões
     * @return retorna o valor das emissões de uma operação em Hub
     * @throws IllegalArgumentException caso a lista de fatores de emissão for vazia
     * @throws NullPointerException caso a operação de transortes for nulo
     */
    Double calcularEmissoesHO(HO hub) throws IllegalArgumentException, NullPointerException;
    
   /**
    * Método responsável pelo calculo de todas as emissões de cadeia de transporte
    * @param cadeias Cadeia de trasporte a calcular as emissões
    * @return retorna o valor das emissões de uma cadeia de transportes
    * @throws IllegalArgumentException se a cadeia de trasnporte tiver uma lista de elementos de vazia
    * @throws NullPointerException se a cadeia de transporte for nula
    */
    Double calcularEmissoesCadeia(TC cadeias) throws IllegalArgumentException, NullPointerException;
    
    /**
     * Método responsável pelo cálculo da intensidade pela unidade de atividade
     * @param emissao 
     * @param atividade 
     * @return O valor da itensidade por atividade
     * @throws IllegalArgumentException se o valor de emissão ou da atividade for abaixo de zero
     * @throws NullPointerException se o valor da emissão ou da atividade for nulo
     */
    Double calcularIntensidade(Double emissao, Double atividade) throws IllegalArgumentException, NullPointerException;
    
    /**
     * Método responsável pelo calculo das emissões provenientes do consumo de combustível dos veículos nas respetivas atividades de transporte
     * @param atividade
     * @param fator
     * @return retorna o valor das emissões provenientes do consumo de combustível dos veículos nas respetivas atividades de transporte
     * @throws IllegalArgumentException
     * @throws NullPointerException
     */
    Double calcularTTW(Double atividade, FatorEmissao fator) throws IllegalArgumentException, NullPointerException;
    
    /**
     * Método responsável pelo calculo das emissões decorrentes de todo o ciclo de vida de um determinado combustível, desde a extração até à alimentação de um determinado veículo
     * @param atividade
     * @param fator
     * @return retorna o valor das emissões decorrentes de todo o ciclo de vida de um determinado combustível, desde a extração até à alimentação de um determinado veículo
     * @throws IllegalArgumentException
     * @throws NullPointerException
     */
    Double calcularWTT(Double atividade, FatorEmissao fator) throws IllegalArgumentException, NullPointerException;
    
   /**
    * Método responsável pelo cáculo de emissões de uma cadeia de transporte
    * @param ttw valor das emissões provenientes do consumo de combustível dos veículos nas respetivas atividades de transporte
    * @param wtt valor das emissões decorrentes de todo o ciclo de vida de um determinado combustível, desde a extração até à alimentação de um determinado veículo
    * @return retorna o valor de emissões da cadeia de transporte 
    * @throws IllegalArgumentException se o valor de ttw ou wtt ou os dois forem abaixo de zero
    * @throws NullPointerException se o valor de ttw ou wtt ou os dois forem nulos
    */
    Double calcularWTW(Double ttw, Double wtt) throws IllegalArgumentException, NullPointerException;
}
