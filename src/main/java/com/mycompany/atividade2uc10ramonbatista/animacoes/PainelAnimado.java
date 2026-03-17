/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.atividade2uc10ramonbatista.animacoes;


import java.awt.Color;
import java.awt.Graphics;
import java.awt.Graphics2D;
import java.awt.RenderingHints;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.event.HierarchyEvent;
import java.awt.event.HierarchyListener;
import javax.swing.JPanel;
import javax.swing.Timer;

/**
 *classe respsonsavel por pasar o fedback visual
 *para o usuario
 *para que ele veja que a plicacao esta trabalhando  
 *@author ramon
 */
public class PainelAnimado extends JPanel{
  private Color cor;
  private Estados estado;
  private Timer timer;
  private int sizeCirculos =20;
 /**
  * comstrutor da animacao
  * recebe a 
  *@param cor cor desejada de cada bolinha todas as bolinhas tem a mesma  cor
  */
  public PainelAnimado(Color cor){
   this.cor=cor;
   this.estado=Estados.iniciado;
   
   
   
   
      
      
  }

    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);
        Graphics2D grafic2d = (Graphics2D) g.create();
        grafic2d.setColor(cor);
        grafic2d.setRenderingHint(RenderingHints.KEY_ANTIALIASING,RenderingHints.VALUE_ANTIALIAS_ON);
        
        switch (estado) {
            case iniciado ->{
             grafic2d.fillOval(40,(getHeight()/2)-10,sizeCirculos,sizeCirculos);
             grafic2d.fillOval(80,getHeight()/2,sizeCirculos,sizeCirculos);
             grafic2d.fillOval(120,getHeight()/2,sizeCirculos,sizeCirculos);
            }
            case meio->{
             grafic2d.fillOval(40,getHeight()/2,sizeCirculos,sizeCirculos);
             grafic2d.fillOval(80,(getHeight()/2)-10,sizeCirculos,sizeCirculos);
             grafic2d.fillOval(120,getHeight()/2,sizeCirculos,sizeCirculos);
            }
            case fim->{
             grafic2d.fillOval(40,getHeight()/2,sizeCirculos,sizeCirculos);
             grafic2d.fillOval(80,getHeight()/2,sizeCirculos,sizeCirculos);
             grafic2d.fillOval(120,(getHeight()/2)-10,sizeCirculos,sizeCirculos);
            
            }
            case reiniciando->{
             grafic2d.fillOval(40,(getHeight()/2),sizeCirculos,sizeCirculos);
             grafic2d.fillOval(80,getHeight()/2,sizeCirculos,sizeCirculos);
             grafic2d.fillOval(120,getHeight()/2,sizeCirculos,sizeCirculos);
            }
                
             
               
        }
        
    }
    /**
     * foi sobre escrita para gerenciar 
     * o start e o stop do timer 
     * que gerencia o desenho da animacao
     * funciona da mesma forma que a original
     * pasando 
     *@param aFlag true para se visivel e false para se invisivel
     */
    @Override
    public void setVisible(boolean aFlag) {
        System.err.println("setVisibel foi chamdao na minha aplicacao "+aFlag);
    if(aFlag){
    this.timer= new Timer(100,new ActionListener() {
       @Override
       public void actionPerformed(ActionEvent e) {
           switch (estado) {
               case iniciado ->{
               estado=Estados.meio;
               repaint();
               }
               case meio->{
               estado=Estados.fim;
               repaint();}
               case fim->{
               estado=Estados.reiniciando;
               repaint();
               }
               case reiniciando->{
                estado=Estados.iniciado;
               repaint();
               }
                   
                   
           }
       }
   });
    timer.setDelay(250);
    timer.start();
    
    }
    else{
    if(timer!=null)    
    timer.stop();
    timer=null;
    estado=estado.reiniciando;
    }
    super.setVisible(aFlag);     
    }
    /**
     * avisa a classe para que 
     * os dados sejam limpos e
     * a memoria seja liberada
     */
    public void finalizar(){
     if(timer!=null){
        timer.stop();
        timer=null;
     }
    
    }
    /**
     * permite que seja comfigurado 
     * @param tamanho em pixels de cada bolinha
     */
    public void setSizeCirculo(int tamanho){
    sizeCirculos=tamanho;
    }
  
}
