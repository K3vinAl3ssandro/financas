package com.example.financas.service;

import com.example.financas.model.Transacao;
import com.example.financas.model.Usuario;
import com.example.financas.repository.TransacaoRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.List;
import java.util.Optional;

@Service
public class TransacaoService {

    @Autowired
    private TransacaoRepository transacaoRepository;

    public Transacao salvar(Transacao transacao) {
        return transacaoRepository.save(transacao);
    }

    public List<Transacao> listarPorUsuario(Usuario usuario) {
        return transacaoRepository.findByUsuario(usuario);
    }

    public Optional<Transacao> buscarPorId(Long id) {
        return transacaoRepository.findById(id);
    }

    public void deletar(Long id) {
        transacaoRepository.deleteById(id);
    }
}