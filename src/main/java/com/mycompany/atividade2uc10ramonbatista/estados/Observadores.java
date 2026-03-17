/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.atividade2uc10ramonbatista.estados;

import java.util.concurrent.CopyOnWriteArrayList;

/**
 *classe gerenciadora de observadores
 *ela e responsavel por gerenciar os observadoes armazenados
 *e propagar a notificacao da mudanca dos dados
 *ela posui toda a responsabilidade de gerencialos
 *e os liberar da memoria 
 * @param <T> tipo dos observadores
 * @author ramon
 */
public class Observadores<T> {
    private CopyOnWriteArrayList<Observador<T>> observadores = new CopyOnWriteArrayList<>();
    /**
     * regitra um observador que pose ser notificado
     * @param o observador que ira observar
     */
    public void registrar(Observador o){
     observadores.add(o);
    }
    /**
     * remove um observador e o notica para que ele libere memoria
     *  @param o observador que ira ser removido
     */
    public void desregistra(Observador o){
    observadores.remove(o);
    o.desregistrando();
    }
    /**
     * funcao usada para propagar a mudanca de valor do estadoa
     * ela percorre a lista de observadores e notifica cada um 
     * que seu valor foi mudado
     * @param  valor valor a ser propagado
     */
    public void avisar(T valor){
     observadores.forEach((ob)->ob.avisar(valor));
    }
    /**
     * funcao responsavel por liberar memoria
     * ela avisa cada observador que restar que vai ser 
     * liberado e limpa as listas e reeferencias 
     */
    public void clear(){
    observadores.forEach((o)->{
    o.desregistrando();
    });
    observadores.clear();
    observadores=null;
    }
}
