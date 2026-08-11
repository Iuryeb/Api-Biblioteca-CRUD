package com.bibliotecaSdr_iuryeb.api_biblioteca.controller;

import jakarta.validation.Valid;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.bibliotecaSdr_iuryeb.api_biblioteca.domain.Autor;
import com.bibliotecaSdr_iuryeb.api_biblioteca.service.AutorService;

import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.RequestBody;


@RestController
@RequestMapping("/autores")
@RequiredArgsConstructor/* Anotação do Lombok para gerar um construtor com argumentos obrigatórios */
public class AutorController {

    private final AutorService autorService; /* Injeção de dependência para acessar o serviço de autores */

    @PostMapping
    public ResponseEntity cadastrar(@Valid @RequestBody Autor autor) {
        var autorSalvo = autorService.salvar(autor);
        return ResponseEntity.ok(autorSalvo);
    }
    @GetMapping
    public ResponseEntity listarTodos() {
        var autores = autorService.listarTodos();
        return ResponseEntity.ok(autores);
    }
    @GetMapping("/{id}")
    public ResponseEntity buscarPorId(@PathVariable Long id) {
        var autor = autorService.buscarPorId(id);
        return ResponseEntity.ok(autor);
    }
    @DeleteMapping("/{id}")
    public ResponseEntity deletar(@PathVariable Long id) {
        autorService.deletar(id);
        return ResponseEntity.noContent().build();
    }
    
}
