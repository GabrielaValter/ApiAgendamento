package br.csi.agendamento.controller;

import br.csi.agendamento.dto.CriarProfissionalDTO;
import br.csi.agendamento.model.Profissional;
import br.csi.agendamento.model.Servico;
import br.csi.agendamento.service.ProfissionalService;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.net.URI;
import java.util.List;

@RestController @RequestMapping("/profissionais")
public class ProfissionalController {
    private final ProfissionalService service;
    public ProfissionalController(ProfissionalService service){ this.service=service; }

    @PostMapping
    public ResponseEntity<Profissional> criar(@Valid @RequestBody CriarProfissionalDTO dto){
        var p = new Profissional();
        p.setUsuario(new br.csi.agendamento.model.Usuario());
        p.getUsuario().setId(dto.usuarioId());
        p.setArea(dto.area());
        p.setDescricao(dto.descricao());
        service.salvar(p);
        return ResponseEntity.created(URI.create("/profissionais/"+p.getId())).body(p);
    }

    @GetMapping public List<Profissional> listar(){ return service.listar(); }
    @GetMapping("/{id}") public Profissional buscar(@PathVariable Long id){ return service.getProfissional(id); }

    @PutMapping("/{id}")
    public Profissional atualizar(@PathVariable Long id, @Valid @RequestBody CriarProfissionalDTO dto){
        var p = new Profissional();
        p.setId(id);
        p.setArea(dto.area());
        p.setDescricao(dto.descricao());
        service.atualizar(p);
        return service.getProfissional(id);
    }

    @DeleteMapping("/{id}") public ResponseEntity<Void> excluir(@PathVariable Long id){
        service.excluir(id);
        return ResponseEntity.noContent().build();
    }

    @PostMapping("/{profissionalId}/servicos/{servicoId}")
    public ResponseEntity<Void> vincular(@PathVariable Long profissionalId, @PathVariable Long servicoId){
        service.vincularServico(profissionalId, servicoId);
        return ResponseEntity.noContent().build();
    }

    @DeleteMapping("/{profissionalId}/servicos/{servicoId}")
    public ResponseEntity<Void> desvincular(@PathVariable Long profissionalId, @PathVariable Long servicoId){
        service.desvincularServico(profissionalId, servicoId);
        return ResponseEntity.noContent().build();
    }

    @GetMapping("/{profissionalId}/servicos")
    public List<Servico> listarServicos(@PathVariable Long profissionalId){
        return service.listarServicosDoProfissional(profissionalId);
    }
}
