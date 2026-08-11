package com.bibliotecaSdr_iuryeb.api_biblioteca.service;

import java.util.List;

import org.springframework.stereotype.Service;

import com.bibliotecaSdr_iuryeb.api_biblioteca.domain.Autor;
import com.bibliotecaSdr_iuryeb.api_biblioteca.repository.AutorRepository;
import com.bibliotecaSdr_iuryeb.api_biblioteca.exception.RecursoNaoEncontradoException;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class AutorService  {

    private final AutorRepository autorRepository;
    
    public Autor salvar (Autor autor) {
        return autorRepository.save(autor);
    }
    public void deletar(Long id) {
        autorRepository.deleteById(id);
    }
    public List<Autor> listarTodos() {
        return autorRepository.findAll();
    }

    public Autor buscarPorId(Long id) {
        return autorRepository.findById(id).orElseThrow(() -> new RecursoNaoEncontradoException("Autor não encontrado"));
    }
    
}