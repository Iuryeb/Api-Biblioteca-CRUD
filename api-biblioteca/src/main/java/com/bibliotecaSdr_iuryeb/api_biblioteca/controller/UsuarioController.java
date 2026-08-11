package com.bibliotecaSdr_iuryeb.api_biblioteca.controller;

import jakarta.validation.Valid;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.bibliotecaSdr_iuryeb.api_biblioteca.domain.Usuario;
import com.bibliotecaSdr_iuryeb.api_biblioteca.service.UsuarioService;
import org.springframework.web.bind.annotation.RequestBody;  
import lombok.RequiredArgsConstructor;

@RestController
@RequestMapping("/usuarios")
@RequiredArgsConstructor/* Anotação do Lombok para gerar um construtor com argumentos obrigatórios */
public class UsuarioController {

    private final UsuarioService usuarioService; /* Injeção de dependência para acessar o serviço de usuários */

    @PostMapping
    public ResponseEntity cadastrar(@Valid @RequestBody Usuario usuario) {
        var usuarioSalvo = usuarioService.salvar(usuario);
        return ResponseEntity.ok(usuarioSalvo);
    }
    @GetMapping
    public ResponseEntity listarTodos() {
        var usuarios = usuarioService.listarTodos();
        return ResponseEntity.ok(usuarios);
    }
    @GetMapping("/{id}")
    public ResponseEntity buscarPorId(@PathVariable Long id) {
        var usuario = usuarioService.buscarPorId(id);
        return ResponseEntity.ok(usuario);
    }
    @DeleteMapping("/{id}")
    public ResponseEntity deletar(@PathVariable Long id) {
        usuarioService.deletar(id);
        return ResponseEntity.noContent().build();
    }
    
}
