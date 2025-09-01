package br.edu.fiap.soa.estacionamento.service;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;

@Service
public class PatioService {
    @Value("${parking.vagas-totais:50}")
    private int vagasTotais;

    public int getVagasTotais() { return vagasTotais; }
    public void setVagasTotais(int vagasTotais) { this.vagasTotais = vagasTotais; }
}
