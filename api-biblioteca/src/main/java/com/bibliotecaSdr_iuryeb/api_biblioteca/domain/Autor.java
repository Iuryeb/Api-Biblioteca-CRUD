package com.bibliotecaSdr_iuryeb.api_biblioteca.domain;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import jakarta.validation.constraints.NotBlank;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
 

@Table(name = "autores") /*Essa anotação é para falar que a classe Autor é uma tabela do banco de dados, e o nome da tabela é autores */
@Entity(name = "Autor") /*Essa anotação é para falar que a classe Autor é uma entidade do banco de dados, e o nome da entidade é Autor */
@NoArgsConstructor/*Essa anotação é do Lombok, e é para gerar um construtor sem argumentos automaticamente, ou seja, não precisa criar o construtor sem argumentos manualmente */
@AllArgsConstructor/*Essa anotação é do Lombok, e é para gerar um construtor com todos os argumentos automaticamente, ou seja, não precisa criar o construtor com todos os argumentos manualmente */
@Getter /*Essa anotação é do Lombok, e é para gerar os métodos getters automaticamente, ou seja, não precisa criar os métodos getters manualmente */
@Setter /*Essa anotação é do Lombok, e é para gerar os métodos setters automaticamente, ou seja, não precisa criar os métodos setters manualmente */

public class Autor {

    @Id@GeneratedValue(strategy = GenerationType.IDENTITY) /*Essa anotação é para falar que o campo id é a chave primária da tabela, e que o valor do id é gerado automaticamente pelo banco de dados */
    private Long id;
    @NotBlank(message = "O nome do autor é obrigatório") /*Essa anotação é para falar que o campo nome não pode ser nulo ou vazio, e que a mensagem de erro é "O nome do autor é obrigatório" */
    private String nome;
    
}
