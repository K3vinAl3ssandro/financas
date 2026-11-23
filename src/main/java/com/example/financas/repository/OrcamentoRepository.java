package com.example.financas.repository;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.ManyToOne;
import lombok.Data;
import com.example.financas.model.Orcamento;
import com.example.financas.model.Usuario;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;
import java.util.Optional;

public interface OrcamentoRepository extends JpaRepository<Orcamento, Long> {
    List<Orcamento> findByUsuario(Usuario usuario);
    Optional<Orcamento> findByUsuarioAndCategoriaAndMesAndAno(Usuario usuario, String categoria, Integer mes, Integer ano);
}