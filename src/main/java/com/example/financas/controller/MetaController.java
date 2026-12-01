package com.example.financas.controller;

import com.example.financas.model.Alerta;
import com.example.financas.model.Meta;
import com.example.financas.model.Usuario;
import com.example.financas.repository.AlertaRepository;
import com.example.financas.repository.MetaRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api")
public class MetaController {

    @Autowired private MetaRepository metaRepository;
    @Autowired private AlertaRepository alertaRepository;

    private Usuario usuario(Long id) {
        Usuario u = new Usuario();
        u.setId(id);
        return u;
    }

    @GetMapping("/metas")
    public List<Meta> listarMetas(@RequestParam Long usuarioId) {
        return metaRepository.findByUsuario(usuario(usuarioId));
    }

    @PostMapping("/metas")
    public Meta criarMeta(@RequestBody Meta meta, @RequestParam Long usuarioId) {
        meta.setId(null);
        meta.setConcluida(false);
        meta.setUsuario(usuario(usuarioId));
        return metaRepository.save(meta);
    }

    @DeleteMapping("/metas/{id}")
    public ResponseEntity<Void> excluirMeta(@PathVariable Long id, @RequestParam Long usuarioId) {
        return metaRepository.findById(id)
                .filter(m -> m.getUsuario().getId().equals(usuarioId))
                .map(m -> { metaRepository.delete(m); return ResponseEntity.noContent().<Void>build(); })
                .orElse(ResponseEntity.notFound().build());
    }

    @PostMapping("/metas/{id}/concluir")
    public ResponseEntity<Void> concluirMeta(@PathVariable Long id, @RequestParam Long usuarioId) {
        return metaRepository.findById(id)
                .filter(m -> m.getUsuario().getId().equals(usuarioId) && !m.isConcluida())
                .map(m -> {
                    m.setConcluida(true);
                    metaRepository.save(m);
                    Alerta a = new Alerta();
                    a.setUsuario(m.getUsuario());
                    a.setMensagem("🎯 Meta batida: " + m.getTitulo());
                    alertaRepository.save(a);
                    return ResponseEntity.ok().<Void>build();
                })
                .orElse(ResponseEntity.notFound().build());
    }

    @GetMapping("/alertas")
    public List<Alerta> listarAlertas(@RequestParam Long usuarioId) {
        return alertaRepository.findByUsuarioOrderByCriadoEmDesc(usuario(usuarioId));
    }

    @DeleteMapping("/alertas/{id}")
    public ResponseEntity<Void> excluirAlerta(@PathVariable Long id, @RequestParam Long usuarioId) {
        return alertaRepository.findById(id)
                .filter(a -> a.getUsuario().getId().equals(usuarioId))
                .map(a -> { alertaRepository.delete(a); return ResponseEntity.noContent().<Void>build(); })
                .orElse(ResponseEntity.notFound().build());
    }
}