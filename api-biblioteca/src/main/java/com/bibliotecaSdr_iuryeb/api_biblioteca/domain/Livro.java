package com.bibliotecaSdr_iuryeb.api_biblioteca.domain;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;

import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.AllArgsConstructor;
import lombok.Setter;

@Table(name = "livros") /*Essa anotação é para falar que a classe Livro é uma tabela do banco de dados, e o nome da tabela é livros */
@Entity(name = "Livro") /*Essa anotação é para falar que a classe Livro é uma entidade do banco de dados, e o nome da entidade é Livro */
@NoArgsConstructor
@AllArgsConstructor
@Getter
@Setter
public class Livro {
    
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY) /*Essa anotação é para falar que o campo id é a chave primária da tabela, e que o valor do id é gerado automaticamente pelo banco de dados */   
    private Long id;
    @NotBlank(message = "O título do livro é obrigatório") /*Essa anotação é para falar que o campo titulo não pode ser nulo ou vazio, e que a mensagem de erro é "O título do livro é obrigatório" */
    private String titulo;
    @NotBlank(message = "O tema do livro é obrigatório") /*Essa anotação é para falar que o campo tema não pode ser nulo ou vazio, e que a mensagem de erro é "O tema do livro é obrigatório" */
    private String tema;
    @Min(value = 0, message = "A idade mínima do livro é obrigatória") /*Essa anotação é para falar que o campo idadeMinima não pode ser nulo, e que a mensagem de erro é "A idade mínima do livro é obrigatória" */
    private int idadeMinima;
    @Positive( message = "O valor da diária do livro não pode ser negativo") /*Essa anotação é para falar que o campo diaria não pode ser negativo, e que a mensagem de erro é "O valor da diária do livro não pode ser negativo" */
    private float diaria;
    @Min(value = 0, message = "A quantidade de livros não pode ser negativa") /*Essa anotação é para falar que o campo quantidade não pode ser negativo, e que a mensagem de erro é "A quantidade de livros não pode ser negativa" */
    private int quantidade;
    private String editora;
    
    @ManyToOne/*Essa anotação é para falar que a classe Livro tem uma relação de muitos para um com a classe Autor */
    @JoinColumn(name = "autor_id")/*Essa anotação é para falar que o campo autor_id é a chave estrangeira da tabela livros, e que ele referencia o campo id da tabela autores */
    @NotNull(message = "O autor do livro é obrigatório") /*Essa anotação é para falar que o campo autor não pode ser nulo, e que a mensagem de erro é "O autor do livro é obrigatório" */
    private Autor autor;
}
