/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.atividade2uc10ramonbatista.bd.dominio;

/**
 *a classe Filme e criada para que seja transmitida no lugar de entidadeFilmes
 * para que somente a camada de dados saiba como e salvo ,modificado e como os 
 * dados sao listados
 * e isso impede que outras camadas recebam informacoes de mais sobre a entidadeFilmes
 * @author ramon
 * @param id representa o id do filme
 * @param nome representa o nome do filme
 * @param data representa a data no formato string dd/MM/yyyy
 * @param categoria representa acategoria do filme
 */
public record Filme(Long id,String nome,String data,String categoria) {
    
}
