package com.example.financas.repository;

import com.example.financas.model.Alerta;
import com.example.financas.model.Usuario;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

public interface AlertaRepository extends JpaRepository<Alerta, Long> {
    List<Alerta> findByUsuarioOrderByCriadoEmDesc(Usuario usuario);
}