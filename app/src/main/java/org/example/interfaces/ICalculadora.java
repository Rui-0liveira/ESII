package org.example.interfaces;

import org.example.models.TC;
import org.example.models.TO;
import org.example.models.HO;
import org.example.models.FatorEmissao;

public interface ICalculadora {
    Double calcularAtividadeHO(HO ho);
    
    Double calcularAtividadeTO(TO to);
    
    Double calcularEmissoesTO(TO transporte);
    
    Double calcularEmissoesHO(HO hub);
    
    Double calcularEmissoes(TC cadeias);
    
    Double calcularIntensidade(Double emissao, Double atividade);
    
    Double calcularTTW(Double atividade, FatorEmissao fator);
    
    Double calcularWTT(Double atividade, FatorEmissao fator);
    
    Double calcularWTW(Double ttw, Double wtt);
}
