package br.edu.fiap.soa.estacionamento.web.dto;
import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotBlank;
import lombok.Data;
@Schema(description="Dados do veículo") @Data
public class VeiculoDTO {
    @Schema(example="ABC-1D23") @NotBlank private String placa;
    @Schema(example="Fiat Argo 1.3") private String modelo;
    @Schema(example="Preto") private String cor;


    public String getPlaca() {
        return placa;
    }

    public void setPlaca(String placa) {
        this.placa = placa;
    }

    public String getModelo() {
        return modelo;
    }

    public void setModelo(String modelo) {
        this.modelo = modelo;
    }

    public String getCor() {
        return cor;
    }

    public void setCor(String cor) {
        this.cor = cor;
    }
}
