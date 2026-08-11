package com.bibliotecaSdr_iuryeb.api_biblioteca.service;

import java.util.List;

import org.springframework.stereotype.Service;

import com.bibliotecaSdr_iuryeb.api_biblioteca.domain.Usuario;
import com.bibliotecaSdr_iuryeb.api_biblioteca.exception.RecursoNaoEncontradoException;
import com.bibliotecaSdr_iuryeb.api_biblioteca.repository.UsuarioRepository;

import lombok.RequiredArgsConstructor;

@Service /* Anotação para indicar que esta classe é um serviço do Spring Boot */
@RequiredArgsConstructor /* Anotação do Lombok para gerar um construtor com argumentos obrigatórios */

public class UsuarioService {

    private final UsuarioRepository usuarioRepository; /* Injeção de dependência para acessar o repositório de usuários */

    public Usuario salvar (Usuario usuario) { /* Método para salvar um usuário no banco de dados */
        return usuarioRepository.save(usuario); /* Chama o método save do repositório para salvar o usuário e retorna o usuário salvo */
    }
    public void deletar(Long id) { /* Método para deletar um usuário pelo ID */
        usuarioRepository.deleteById(id); /* Chama o método deleteById do repositório para deletar o usuário pelo ID */
    }
    public List<Usuario> listarTodos() { /* Método para listar todos os usuários */
        return usuarioRepository.findAll(); /* Chama o método findAll do repositório para buscar todos os usuários e retorna a lista de usuários */
    }
    public Usuario buscarPorId(Long id) { /* Método para buscar um usuário pelo ID */
        return usuarioRepository.findById(id).orElseThrow(() -> new RecursoNaoEncontradoException("Usuário não encontrado")); /* Chama o método findById do repositório para encontrar o usuário pelo ID e retorna o usuário encontrado ou lança uma exceção se não encontrado */
    }

}
