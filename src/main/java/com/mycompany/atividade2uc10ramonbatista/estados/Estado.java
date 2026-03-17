/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.atividade2uc10ramonbatista.estados;

import com.mycompany.atividade2uc10ramonbatista.frames.utils.IObserverLifesycle;
import com.mycompany.atividade2uc10ramonbatista.frames.utils.Painel;
import java.util.concurrent.atomic.AtomicReference;

/**
 *representa um estado observavel de tipo generico
 *ele pode armazenar qualquer estado que erde de objeto 
 * @param <T> representa o tipo do estado 
 * @author ramon
 */
public class Estado<T> {
    private AtomicReference<T> estado = new AtomicReference<>(null);
    private Observadores<T> observadores = new Observadores<>();
    public Estado(T valor){
    this.estado.set(valor);
    }
    /**
     * funcao respsonsavel por atualizar o estado atual 
     * e avisar os observadores
     * recebe um objeto 
     * @param valor T
     */
    public synchronized void update(T valor){
     estado.set(valor);
     observadores.avisar(valor);
    }
    
    /**
     *funcao responsavel por registrar observadores
     *ela recebe  
     * @param c uma interface comsumivel
     * @param p e um painel
     * os observadores observam inquanto ciclo de vida do painel nao for
     * finalizado()
     * quando o estagio final ocore os observadores sao liberados da memoria altomaticamente
     */
    public void observar(IComsumir c,Painel p){
        var observador = new Observador<>(c);
        observador.avisar(estado.get());
        observadores.registrar(observador);
       var cicloDeVidaObservador=new IObserverLifesycle() {
           
           @Override
           public void criado() {
               
           }

           @Override
           public void iniciado() {
               
           }

           @Override
           public void parado() {
               
           }

           @Override
           public void finalizado() {
               System.err.println("removendo observador do estado");
               observadores.desregistra(observador);
           }
       };
        p.registrarObservador(cicloDeVidaObservador);
    }
    /**
     *funcao que retorna o estado atual guardado pela classe
     * @return  retorna o valor atual do estado  
     */
    public T getvalor(){
    return estado.get();
    }
    /**
     * funcao usada quando o estado nao for mais nessesario
     * ele libera os observadores se ouverem
     * e limpa as referencias guardadas na classe
     */
    public void clear(){
     estado.set(null);
     estado=null;
     observadores.clear();
     observadores=null;
    }
}
