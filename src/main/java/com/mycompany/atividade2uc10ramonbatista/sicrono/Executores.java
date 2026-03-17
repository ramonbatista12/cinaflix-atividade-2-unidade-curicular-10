/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.atividade2uc10ramonbatista.sicrono;

import java.util.concurrent.CompletableFuture;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.function.Supplier;

/**
 *Representa o pool de threads que a aplicacao ira utilizar
 *ele e responsaver por gerenciar as operacoes em backgraund
 * @author ramon
 */
public class Executores {
    private static Executores instancia;
    private ExecutorService Io = Executors.newCachedThreadPool();
    /**
     *funcao respsosavel por submiter a operacao a outra thread e retorna 
     * @param <T> representa o tipo da completable future
     * @param s supplier ea funcao que sera realizada em outra thread
     *@return {@code CompletableFuture}uma promesa do tipo 
     */
    public<T> CompletableFuture<T> submit(Supplier<T> s){
    return CompletableFuture.supplyAsync(s,Io);
    }
    /**
     *funcao responsavel por submeter uma operacao sincrona 
     *sem retorno exemplo ()-> facaAlgo()
     * a funcao retorna um promessa do tipo void
     */
    public CompletableFuture<Void> run(Runnable r){
    return CompletableFuture.runAsync(r, Io);
    
    }
    public static Executores getInstancia() {
        if(instancia==null)instancia=new Executores();
        return instancia;
    }
    
    public void finalizar(){
    Io.shutdownNow();
    Io=null;
    }
}
