// AgendamentoController.java
package br.csi.agendamento.controller;

import br.csi.agendamento.dto.AtualizarStatusDTO;
import br.csi.agendamento.dto.CriarAgendamentoDTO;
import br.csi.agendamento.model.Agendamento;
import br.csi.agendamento.service.AgendamentoService;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.net.URI;
import java.util.List;

@RestController @RequestMapping("/agendamentos")
public class AgendamentoController {
    private final AgendamentoService service;
    public AgendamentoController(AgendamentoService service){ this.service=service; }

    @PostMapping
    public ResponseEntity<Agendamento> criar(@Valid @RequestBody CriarAgendamentoDTO dto){
        var a = new Agendamento();
        a.setCliente(new br.csi.agendamento.model.Usuario()); a.getCliente().setId(dto.clienteId());
        a.setProfissional(new br.csi.agendamento.model.Profissional()); a.getProfissional().setId(dto.profissionalId());
        a.setServico(new br.csi.agendamento.model.Servico()); a.getServico().setId(dto.servicoId());
        a.setData(dto.data());
        a.setObservacao(dto.observacao());
        service.salvar(a);
        return ResponseEntity.created(URI.create("/agendamentos/"+a.getId())).body(a);
    }

    @GetMapping public List<Agendamento> listar(){ return service.listar(); }
    @GetMapping("/{id}") public Agendamento buscar(@PathVariable Long id){ return service.getAgendamento(id); }

    @DeleteMapping("/{id}") public ResponseEntity<Void> excluir(@PathVariable Long id){
        service.excluir(id);
        return ResponseEntity.noContent().build();
    }

    @PatchMapping("/{id}/status")
    public ResponseEntity<Void> atualizarStatus(@PathVariable Long id, @Valid @RequestBody AtualizarStatusDTO dto){
        service.atualizarStatus(id, dto.status());
        return ResponseEntity.noContent().build();
    }

    @GetMapping("/cliente/{clienteId}") public List<Agendamento> doCliente(@PathVariable Long clienteId){
        return service.listarDoCliente(clienteId);
    }

    @GetMapping("/profissional/{profissionalId}") public List<Agendamento> doProfissional(@PathVariable Long profissionalId){
        return service.listarDoProfissional(profissionalId);
    }
}
