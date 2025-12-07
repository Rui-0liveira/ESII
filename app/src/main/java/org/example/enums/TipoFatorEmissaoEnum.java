package org.example.enums;

/**
 * Enumeração dos tipos de fatores de emissões
 */
public enum TipoFatorEmissaoEnum {
    
    /**
     * Emissões provenientes do consumo de combustível dos veículos nas respetivas atividades de transporte;
     */
    TTW,

    /**
     * Emissões decorrentes de todo o ciclo de vida de um determinado combustível, desde a extração até à alimentação de um determinado veículo;
     */
    WTT,

    /**
     * Emissões da cadeia de transporte ;
     */
    WTW,

    /**
     * Emissões provenientes do consumo de eletricidade pelos Hubs;
     */
    Energia;
}
