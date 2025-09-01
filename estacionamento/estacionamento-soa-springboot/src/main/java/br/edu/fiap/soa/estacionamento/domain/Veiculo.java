package br.edu.fiap.soa.estacionamento.domain;

import jakarta.persistence.*;
import lombok.*;
import java.time.LocalDateTime;
import java.util.List;

@Entity
@Table(name = "veiculo", uniqueConstraints = @UniqueConstraint(name = "uk_veiculo_placa", columnNames = "placa"))
@Getter @Setter @NoArgsConstructor @AllArgsConstructor @Builder
public class Veiculo {
    @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    @Column(length = 10, nullable = false)
    private String placa;
    @Column(length = 100)
    private String modelo;
    @Column(length = 50)
    private String cor;
    @Column(name = "data_cadastro", nullable = false)
    private LocalDateTime dataCadastro;
    @OneToMany(mappedBy = "veiculo", fetch = FetchType.LAZY)
    private List<Reserva> reservas;
    @PrePersist public void prePersist(){ if(dataCadastro==null) dataCadastro=LocalDateTime.now(); }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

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

    public LocalDateTime getDataCadastro() {
        return dataCadastro;
    }

    public void setDataCadastro(LocalDateTime dataCadastro) {
        this.dataCadastro = dataCadastro;
    }

    public List<Reserva> getReservas() {
        return reservas;
    }

    public void setReservas(List<Reserva> reservas) {
        this.reservas = reservas;
    }
}
