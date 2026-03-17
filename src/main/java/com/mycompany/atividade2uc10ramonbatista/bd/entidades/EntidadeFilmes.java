/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.atividade2uc10ramonbatista.bd.entidades;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import java.time.LocalDate;

/**
 *entidade responsavel por representar a tabela de filmes
 *cada uma de suas variaveis representa uma coluna da tabela 
 * 
 *@author ramon
 */
@Entity
@Table(name = "filmes")
public class EntidadeFilmes {
    @Id
    @Column(name = "id")
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    
    @Column(name = "nome")
    private String nome;
    @Column(name = "datalancamento")
    private LocalDate dataLancamento;
    @Column(name="categoria")
    private String categoria;
    /**
     *@return  retornar o id do filme
     */
    public Long getId() {
        return id;
    }
     /**
     *@param id  define o id do filme
     */
    public void setId(Long id) {
        this.id = id;
    }
   /**
     *@return  retornar o nome do filme
     */
    public String getNome() {
        return nome;
    }
     /**
     *@param nome define o nome do filme
     */
    public void setNome(String nome) {
        this.nome = nome;
    }
    /**
     *@return  retornar a data do filme
     */
    public LocalDate getDataLancamento() {
        return dataLancamento;
    }
     /**
     *@param dataLancamento  define a data de lancamento do filme
     */
    public void setDataLancamento(LocalDate dataLancamento) {
        this.dataLancamento = dataLancamento;
    }

  
    /**
     *@return  retornar a categoria do filme
     */
    public String getCategoria() {
        return categoria;
    }
     /**
     *@param categoria  define a categoria do filme
     */
    public void setCategoria(String categoria) {
        this.categoria = categoria;
    }
    
    
}
