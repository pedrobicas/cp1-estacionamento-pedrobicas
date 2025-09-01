package br.edu.fiap.soa.estacionamento.web;
import br.edu.fiap.soa.estacionamento.domain.Ticket; import br.edu.fiap.soa.estacionamento.service.TicketService;
import br.edu.fiap.soa.estacionamento.service.PatioService;
import br.edu.fiap.soa.estacionamento.web.dto.CheckInRequest; import br.edu.fiap.soa.estacionamento.web.dto.TicketResponse;
import io.swagger.v3.oas.annotations.Operation; import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid; import org.springframework.http.ResponseEntity; import org.springframework.web.bind.annotation.*;
import java.util.List;
import java.util.Map;
@RestController @RequestMapping("/api/tickets") @Tag(name="Tickets", description="Fluxo de entrada/saída")
public class TicketController {
    private final TicketService service;
    private final PatioService patioService;
    public TicketController(TicketService service, PatioService patioService){ this.service = service; this.patioService = patioService; }
    @GetMapping("{id}") @Operation(summary="Obter ticket por ID")
    public TicketResponse obter(@PathVariable Long id){
        Ticket t = service.obter(id);
        TicketResponse resp = new TicketResponse();
        resp.setId(t.getId());
        resp.setPlaca(t.getVeiculo().getPlaca());
        resp.setVaga(t.getVaga());
        resp.setEntrada(t.getEntrada());
        resp.setSaida(t.getSaida());
        resp.setValor(t.getValor());
        resp.setStatus(t.getStatus());
        return resp;
    }
    @GetMapping("abertos") @Operation(summary="Listar tickets abertos") public List<Ticket> abertos(){ return service.listarAbertos(); }
    @PostMapping("checkin") @Operation(summary="Realizar check-in")
    public ResponseEntity<TicketResponse> checkIn(@RequestBody @Valid CheckInRequest req){
        Ticket t = service.checkIn(req.getPlaca(), req.getModelo(), req.getCor(), req.getVaga());
        TicketResponse resp = new TicketResponse();
        resp.setId(t.getId());
        resp.setPlaca(t.getVeiculo().getPlaca());
        resp.setVaga(t.getVaga());
        resp.setEntrada(t.getEntrada());
        resp.setStatus(t.getStatus());
        return ResponseEntity.ok(resp);
    }
    @PostMapping("{id}/checkout") @Operation(summary="Realizar check-out")
    public TicketResponse checkOut(@PathVariable Long id){
        Ticket t = service.checkOut(id);
        TicketResponse resp = new TicketResponse();
        resp.setId(t.getId());
        resp.setPlaca(t.getVeiculo().getPlaca());
        resp.setVaga(t.getVaga());
        resp.setEntrada(t.getEntrada());
        resp.setSaida(t.getSaida());
        resp.setValor(t.getValor());
        resp.setStatus(t.getStatus());
        return resp;
    }
    @GetMapping("/lotacao")
    @Operation(summary="Consultar lotação do pátio")
    public ResponseEntity<?> lotacao() {
        long abertos = service.contarAbertos();
        int total = patioService.getVagasTotais();
        return ResponseEntity.ok(Map.of("ocupadas", abertos, "total", total, "disponiveis", total - abertos));
    }
}
