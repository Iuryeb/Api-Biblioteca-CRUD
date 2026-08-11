package com.bibliotecaSdr_iuryeb.api_biblioteca.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.bibliotecaSdr_iuryeb.api_biblioteca.domain.Autor;

public interface AutorRepository extends JpaRepository<Autor, Long> {
     
}
