package br.csi.agendamento.controller;

import br.csi.agendamento.dto.CriarServicoDTO;
import br.csi.agendamento.model.Servico;
import br.csi.agendamento.service.ServicoService;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.net.URI;
import java.util.List;

@RestController @RequestMapping("/servicos")
public class ServicoController {
    private final ServicoService service;
    public ServicoController(ServicoService service){ this.service=service; }

    @PostMapping
    public ResponseEntity<Servico> criar(@Valid @RequestBody CriarServicoDTO dto){
        var s = service.criar(dto);
        return ResponseEntity.created(URI.create("/servicos/"+s.getId())).body(s);
    }

    @GetMapping public List<Servico> listar(){ return service.listar(); }
    @GetMapping("/{id}") public Servico buscar(@PathVariable Long id){ return service.buscar(id); }

    @PutMapping("/{id}") public Servico atualizar(@PathVariable Long id, @Valid @RequestBody CriarServicoDTO dto){
        return service.atualizar(id, dto);
    }

    @DeleteMapping("/{id}") public ResponseEntity<Void> remover(@PathVariable Long id){
        service.remover(id);
        return ResponseEntity.noContent().build();
    }
}
