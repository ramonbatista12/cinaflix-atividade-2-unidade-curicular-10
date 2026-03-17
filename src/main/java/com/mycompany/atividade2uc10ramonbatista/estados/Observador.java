/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.atividade2uc10ramonbatista.estados;

/**
 *classe que representa um observador
 * ela e aclasse por meio do qual os avisos 
 * sao propagados
 * @param <T> representa o tipo do observador
 * @author ramon
 */
public class Observador<T> {
    private IComsumir comsumir;
    public Observador(IComsumir c){
     comsumir=c;
    }
    /**
     * funcao responsavel por notificar  a mudanca dos dados 
     * ela e a funcao que interage com comsumir
     * e agenda a notificacao na thread de despacho de eventos edt
     * @param valor  valor a ser propagado
     */
    public void avisar(T valor){
    java.awt.EventQueue.invokeLater(()->{
        try {
            comsumir.comsumir(valor);
        } catch (Exception e) {
            e.printStackTrace();
        }
    });
    }
    /**
     * funcao que libera memoria 
     * e limpa referencia armazenada na classe
     *  
     */
    public void desregistrando(){
     comsumir=null;
    }
}
