package com.example.financas.repository;

import com.example.financas.model.Meta;
import com.example.financas.model.Usuario;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

public interface MetaRepository extends JpaRepository<Meta, Long> {
    List<Meta> findByUsuario(Usuario usuario);
}