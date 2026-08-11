package com.bibliotecaSdr_iuryeb.api_biblioteca.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import com.bibliotecaSdr_iuryeb.api_biblioteca.domain.Emprestimo;
import com.bibliotecaSdr_iuryeb.api_biblioteca.domain.StatusEmprestimo;
import com.bibliotecaSdr_iuryeb.api_biblioteca.domain.Usuario;

public interface EmprestimoRepository extends JpaRepository<Emprestimo, Long> {

    long countByUsuarioAndStatus(Usuario usuario, StatusEmprestimo status); /* Método para contar o número de empréstimos ativos de um usuário específico */
    
}
