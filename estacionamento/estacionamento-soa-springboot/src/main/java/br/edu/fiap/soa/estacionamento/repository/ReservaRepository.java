package br.edu.fiap.soa.estacionamento.repository;

import br.edu.fiap.soa.estacionamento.domain.Reserva;
import br.edu.fiap.soa.estacionamento.domain.ReservaStatus;
import org.springframework.data.jpa.repository.JpaRepository;
import java.time.LocalDateTime;
import java.util.List;

public interface ReservaRepository extends JpaRepository<Reserva, Long> {
    List<Reserva> findByStatus(ReservaStatus status);
    boolean existsByVeiculoIdAndInicioBetween(Long veiculoId, LocalDateTime inicio, LocalDateTime fim);
    long countByStatusAndInicioLessThanEqualAndFimGreaterThanEqual(ReservaStatus status, LocalDateTime now1, LocalDateTime now2);
}
