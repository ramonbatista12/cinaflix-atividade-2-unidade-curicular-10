/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.atividade2uc10ramonbatista.frames.utils;

/**
 *representa o ciclo de vida de cada painel dentro do gerenciador 
 *de paineis cada painel que estara dentro de gerenciador de paineis deve implementar 
 *esse contrato para poder ser gerenciado internamente 
 * @author ramon
 */
public interface CicloDeVida {
    /**
    * chamado quando o componente e criado ele dis ao componente
    * ei eu criei voce e voce
    */
    public void criado();
    /*
    *chamado apos o componente ser criado o painel chamar setVisible(true)
    *ele diss ei painel eu voce esta visivel
    */
    public void start(); 
    /*
    *camado quando o gerenciador cham setVisible(false)
    *ele e responsavel por avisar o painel ei eu vou tirar voce 
    *da visualizacao
    */
    public void parar();
    /*
    *chamado quando o gerenciador vai destruir a referencia
    *ao painel
    *ele dis ei painel voce vai ser destruido
    *limpe tudo o que voce tem na memoria
    */
    public void finalizar();
}
