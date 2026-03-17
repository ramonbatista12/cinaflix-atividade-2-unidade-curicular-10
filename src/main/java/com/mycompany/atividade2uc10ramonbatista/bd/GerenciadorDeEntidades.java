/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.atividade2uc10ramonbatista.bd;

import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityManagerFactory;
import jakarta.persistence.Persistence;

/**
 *clase que cria os entitimanager
 *que permite que o jpa realiza as operacoes no banco de dados 
 * ele e singleton pois criar e recriar a fabrica e muito pesado
 * pois a criacao da fabrica emvouve uso de io
 * 
 * @author ramon
 */
public class GerenciadorDeEntidades {
    private static GerenciadorDeEntidades instancia;
    private EntityManagerFactory entityManagerFactory;

   
    
    private GerenciadorDeEntidades(){
        try {
            System.err.println("criando EntitimanagerFactore");
            entityManagerFactory =  Persistence.createEntityManagerFactory("atividade1");
            
            
        } catch (Exception e) {
            e.printStackTrace();
        }
    
    }
    /**
     *@return retorna a instancia atual do gerenciador
     */
    public static GerenciadorDeEntidades getInstancia(){
    if(instancia==null)instancia=new GerenciadorDeEntidades();
    return instancia;
    }
    
    /**
     *@return  cria um gerenciador de entidades 
     */
    public EntityManager getEntitiManager(){
    return entityManagerFactory.createEntityManager();
    }
    /**
     * permite que a camada de repositorio informe
     * que ela nao e mais nessesaria
     * entao a limpesa de dados acontece
     * obs:deve ser chamda quando o contexto geral
     * da aplicacao terminar e indicadao que seja chamada pela camada de repositorio
     * no metodo closing() ou closed() do windowlistener do frame principal
     * pois quando esse metodo for chamadao
     * todo esse comtexto sera perdido
     */
    
    public void finalizar(){
      entityManagerFactory.close();
      entityManagerFactory=null;
      instancia=null; 
    }
}
