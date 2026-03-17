/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.atividade2uc10ramonbatista;

import com.formdev.flatlaf.FlatDarkLaf;
import com.mycompany.atividade2uc10ramonbatista.frames.FramePrincipal;
import java.util.concurrent.ForkJoinPool;
import javax.swing.UIManager;

/**
 *inicio da aplicacao
 * ela comtem o metodo main que e o inicio da plicao
 * ele agenda o evento na adt que inicia a aplicao java swin
 * ela tabem e responsavel por setar o lookandfel
 * lookandfel sao similares ao temas
 * ele controla a aparencia da plicao
 * o lookandfel usado vem do flatlaf
 * pois ele e gratuito e permite que eu mude acor
 * de fundo e a aparencia da aplicao sem que eu tente
 * criar as aparencias do zero
 * a aparencia dark foi escolhida para que a aplicacao se paressa
 * com a aplicacao da netFlix
 * @author ramon
 */
public class Atividade2Uc10RamonBatista {

    public static void main(String[] args) {
        try {
            UIManager.setLookAndFeel(new FlatDarkLaf());
        } catch (Exception e) {
            e.printStackTrace();
        }
        java.awt.EventQueue.invokeLater(()->{
        var frame =new FramePrincipal();
        frame.setLocationRelativeTo(null);
        frame.setVisible(true);
        
        });
        var comompoo=ForkJoinPool.commonPool();
        System.err.println("treads no forkjoinpoo "+comompoo.getParallelism()+" tamano total ou quantidades de treads que pode ter "+comompoo.getPoolSize());
                
    }
}
