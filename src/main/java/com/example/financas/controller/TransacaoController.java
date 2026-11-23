package com.example.financas.controller;

import com.example.financas.model.Transacao;
import com.example.financas.model.Usuario;
import com.example.financas.repository.UsuarioRepository;
import com.example.financas.service.TransacaoService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/api/transacoes")
public class TransacaoController {

    @Autowired
    private TransacaoService transacaoService;

    @Autowired
    private UsuarioRepository usuarioRepository;

    // Salvar nova transação
    @PostMapping
    public ResponseEntity<?> salvar(@RequestBody Transacao transacao, @RequestParam Long usuarioId) {
        Optional<Usuario> usuarioOpt = usuarioRepository.findById(usuarioId);
        if (usuarioOpt.isEmpty()) {
            return ResponseEntity.badRequest().body("Usuário não encontrado.");
        }
        transacao.setUsuario(usuarioOpt.get());
        Transacao salva = transacaoService.salvar(transacao);
        return ResponseEntity.ok(salva);
    }

    // Listar transações de um usuário
    @GetMapping
    public ResponseEntity<?> listar(@RequestParam Long usuarioId) {
        Optional<Usuario> usuarioOpt = usuarioRepository.findById(usuarioId);
        if (usuarioOpt.isEmpty()) {
            return ResponseEntity.badRequest().body("Usuário não encontrado.");
        }
        List<Transacao> transacoes = transacaoService.listarPorUsuario(usuarioOpt.get());
        return ResponseEntity.ok(transacoes);
    }

    // Deletar transação
    @DeleteMapping("/{id}")
    public ResponseEntity<?> deletar(@PathVariable Long id, @RequestParam Long usuarioId) {
        Optional<Transacao> transacaoOpt = transacaoService.buscarPorId(id);
        if (transacaoOpt.isEmpty()) {
            return ResponseEntity.notFound().build();
        }
        if (!transacaoOpt.get().getUsuario().getId().equals(usuarioId)) {
            return ResponseEntity.status(403).body("Acesso negado.");
        }
        transacaoService.deletar(id);
        return ResponseEntity.ok().build();
    }

    // Editar transação
    @PutMapping("/{id}")
    public ResponseEntity<?> editar(@PathVariable Long id, @RequestParam Long usuarioId, @RequestBody Transacao dadosNovos) {
        Optional<Transacao> transacaoOpt = transacaoService.buscarPorId(id);
        if (transacaoOpt.isEmpty()) {
            return ResponseEntity.notFound().build();
        }
        Transacao transacao = transacaoOpt.get();
        if (!transacao.getUsuario().getId().equals(usuarioId)) {
            return ResponseEntity.status(403).body("Acesso negado.");
        }
        transacao.setDescricao(dadosNovos.getDescricao());
        transacao.setValor(dadosNovos.getValor());
        transacao.setCategoria(dadosNovos.getCategoria());
        transacao.setTipo(dadosNovos.getTipo());
        transacao.setData(dadosNovos.getData());
        return ResponseEntity.ok(transacaoService.salvar(transacao));
    }

} 