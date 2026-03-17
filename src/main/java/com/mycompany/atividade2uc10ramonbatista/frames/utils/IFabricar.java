/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.atividade2uc10ramonbatista.frames.utils;

/**
 * usada para criar Paineis sobdemanda 
 * o gerenciador de paineis nao sabe como criar paineis 
 * por isso isso e nessesesaria 
 * entao a maquina de estados pode na acao de criar  instanciar 
 * o painel coreto
 * e dar seguimento no ciclodevida
 * 
 * @author ramon
 */
public interface IFabricar {
    /**
     *Metodo de fabricacao de paineis
     *@return retorna o painel que vai ser criado 
     */
    public Painel fabricarPainel();
}
