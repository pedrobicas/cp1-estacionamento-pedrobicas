package br.edu.fiap.soa.estacionamento.web.dto;

import br.edu.fiap.soa.estacionamento.domain.ReservaStatus;
import java.time.LocalDateTime;

public class ReservaResponse {
    private Long id;
    private String placa;
    private String vaga;
    private LocalDateTime inicio;
    private LocalDateTime fim;
    private ReservaStatus status;
    // getters e setters
    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }
    public String getPlaca() { return placa; }
    public void setPlaca(String placa) { this.placa = placa; }
    public String getVaga() { return vaga; }
    public void setVaga(String vaga) { this.vaga = vaga; }
    public LocalDateTime getInicio() { return inicio; }
    public void setInicio(LocalDateTime inicio) { this.inicio = inicio; }
    public LocalDateTime getFim() { return fim; }
    public void setFim(LocalDateTime fim) { this.fim = fim; }
    public ReservaStatus getStatus() { return status; }
    public void setStatus(ReservaStatus status) { this.status = status; }
}
