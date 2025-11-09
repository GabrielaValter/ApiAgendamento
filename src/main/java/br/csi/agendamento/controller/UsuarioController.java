package br.csi.agendamento.controller;

import br.csi.agendamento.dto.CriarUsuarioDTO;
import br.csi.agendamento.model.Usuario;
import br.csi.agendamento.service.UsuarioService;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.net.URI;
import java.util.List;

@RestController @RequestMapping("/usuarios")
public class UsuarioController {
    private final UsuarioService service;
    public UsuarioController(UsuarioService service) { this.service = service; }

    @PostMapping
    public ResponseEntity<Usuario> criar(@Valid @RequestBody CriarUsuarioDTO dto) {
        var u = new Usuario();
        u.setNome(dto.nome());
        u.setEmail(dto.email());
        u.setSenha(dto.senha());
        u.setTelefone(dto.telefone());
        u.setTipo(dto.tipo());
        service.salvar(u);
        return ResponseEntity.created(URI.create("/usuarios/"+u.getId())).body(u);
    }

    @GetMapping public List<Usuario> listar(){ return service.listar(); }
    @GetMapping("/{id}") public Usuario buscar(@PathVariable Long id){ return service.getUsuario(id); }

    @PutMapping("/{id}")
    public Usuario atualizar(@PathVariable Long id, @Valid @RequestBody CriarUsuarioDTO dto){
        var u = new Usuario();
        u.setId(id);
        u.setNome(dto.nome());
        u.setEmail(dto.email());
        u.setSenha(dto.senha());
        u.setTelefone(dto.telefone());
        u.setTipo(dto.tipo());
        service.atualizar(u);
        return service.getUsuario(id);
    }

    @DeleteMapping("/{id}") public ResponseEntity<Void> excluir(@PathVariable Long id){
        service.excluir(id);
        return ResponseEntity.noContent().build();
    }
}
