package br.edu.fiap.soa.estacionamento.service;
import br.edu.fiap.soa.estacionamento.domain.*;
import br.edu.fiap.soa.estacionamento.repository.*;
import br.edu.fiap.soa.estacionamento.domain.TipoCobranca;
import br.edu.fiap.soa.estacionamento.service.PrecoService;
import br.edu.fiap.soa.estacionamento.service.PatioService;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import java.math.BigDecimal;
import java.math.RoundingMode;
import java.time.Duration;
import java.time.LocalDateTime;
import java.util.List;
@Service
public class TicketService {
    private final TicketRepository ticketRepo; private final VeiculoRepository veiculoRepo;
    private final PrecoService precoService;
    private final PatioService patioService;
    @Value("${parking.hourly-rate:8.00}") private BigDecimal hourlyRate;
    public void setHourlyRate(BigDecimal rate){ this.hourlyRate = rate; }
    public TicketService(TicketRepository t, VeiculoRepository v, PrecoService precoService, PatioService patioService){
        this.ticketRepo=t; this.veiculoRepo=v; this.precoService=precoService; this.patioService=patioService;
    }
    public Ticket obter(Long id){ return ticketRepo.findById(id).orElseThrow(()-> new RuntimeException("Ticket não encontrado")); }
    public List<Ticket> listarAbertos(){ return ticketRepo.findByStatus(TicketStatus.ABERTO); }
    public long contarAbertos() { return ticketRepo.findByStatus(TicketStatus.ABERTO).size(); }
    @Transactional public Ticket checkIn(String placa, String modelo, String cor, String vaga){
        if(contarAbertos() >= patioService.getVagasTotais()) throw new RuntimeException("Pátio lotado");
        Veiculo veiculo = veiculoRepo.findByPlaca(placa).orElseGet(()-> { Veiculo nv = new Veiculo(); nv.setPlaca(placa); nv.setModelo(modelo); nv.setCor(cor); return veiculoRepo.save(nv); });

        // Impede ticket ABERTO duplicado para o mesmo veículo
        if(ticketRepo.existsByVeiculoIdAndStatus(veiculo.getId(), TicketStatus.ABERTO)){
            throw new RuntimeException("Já existe um ticket ABERTO para este veículo");
        }

        Ticket t = new Ticket();
        t.setVeiculo(veiculo);
        t.setVaga(vaga);
        t.setEntrada(LocalDateTime.now());
        t.setStatus(TicketStatus.ABERTO);
        return ticketRepo.save(t);
    }
    @Transactional public Ticket checkOut(Long ticketId){
        Ticket t = obter(ticketId);
        if(t.getStatus()==TicketStatus.FECHADO) throw new RuntimeException("Ticket já está fechado");
        t.setSaida(LocalDateTime.now()); t.setValor(calcularValor(t.getEntrada(), t.getSaida())); t.setStatus(TicketStatus.FECHADO);
        return ticketRepo.save(t);
    }
    public BigDecimal calcularValor(LocalDateTime entrada, LocalDateTime saida){
        long minutes = Duration.between(entrada, saida).toMinutes();
        TipoCobranca tipo = precoService.getTipoCobranca();
        if(tipo == TipoCobranca.DIARIA) {
            long dias = Duration.between(entrada, saida).toDays();
            if(Duration.between(entrada, saida).toMinutes() % (24*60) > 0) dias++;
            if(dias<=0) dias=1;
            return precoService.getValorDiaria().multiply(BigDecimal.valueOf(dias));
        } else if(tipo == TipoCobranca.FRACAO_30MIN) {
            long fracoes = (minutes + 29) / 30;
            if(fracoes<=0) fracoes=1;
            return precoService.getValorFracao().multiply(BigDecimal.valueOf(fracoes));
        } else {
            long hours = (minutes + 59)/60;
            if(hours<=0) hours=1;
            return precoService.getValorHora().multiply(BigDecimal.valueOf(hours));
        }
    }
}
