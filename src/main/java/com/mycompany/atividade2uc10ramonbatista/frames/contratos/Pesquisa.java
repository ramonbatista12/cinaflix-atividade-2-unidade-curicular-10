/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.atividade2uc10ramonbatista.frames.contratos;

/**
 *classes respsonsaveis por representar uma pesquisa
 * ela pemite que seja pasado um objeto entre as classes
 * e cada objeto representa um dos tipos disponiveis 
 * de pesquisa :
 * por nome,por data,por categoria
 * @author ramon
 */
public sealed interface Pesquisa {
    public record Nome(String nome)implements Pesquisa{}
    public record Data(String data)implements Pesquisa{}
    public record Categoria(String categoria)implements Pesquisa{} 
    /**
     * fabrica de pesquisa 
     * ela recebe uma String e monta um objeto
     * do tipo pesquisa que vai ser pasado
     * entre as classes
     */
    public static Pesquisa fabricar(String op,String p){
       return switch (op) {
           case "Nome"->new Nome(p);
           case  "Categoria"->new Categoria(p);
           case "Data"->new Data(p);
           default->throw new RuntimeException("opcao indisponivel");
        };
    }
    
    
}
