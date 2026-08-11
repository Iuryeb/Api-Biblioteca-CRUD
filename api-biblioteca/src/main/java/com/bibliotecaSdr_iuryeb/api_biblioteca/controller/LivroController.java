package com.bibliotecaSdr_iuryeb.api_biblioteca.controller;

import jakarta.validation.Valid;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PatchMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.bibliotecaSdr_iuryeb.api_biblioteca.domain.Livro;
import com.bibliotecaSdr_iuryeb.api_biblioteca.service.LivroService;
import org.springframework.web.bind.annotation.RequestBody;  
import lombok.RequiredArgsConstructor;

@RestController
@RequestMapping("/livros")
@RequiredArgsConstructor/* Anotação do Lombok para gerar um construtor com argumentos obrigatórios */
public class LivroController {

    private final LivroService livroService; /* Injeção de dependência para acessar o serviço de livros */

    @PostMapping
    public ResponseEntity cadastrar(@Valid @RequestBody Livro livro) {
        var livroSalvo = livroService.salvar(livro);
        return ResponseEntity.ok(livroSalvo);
    }
    @GetMapping("{id}")
    public ResponseEntity buscarPorId(@PathVariable Long id) {
        var livro = livroService.buscarPorId(id);
        return ResponseEntity.ok(livro);
    }
    @GetMapping
    public ResponseEntity listarTodos() {
        var livros = livroService.listarTodos();
        return ResponseEntity.ok(livros);
    }
    @DeleteMapping("/{id}")
    public ResponseEntity deletar(@PathVariable Long id) {
        livroService.deletar(id);
        return ResponseEntity.noContent().build();
    }
    @PutMapping("/{id}")
    public ResponseEntity atualizar(@PathVariable Long id,@Valid @RequestBody Livro livro) {
        var livroAtualizado = livroService.atualizar(id, livro);
        return ResponseEntity.ok(livroAtualizado);
    }
    @PatchMapping("/{id}/estoque")
    public ResponseEntity adicionarEstoque(@PathVariable Long id, @RequestParam int quantidade) {
        var livroAtualizado = livroService.adicionarEstoque(id, quantidade);
        return ResponseEntity.ok(livroAtualizado);
    }


    
}
