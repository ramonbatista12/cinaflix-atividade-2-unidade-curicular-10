/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.atividade2uc10ramonbatista.frames.utils;

import static com.mycompany.atividade2uc10ramonbatista.frames.utils.EstadosDeTela.Criar;
import static com.mycompany.atividade2uc10ramonbatista.frames.utils.EstadosDeTela.Finalizar;
import static com.mycompany.atividade2uc10ramonbatista.frames.utils.EstadosDeTela.Iniciar;
import static com.mycompany.atividade2uc10ramonbatista.frames.utils.EstadosDeTela.Parar;
import java.awt.event.WindowAdapter;
import java.awt.event.WindowEvent;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Stack;
import javax.swing.JFrame;
import javax.swing.JPanel;

/**
 *Classe respsnsavel por gerenciar os paineis
 *que apareceram no centro da tela  
 * a variavel painel aponta para o jpainel gerenciado
 * @author ramon
 */
public class GerenciadorDePaineis {
    private Stack<String> pilha = new Stack();
    private JPanel painel =null;
    private HashMap<String,MaquinaDeEstadosDeCicloDeVida> mapDePaineis=new HashMap<>();
    private MaquinaDeEstadosDeCicloDeVida maquinaAtual = null;
    public GerenciadorDePaineis(JPanel p){
     painel=p;
    
    }
    /**
     * adiciona um painel que pode aparecer no centro da tela
     */
    public void colocarPainel(IFabricar f,String rota){
     
      var maquina= new   MaquinaDeEstadosDeCicloDeVida(f,EstadosDeTela.Iniciar);
      mapDePaineis.put(rota, maquina);
      
     
    }
    /**
     * remove um determinado painel por sua rota
     */
    public void removerPainel(String rota){
     var painel = mapDePaineis.get(rota);
        switch (painel.e) {
            case Iniciar->{
             painel.clear();
            
            }
            case Criar ->{
            painel.parar();
            painel.finalizar();
            painel.clear();
            }
            case Parar->{
            painel.finalizar();
            painel.clear();
            }
            case Finalizar->{
             painel.clear();
            }    
            }
        mapDePaineis.remove(rota);
        
        
    }
    /**
     *Chamada para limpar dados
     *ela percore cada maquinadeEstados
     *e pede para que ela finaliza cada painel
     *e pede para que ele lipe suas referencias
     *ela tabem e responsavel por limpar
     *as referencias apontadas pela classe 
     */
    public void finalizar(){
    
     try{
     pilha.clear();
     mapDePaineis.forEach((c,p)->{p.finalizar();
                                  p.clear(); });
     mapDePaineis.clear();
     pilha=null;
     mapDePaineis=null;
     maquinaAtual=null;
     }catch(Exception e){
         e.printStackTrace();
     }
    
    }
    
    /**
     *Coloca o painel desejado
     *@param rota repesenta a string que aponta para o painel
     */
    public void navegar(String rota){
        var maquinaAtual=mapDePaineis.get(rota);
        if(this.maquinaAtual!=null){ 
        this.maquinaAtual.parar();
        this.maquinaAtual.finalizar();}
        switch (maquinaAtual.e) {
           case Finalizar->{
             maquinaAtual.criar();
             maquinaAtual.start();
           }
            case Iniciar->{
             maquinaAtual.criar();
             maquinaAtual.start();
            }
            case Parar->{
             maquinaAtual.finalizar();
             maquinaAtual.criar();
             maquinaAtual.start();
            }
            case Criar->{
             maquinaAtual.parar();
             maquinaAtual.finalizar();
             maquinaAtual.criar();
             maquinaAtual.start();
            }
           
        }
       this.painel.add(maquinaAtual.p);
       this.painel.revalidate();
       this.painel.repaint();
       this.painel.doLayout();
       this.maquinaAtual=maquinaAtual;
    }
    
    /**
     *Coloca o painel desejado referenciado pela sua rota
     * e permite pasar um objeto como argumento
     * @param rota  nome do painel que sera iniciado
     * @param o objeto que sera pasado
     */
        public void navegarComArgumentos(String rota,Object o){
        var maquinaAtual=mapDePaineis.get(rota);
        if(this.maquinaAtual!=null){ 
        this.maquinaAtual.parar();
        this.maquinaAtual.finalizar();}
        switch (maquinaAtual.e) {
           case Finalizar->{
             maquinaAtual.criar();
             maquinaAtual.start();
           }
            case Iniciar->{
             maquinaAtual.criar();
             maquinaAtual.start();
            }
            case Parar->{
             maquinaAtual.finalizar();
             maquinaAtual.criar();
             maquinaAtual.start();
            }
            case Criar->{
             maquinaAtual.parar();
             maquinaAtual.finalizar();
             maquinaAtual.criar();
             maquinaAtual.start();
            }
           
        }
       this.painel.add(maquinaAtual.p);
       this.painel.revalidate();
       this.painel.repaint();
       this.painel.doLayout();
       this.maquinaAtual=maquinaAtual;
       maquinaAtual.p.argumentos(o);
    }
    public void voutar(){}
    
}
