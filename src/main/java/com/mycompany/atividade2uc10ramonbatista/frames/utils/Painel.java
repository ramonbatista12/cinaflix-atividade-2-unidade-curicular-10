/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.atividade2uc10ramonbatista.frames.utils;

import java.util.ArrayList;
import javax.swing.JPanel;

/**
 *representa um painel gerenciavel
 * @author ramon
 */
public abstract class Painel extends JPanel implements CicloDeVida{
    /**
     * lista de observadores interesados em saber o esgio do painel
     */
    private ArrayList<IObserverLifesycle> observadores = new ArrayList<>();
    /**
    *esse metodo sera chamado quando navegarComargumentos 
    * for chamado em gerenciador de argumentos ele recebe um Objeto que permite
    * pasar valores para clases se nessesario
    */
    public  void argumentos(Object o){}
   
    public void criado(){
     observadores.forEach((o)->o.criado());
    }
    public void start(){
    observadores.forEach((o)->o.iniciado());
    }
    public void parar(){
    observadores.forEach((o)->o.parado());
    }
    /**
     * realiza a limpesa das referencias quardadas pela superclasse
     */
    public void finalizar(){
        System.err.println("removendo observadores ");
     observadores.forEach((o)->o.finalizado());
     observadores.clear();
     observadores=null;
    }
    
    /**
     * registra um observador
     */
    public void registrarObservador(IObserverLifesycle ob){
     observadores.add(ob);
    }
    /*
     *remove um observador
     */   
public void desregistra(IObserverLifesycle ob){
    observadores.remove(ob);
    }
}
