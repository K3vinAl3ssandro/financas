package com.example.financas.controller;

import com.example.financas.model.Orcamento;
import com.example.financas.model.Usuario;
import com.example.financas.repository.OrcamentoRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/orcamentos")
public class OrcamentoController {

    @Autowired
    private OrcamentoRepository orcamentoRepository;

    @GetMapping
    public List<Orcamento> listar(@RequestParam Long usuarioId) {
        Usuario user = new Usuario();
        user.setId(usuarioId);
        return orcamentoRepository.findByUsuario(user);
    }

    @PostMapping
    public Orcamento salvar(@RequestBody Orcamento orcamento, @RequestParam Long usuarioId) {
        Usuario user = new Usuario();
        user.setId(usuarioId);
        orcamento.setUsuario(user);
        
        return orcamentoRepository.findByUsuarioAndCategoriaAndMesAndAno(
                user, orcamento.getCategoria(), orcamento.getMes(), orcamento.getAno())
                .map(existente -> {
                    existente.setValorLimite(orcamento.getValorLimite());
                    return orcamentoRepository.save(existente);
                })
                .orElseGet(() -> orcamentoRepository.save(orcamento));
    }
    @DeleteMapping("/{id}")
public void remover(@PathVariable Long id, @RequestParam Long usuarioId) {
    orcamentoRepository.findById(id).ifPresent(orcamento -> {
        if (orcamento.getUsuario().getId().equals(usuarioId)) {
            orcamentoRepository.deleteById(id);
        }
    });
}
}