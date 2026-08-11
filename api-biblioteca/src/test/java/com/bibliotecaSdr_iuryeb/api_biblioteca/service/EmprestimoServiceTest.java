package com.bibliotecaSdr_iuryeb.api_biblioteca.service;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.Mock;
import org.mockito.InjectMocks;
import org.mockito.junit.jupiter.MockitoExtension;

import com.bibliotecaSdr_iuryeb.api_biblioteca.domain.Emprestimo;
import com.bibliotecaSdr_iuryeb.api_biblioteca.domain.Livro;
import com.bibliotecaSdr_iuryeb.api_biblioteca.domain.StatusEmprestimo;
import com.bibliotecaSdr_iuryeb.api_biblioteca.domain.Usuario;
import com.bibliotecaSdr_iuryeb.api_biblioteca.exception.RecursoNaoEncontradoException;
import com.bibliotecaSdr_iuryeb.api_biblioteca.exception.RegraNegocioException;
import com.bibliotecaSdr_iuryeb.api_biblioteca.repository.EmprestimoRepository;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.when;

import java.util.Optional;

@ExtendWith(MockitoExtension.class)
class EmprestimoServiceTest {

    @Mock
    private EmprestimoRepository emprestimoRepository;

    @Mock
    private LivroService livroService;

    @Mock
    private UsuarioService usuarioService;

    @InjectMocks
    private EmprestimoService emprestimoService;

    @Test
    void deveLancarExcecaoQuandoLivroSemEstoque() {
        // Given
        Livro livro = new Livro();
        livro.setQuantidade(0);

        Usuario usuario = new Usuario();
        usuario.setIdade(20);

        when(livroService.buscarPorId(1L)).thenReturn(livro);
        when(usuarioService.buscarPorId(1L)).thenReturn(usuario);

        // When / Then
        assertThrows(RegraNegocioException.class, () -> {
            emprestimoService.realizarEmprestimo(1L, 1L, 7L);
        });
    }
    @Test
    void deveLancarExcecaoQuandoIdadeIncompativel() {
        Livro livro = new Livro();
        livro.setQuantidade(5);
        livro.setIdadeMinima(18);

        Usuario usuario = new Usuario();
        usuario.setIdade(15);

        when(livroService.buscarPorId(1L)).thenReturn(livro);
        when(usuarioService.buscarPorId(1L)).thenReturn(usuario);

        assertThrows(RegraNegocioException.class, () -> {
            emprestimoService.realizarEmprestimo(1L, 1L, 7L);
        });
    }
    @Test
    void deveLancarExcecaoQuandoUsuarioTemTresEmprestimosAtivos() {
        Livro livro = new Livro();
        livro.setQuantidade(5);
        livro.setIdadeMinima(18);

        Usuario usuario = new Usuario();
        usuario.setIdade(20);

        when(livroService.buscarPorId(1L)).thenReturn(livro);
        when(usuarioService.buscarPorId(1L)).thenReturn(usuario);
        when(emprestimoRepository.countByUsuarioAndStatus(usuario, StatusEmprestimo.ATIVO)).thenReturn(3L);

        assertThrows(RegraNegocioException.class, () -> {
            emprestimoService.realizarEmprestimo(1L, 1L, 7L);
        });
    }
    @Test
    void deveRealizarEmprestimoComSucesso() {
        Livro livro = new Livro();
        livro.setQuantidade(5);
        livro.setIdadeMinima(18);
        livro.setDiaria(2.0f);

        Usuario usuario = new Usuario();
        usuario.setIdade(20);

        when(livroService.buscarPorId(1L)).thenReturn(livro);
        when(usuarioService.buscarPorId(1L)).thenReturn(usuario);
        when(emprestimoRepository.countByUsuarioAndStatus(usuario, StatusEmprestimo.ATIVO)).thenReturn(2L);
        when(emprestimoRepository.save(any(Emprestimo.class))).thenAnswer(invocation -> invocation.getArgument(0));

        Emprestimo resultado = emprestimoService.realizarEmprestimo(1L, 1L, 7L);

        assertNotNull(resultado);
        assertEquals(StatusEmprestimo.ATIVO, resultado.getStatus());
    }
    @Test
    void deveDevolverEmprestimoEAtualizarEstoque() {
        Livro livro = new Livro();
        livro.setQuantidade(3);

        Emprestimo emprestimo = new Emprestimo();
        emprestimo.setLivro(livro);
        emprestimo.setStatus(StatusEmprestimo.ATIVO);

        when(emprestimoRepository.findById(1L)).thenReturn(Optional.of(emprestimo));
        when(emprestimoRepository.save(any(Emprestimo.class))).thenAnswer(invocation -> invocation.getArgument(0));

        Emprestimo resultado = emprestimoService.devolverEmprestimo(1L);

        assertEquals(StatusEmprestimo.DEVOLVIDO, resultado.getStatus());
        assertEquals(4, livro.getQuantidade());
    }
    @Test
    void deveLancarExcecaoQuandoEmprestimoNaoEncontrado() {
        when(emprestimoRepository.findById(1L)).thenReturn(Optional.empty());

        assertThrows(RecursoNaoEncontradoException.class, () -> {
            emprestimoService.buscarPorId(1L);
        });
    }
}