package br.edu.fiap.soa.estacionamento.web.dto;

import br.edu.fiap.soa.estacionamento.domain.TicketStatus;
import java.math.BigDecimal;
import java.time.LocalDateTime;

public class TicketResponse {
    private Long id;
    private String placa;
    private String vaga;
    private LocalDateTime entrada;
    private LocalDateTime saida;
    private BigDecimal valor;
    private TicketStatus status;
    // getters e setters
    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }
    public String getPlaca() { return placa; }
    public void setPlaca(String placa) { this.placa = placa; }
    public String getVaga() { return vaga; }
    public void setVaga(String vaga) { this.vaga = vaga; }
    public LocalDateTime getEntrada() { return entrada; }
    public void setEntrada(LocalDateTime entrada) { this.entrada = entrada; }
    public LocalDateTime getSaida() { return saida; }
    public void setSaida(LocalDateTime saida) { this.saida = saida; }
    public BigDecimal getValor() { return valor; }
    public void setValor(BigDecimal valor) { this.valor = valor; }
    public TicketStatus getStatus() { return status; }
    public void setStatus(TicketStatus status) { this.status = status; }
}
