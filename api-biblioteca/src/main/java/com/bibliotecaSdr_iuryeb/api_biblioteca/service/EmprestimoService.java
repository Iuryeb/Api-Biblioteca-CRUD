package com.bibliotecaSdr_iuryeb.api_biblioteca.service;


import java.time.LocalDate;
import java.util.List;

import org.springframework.stereotype.Service;

import com.bibliotecaSdr_iuryeb.api_biblioteca.domain.Emprestimo;
import com.bibliotecaSdr_iuryeb.api_biblioteca.domain.Livro;
import com.bibliotecaSdr_iuryeb.api_biblioteca.domain.StatusEmprestimo;
import com.bibliotecaSdr_iuryeb.api_biblioteca.exception.RecursoNaoEncontradoException;
import com.bibliotecaSdr_iuryeb.api_biblioteca.exception.RegraNegocioException;
import com.bibliotecaSdr_iuryeb.api_biblioteca.repository.EmprestimoRepository;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class EmprestimoService {

    private final EmprestimoRepository emprestimoRepository ;/* Injeção de dependência para acessar o repositório de empréstimos */
    private final LivroService livroService; /* Injeção de dependência para acessar o serviço de livros */
    private final UsuarioService usuarioService; /* Injeção de dependência para acessar o serviço de usuários */

    public Emprestimo salvar(Emprestimo emprestimo) { /* Método para salvar um empréstimo no banco de dados */
        return emprestimoRepository.save(emprestimo); /* Chama o método save do repositório para salvar o empréstimo e retorna o empréstimo salvo */
    }
    public void deletar(Long id) { /* Método para deletar um empréstimo pelo ID */
        emprestimoRepository.deleteById(id); /* Chama o método deleteById do repositório para deletar o empréstimo pelo ID */
    }
    public Emprestimo buscarPorId(Long id) { /* Método para buscar um empréstimo pelo ID */
        return emprestimoRepository.findById(id).orElseThrow(() -> new RecursoNaoEncontradoException("Empréstimo não encontrado")); /* Chama o método findById do repositório para encontrar o empréstimo pelo ID e retorna o empréstimo encontrado ou lança uma exceção se não encontrado */
    }
    public List<Emprestimo> listarTodos() { /* Método para listar todos os empréstimos */
        return emprestimoRepository.findAll(); /* Chama o método findAll do repositório para retornar todos os empréstimos */
    }

    /*Regras de negócio para o serviço de empréstimos */ 

    public Emprestimo realizarEmprestimo(Long idLivro, Long idUsuario, Long dias) { /* Método para realizar um empréstimo */
        var livro = livroService.buscarPorId(idLivro); /* Busca o livro pelo ID usando o serviço de livros */
        var usuario = usuarioService.buscarPorId(idUsuario); /* Busca o usuário pelo ID usando o serviço de usuários */

        /*Condições de aluguel */
        if (livro.getQuantidade() <= 0) { /* Verifica se o livro está disponível para empréstimo */
            throw new RegraNegocioException("Livro indisponível para empréstimo"); /* Lança uma exceção se o livro não estiver disponível */
        }
        if(usuario.getIdade() < livro.getIdadeMinima() ) { /* Verifica se a idade do usuário é compatível com a idade mínima do livro */
            throw new RegraNegocioException("Usuário menor de idade não pode realizar empréstimo"); /* Lança uma exceção se o usuário for menor de idade */
        }
        if(emprestimoRepository.countByUsuarioAndStatus(usuario, StatusEmprestimo.ATIVO) >= 3) {
            throw new RegraNegocioException("Usuário já possui empréstimos ativos"); /* Lança uma exceção se o usuário já tiver empréstimos ativos */
        }
        livro.setQuantidade(livro.getQuantidade() - 1);
        livroService.salvar(livro); /* Atualiza a quantidade do livro no banco de dados após o empréstimo */

        LocalDate dataInicio = LocalDate.now(); /* Obtém a data atual */
        LocalDate dataFim = dataInicio.plusDays(dias); /* Calcula a data de devolução adicionando 7 dias à data do empréstimo */
        Float valorTotal = livro.getDiaria() * dias; /* Calcula o valor total do empréstimo multiplicando a diária do livro pelo número de dias */
        StatusEmprestimo status = StatusEmprestimo.ATIVO; /* Define o status do empréstimo como "Ativo" */

        Emprestimo emprestimo = new Emprestimo(); /* Cria um novo objeto de empréstimo */
        emprestimo.setLivro(livro); /* Define o livro do empréstimo */
        emprestimo.setUsuario(usuario); /* Define o usuário do empréstimo */
        emprestimo.setDataInicio(dataInicio); /* Define a data de início do empréstimo */
        emprestimo.setDataFim(dataFim); /* Define a data de devolução do empréstimo */
        emprestimo.setValorTotal(valorTotal);
        emprestimo.setStatus(status);
    
        return emprestimoRepository.save(emprestimo); /* Salva o empréstimo no banco de dados e retorna o empréstimo salvo */
        
        

    }
    public Emprestimo devolverEmprestimo(Long id) {
    Emprestimo emprestimo = buscarPorId(id);

    emprestimo.setStatus(StatusEmprestimo.DEVOLVIDO);

    Livro livro = emprestimo.getLivro();
    livro.setQuantidade(livro.getQuantidade() + 1);
    livroService.salvar(livro);

    return emprestimoRepository.save(emprestimo);
    }

}