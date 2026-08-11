package com.bibliotecaSdr_iuryeb.api_biblioteca.controller;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import com.bibliotecaSdr_iuryeb.api_biblioteca.service.EmprestimoService;
import lombok.RequiredArgsConstructor;

@RestController
@RequestMapping("/emprestimos")
@RequiredArgsConstructor/* Anotação do Lombok para gerar um construtor com argumentos obrigatórios */

public class EmprestimoController {

    private final EmprestimoService emprestimoService; /* Injeção de dependência para acessar o serviço de empréstimos */
    

    @PostMapping
    public ResponseEntity realizarEmprestimo(@RequestParam Long idLivro, @RequestParam Long idUsuario, @RequestParam Long dias) {
        var emprestimo = emprestimoService.realizarEmprestimo(idLivro, idUsuario, dias);
        return ResponseEntity.ok(emprestimo);
    }
    @GetMapping
    public ResponseEntity listarTodos() {
        var emprestimos = emprestimoService.listarTodos();
        return ResponseEntity.ok(emprestimos);
    }
    @GetMapping("/{id}")
    public ResponseEntity buscarPorId(@PathVariable Long id) {
        var emprestimo = emprestimoService.buscarPorId(id);
        return ResponseEntity.ok(emprestimo);
    }
    @DeleteMapping("/{id}")
    public ResponseEntity deletar(@PathVariable Long id) {
        emprestimoService.deletar(id);
        return ResponseEntity.noContent().build();
    }
    @PutMapping("/{id}/devolver")
    public ResponseEntity devolver(@PathVariable Long id) {
        var emprestimo = emprestimoService.devolverEmprestimo(id);
        return ResponseEntity.ok(emprestimo);
    }
    
}
