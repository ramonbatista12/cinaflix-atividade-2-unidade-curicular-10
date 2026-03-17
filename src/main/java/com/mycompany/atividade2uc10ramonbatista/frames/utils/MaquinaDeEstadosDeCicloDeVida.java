/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.atividade2uc10ramonbatista.frames.utils;

/**
 *classe que representa 
 *a maquina de estado
 * ele e responsavel por permitir 
 * o gerenciador de frames checar o 
 * ultimo estado que foi chamado
 * e interagir com o painel 
 * e seus determinados eventos do ciclo de vida
 * @author ramon
 */
public class MaquinaDeEstadosDeCicloDeVida {
    Painel p;
    EstadosDeTela e;
    IFabricar fabrica;
    public MaquinaDeEstadosDeCicloDeVida(IFabricar f, EstadosDeTela e) {
        this.fabrica = f;
        this.e = e;
    }

    
    /**
     * chamada para criar o painel
     */
    
    public void criar() { 
        p=fabrica.fabricarPainel();
        p.criado();
        e=EstadosDeTela.Criar;
    }

    /**
     * chamda para avisar o painel
     * que ele foi criado e deve iniciar seus dados
     */
    public void start() {
        p.setVisible(true);
        p.start();
        e=EstadosDeTela.Iniciar;
    
    }

    /**
     * Chamado para avisar o painel
     * que ele nao esta mais visivel para que ele 
     * possa parar o que estiver fazendo
     */
    public void parar() {
       p.setVisible(false);
       p.parar();
       e=EstadosDeTela.Parar;

    }
    /**
     * Avisa que o painel vai ser destruido
     * para que ele possa liberar memoria
     */
    public void finalizar() {
        
        if(p!=null){
        System.err.println("ciclo de vida faze finalozar chamado na maquina de estaos para "+p.getClass().getSimpleName());
       
        p.finalizar();
        }
        e=EstadosDeTela.Finalizar;
        p=null;
    }
    /**
     *Avisa a maquina de estados
     *que ela vai ser destruida para que ela limpe
     *a referencia a fabrica 
     */
    public void clear(){
    fabrica=null;
    
    }
    
}
