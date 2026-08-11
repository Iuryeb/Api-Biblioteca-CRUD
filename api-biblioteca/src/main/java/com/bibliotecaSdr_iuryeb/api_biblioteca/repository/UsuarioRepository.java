package com.bibliotecaSdr_iuryeb.api_biblioteca.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.bibliotecaSdr_iuryeb.api_biblioteca.domain.Usuario;

public interface UsuarioRepository extends JpaRepository<Usuario, Long> {
    
}
