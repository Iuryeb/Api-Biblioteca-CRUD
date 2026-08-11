package com.bibliotecaSdr_iuryeb.api_biblioteca.service;

import java.util.List;

import org.springframework.stereotype.Service;

import com.bibliotecaSdr_iuryeb.api_biblioteca.domain.Livro;
import com.bibliotecaSdr_iuryeb.api_biblioteca.exception.RecursoNaoEncontradoException;
import com.bibliotecaSdr_iuryeb.api_biblioteca.repository.LivroRepository;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class LivroService {
    
    private final LivroRepository livroRepository;/* Injeção de dependência para acessar o repositório de livros */

    public Livro salvar(Livro livro) { /* Método para salvar um livro no banco de dados */
        return livroRepository.save(livro); /* Chama o método save do repositório para salvar o livro e retorna o livro salvo */
    }
    public void deletar(Long id) { /* Método para deletar um livro pelo ID */
        livroRepository.deleteById(id); /* Chama o método deleteById do repositório para deletar o livro pelo ID */
    }
    public List<Livro> listarTodos() { /* Método para listar todos os livros */
        return livroRepository.findAll(); /* Chama o método findAll do repositório para buscar todos os livros e retorna a lista de livros */
    }
    public Livro buscarPorId(Long id) { /* Método para buscar um livro pelo ID */
        return livroRepository.findById(id).orElseThrow(() -> new RecursoNaoEncontradoException("Livro não encontrado")); /* Chama o método findById do repositório para encontrar o livro pelo ID e retorna o livro encontrado ou lança uma exceção se não encontrado */
    }
    public Livro atualizar(Long id, Livro dadosNovos) {
    Livro livroExistente = buscarPorId(id);
    
        livroExistente.setTitulo(dadosNovos.getTitulo());
        livroExistente.setTema(dadosNovos.getTema());
        livroExistente.setIdadeMinima(dadosNovos.getIdadeMinima());
        livroExistente.setDiaria(dadosNovos.getDiaria());
        livroExistente.setQuantidade(dadosNovos.getQuantidade());
        livroExistente.setEditora(dadosNovos.getEditora());
        livroExistente.setAutor(dadosNovos.getAutor());
    
        return livroRepository.save(livroExistente);
    }
    public Livro adicionarEstoque(Long id, int quantidadeAdicional) {
        Livro livro = buscarPorId(id);
        livro.setQuantidade(livro.getQuantidade() + quantidadeAdicional);
        return livroRepository.save(livro);
    }  
  
    
    
}
