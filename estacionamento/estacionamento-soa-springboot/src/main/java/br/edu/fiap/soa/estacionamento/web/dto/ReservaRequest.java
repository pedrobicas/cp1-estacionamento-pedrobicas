package br.edu.fiap.soa.estacionamento.web.dto;

import jakarta.validation.constraints.Future;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import java.time.LocalDateTime;

public class ReservaRequest {
    @NotBlank
    private String placa;
    @NotBlank
    private String modelo;
    @NotBlank
    private String cor;
    @NotBlank
    private String vaga;
    @NotNull @Future
    private LocalDateTime inicio;
    @NotNull @Future
    private LocalDateTime fim;
    // getters e setters
    public String getPlaca() { return placa; }
    public void setPlaca(String placa) { this.placa = placa; }
    public String getModelo() { return modelo; }
    public void setModelo(String modelo) { this.modelo = modelo; }
    public String getCor() { return cor; }
    public void setCor(String cor) { this.cor = cor; }
    public String getVaga() { return vaga; }
    public void setVaga(String vaga) { this.vaga = vaga; }
    public LocalDateTime getInicio() { return inicio; }
    public void setInicio(LocalDateTime inicio) { this.inicio = inicio; }
    public LocalDateTime getFim() { return fim; }
    public void setFim(LocalDateTime fim) { this.fim = fim; }
}
