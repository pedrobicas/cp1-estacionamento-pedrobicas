package br.edu.fiap.soa.estacionamento.web;

import br.edu.fiap.soa.estacionamento.domain.Reserva;
import br.edu.fiap.soa.estacionamento.service.ReservaService;
import br.edu.fiap.soa.estacionamento.web.dto.ReservaRequest;
import br.edu.fiap.soa.estacionamento.web.dto.ReservaResponse;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.List;
import java.util.stream.Collectors;

@RestController
@RequestMapping("/api/reservas")
@Tag(name = "Reservas", description = "Reserva de vagas")
public class ReservaController {
    private final ReservaService service;
    public ReservaController(ReservaService service) { this.service = service; }

    @GetMapping("ativas")
    @Operation(summary = "Listar reservas ativas")
    public List<ReservaResponse> ativas() {
        return service.listarAtivas().stream().map(r -> {
            ReservaResponse resp = new ReservaResponse();
            resp.setId(r.getId());
            resp.setPlaca(r.getVeiculo().getPlaca());
            resp.setVaga(r.getVaga());
            resp.setInicio(r.getInicio());
            resp.setFim(r.getFim());
            resp.setStatus(r.getStatus());
            return resp;
        }).collect(Collectors.toList());
    }

    @PostMapping
    @Operation(summary = "Reservar vaga")
    public ResponseEntity<ReservaResponse> reservar(@RequestBody @Valid ReservaRequest req) {
        Reserva r = service.reservar(req.getPlaca(), req.getModelo(), req.getCor(), req.getVaga(), req.getInicio(), req.getFim());
        ReservaResponse resp = new ReservaResponse();
        resp.setId(r.getId());
        resp.setPlaca(r.getVeiculo().getPlaca());
        resp.setVaga(r.getVaga());
        resp.setInicio(r.getInicio());
        resp.setFim(r.getFim());
        resp.setStatus(r.getStatus());
        return ResponseEntity.ok(resp);
    }
}
