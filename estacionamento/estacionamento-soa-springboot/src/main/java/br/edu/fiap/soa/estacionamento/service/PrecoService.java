package br.edu.fiap.soa.estacionamento.service;

import br.edu.fiap.soa.estacionamento.domain.TipoCobranca;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;
import java.math.BigDecimal;

@Service
public class PrecoService {
    @Value("${parking.valor-hora:8.00}")
    private BigDecimal valorHora;
    @Value("${parking.valor-fracao:4.50}")
    private BigDecimal valorFracao;
    @Value("${parking.valor-diaria:50.00}")
    private BigDecimal valorDiaria;
    @Value("${parking.tipo-cobranca:HORA}")
    private TipoCobranca tipoCobranca;

    public BigDecimal getValorHora() { return valorHora; }
    public BigDecimal getValorFracao() { return valorFracao; }
    public BigDecimal getValorDiaria() { return valorDiaria; }
    public TipoCobranca getTipoCobranca() { return tipoCobranca; }

    public void setTipoCobranca(TipoCobranca tipo) { this.tipoCobranca = tipo; }
}
