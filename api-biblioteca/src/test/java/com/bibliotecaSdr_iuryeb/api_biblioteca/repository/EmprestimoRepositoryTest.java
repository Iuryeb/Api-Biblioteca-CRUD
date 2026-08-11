package com.bibliotecaSdr_iuryeb.api_biblioteca.repository;

import org.springframework.context.annotation.Import;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.time.LocalDate;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.data.jpa.test.autoconfigure.DataJpaTest;
import org.springframework.boot.jdbc.test.autoconfigure.AutoConfigureTestDatabase;


import com.bibliotecaSdr_iuryeb.api_biblioteca.domain.Autor;
import com.bibliotecaSdr_iuryeb.api_biblioteca.domain.Emprestimo;
import com.bibliotecaSdr_iuryeb.api_biblioteca.domain.Livro;
import com.bibliotecaSdr_iuryeb.api_biblioteca.domain.StatusEmprestimo;
import com.bibliotecaSdr_iuryeb.api_biblioteca.domain.Usuario;
import com.bibliotecaSdr_iuryeb.api_biblioteca.TestcontainersConfiguration;  // CORRETA - a sua classe

@DataJpaTest
@AutoConfigureTestDatabase(replace = AutoConfigureTestDatabase.Replace.NONE)
@Import(TestcontainersConfiguration.class)/* Importa a configuração do Testcontainers para usar o MySQL em testes */
class EmprestimoRepositoryTest {

    @Autowired
    private EmprestimoRepository emprestimoRepository;/* Injeção de dependência para acessar o repositório de empréstimos */

    @Autowired
    private UsuarioRepository usuarioRepository;

    @Autowired
    private LivroRepository livroRepository;

    @Autowired
    private AutorRepository autorRepository;

    @Test/* Anotação para indicar que este é um método de teste */
    void deveContarEmprestimosAtivosDoUsuario() {
        /*Given:cria e salva um Autor */
        Autor autor = new Autor();
        autor.setNome("Machado de Assis");
        autorRepository.save(autor);

        /*Cria e salva um Livro */
        Livro livro = new Livro();
        livro.setTitulo("Dom Casmurro");
        livro.setTema("Romance");
        livro.setIdadeMinima(14);
        livro.setDiaria(2.0f);
        livro.setQuantidade(5);
        livro.setEditora("Ática");
        livro.setAutor(autor);
        livro = livroRepository.save(livro);

        /*Cria e salva um Usuario */
        Usuario usuario = new Usuario();
        usuario.setNome("Iury");
        usuario.setIdade(25);
        usuario = usuarioRepository.save(usuario);

        /*Cria e salva 2 empréstimos: um ATIVO, um DEVOLVIDO */
        Emprestimo emprestimoAtivo = new Emprestimo();
        emprestimoAtivo.setLivro(livro);
        emprestimoAtivo.setUsuario(usuario);
        emprestimoAtivo.setDataInicio(LocalDate.now());
        emprestimoAtivo.setDataFim(LocalDate.now().plusDays(7));
        emprestimoAtivo.setValorTotal(14.0f);
        emprestimoAtivo.setStatus(StatusEmprestimo.ATIVO);
        emprestimoRepository.save(emprestimoAtivo);

        Emprestimo emprestimoDevolvido = new Emprestimo();
        emprestimoDevolvido.setLivro(livro);
        emprestimoDevolvido.setUsuario(usuario);
        emprestimoDevolvido.setDataInicio(LocalDate.now());
        emprestimoDevolvido.setDataFim(LocalDate.now().plusDays(7));
        emprestimoDevolvido.setValorTotal(14.0f);
        emprestimoDevolvido.setStatus(StatusEmprestimo.DEVOLVIDO);
        emprestimoRepository.save(emprestimoDevolvido);

        // When
        long total = emprestimoRepository.countByUsuarioAndStatus(usuario, StatusEmprestimo.ATIVO);

        // Then
        assertEquals(1, total);
        }
}