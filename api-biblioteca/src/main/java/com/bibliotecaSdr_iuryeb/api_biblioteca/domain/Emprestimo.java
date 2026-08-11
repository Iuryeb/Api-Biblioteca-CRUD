package com.bibliotecaSdr_iuryeb.api_biblioteca.domain;

import java.time.LocalDate;

import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Table(name = "emprestimos") /*Essa anotação é para falar que a classe Emprestimo é uma tabela do banco de dados, e o nome da tabela é emprestimos */
@Entity(name = "Emprestimo") /*Essa anotação é para falar que a classe Emprestimo é uma entidade do banco de dados, e o nome da entidade é Emprestimo */
@NoArgsConstructor/*Essa anotação é do Lombok, e é para gerar um construtor sem argumentos automaticamente, ou seja, não precisa criar o construtor sem argumentos manualmente */
@AllArgsConstructor/*Essa anotação é do Lombok, e é para gerar um construtor com todos os argumentos automaticamente, ou seja, não precisa criar o construtor com todos os argumentos manualmente */
@Setter
@Getter
public class Emprestimo {
    
    @Id
    @GeneratedValue(strategy = jakarta.persistence.GenerationType.IDENTITY) /*Essa anotação é para falar que o campo id é a chave primária da tabela, e que o valor do id é gerado automaticamente pelo banco de dados */
    private Long id;
    private LocalDate dataInicio;
    private LocalDate dataFim;
    private Float valorTotal;

    @Enumerated(EnumType.STRING) /*Essa anotação é para falar que o campo status é um enum, e que o valor do enum é armazenado como string no banco de dados */
    private StatusEmprestimo status;

    @ManyToOne/*Essa anotação é para falar que a classe Emprestimo tem uma relação de muitos para um com a classe Livro */
    @JoinColumn(name = "livro_id")/*Essa anotação é para falar que o campo livro_id é a chave estrangeira da tabela emprestimos, e que ele referencia o campo id da tabela livros */
    private Livro livro;
    @ManyToOne/*Essa anotação é para falar que a classe Emprestimo tem uma relação de muitos para um com a classe Usuario */
    @JoinColumn(name = "usuario_id")/*Essa anotação é para falar que o campo usuario_id é a chave estrangeira da tabela emprestimos, e que ele referencia o campo id da tabela usuarios */
    private Usuario usuario;
   
}
