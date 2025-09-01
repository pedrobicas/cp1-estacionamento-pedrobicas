package br.edu.fiap.soa.estacionamento.service;

import br.edu.fiap.soa.estacionamento.domain.*;
import br.edu.fiap.soa.estacionamento.repository.*;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import java.time.LocalDateTime;
import java.util.List;

@Service
public class ReservaService {
    private final ReservaRepository reservaRepo;
    private final VeiculoRepository veiculoRepo;
    private final PatioService patioService;

    public ReservaService(ReservaRepository r, VeiculoRepository v, PatioService p) {
        this.reservaRepo = r;
        this.veiculoRepo = v;
        this.patioService = p;
    }

    public List<Reserva> listarAtivas() {
        return reservaRepo.findByStatus(ReservaStatus.ATIVA);
    }

    @Transactional
    public Reserva reservar(String placa, String modelo, String cor, String vaga, LocalDateTime inicio, LocalDateTime fim) {
        if (inicio.isAfter(fim) || inicio.isEqual(fim)) throw new RuntimeException("Horário de fim deve ser após início");
        Veiculo veiculo = veiculoRepo.findByPlaca(placa).orElseGet(() -> {
            Veiculo nv = new Veiculo(); nv.setPlaca(placa); nv.setModelo(modelo); nv.setCor(cor); return veiculoRepo.save(nv);
        });
        // Impede reserva duplicada para o mesmo veículo no mesmo horário
        if (reservaRepo.existsByVeiculoIdAndInicioBetween(veiculo.getId(), inicio, fim)) {
            throw new RuntimeException("Já existe uma reserva para este veículo neste horário");
        }
        // Verifica lotação
        long ocupadas = reservaRepo.countByStatusAndInicioLessThanEqualAndFimGreaterThanEqual(ReservaStatus.ATIVA, fim, inicio);
        if (ocupadas >= patioService.getVagasTotais()) {
            throw new RuntimeException("Pátio lotado para o horário solicitado");
        }
        Reserva r = new Reserva();
        r.setVeiculo(veiculo);
        r.setVaga(vaga);
        r.setInicio(inicio);
        r.setFim(fim);
        r.setStatus(ReservaStatus.ATIVA);
        return reservaRepo.save(r);
    }
}
