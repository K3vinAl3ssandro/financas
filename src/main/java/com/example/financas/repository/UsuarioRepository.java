package com.example.financas.repository;

import com.example.financas.model.Usuario;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.util.Optional;

@Repository
public interface UsuarioRepository extends JpaRepository<Usuario, Long> {
    
    // Aqui permite buscar um usuário pelo e-mail
    Optional<Usuario> findByEmail(String email);
}