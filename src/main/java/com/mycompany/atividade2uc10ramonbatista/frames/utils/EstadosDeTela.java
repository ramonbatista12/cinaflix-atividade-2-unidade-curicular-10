/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.atividade2uc10ramonbatista.frames.utils;

/**
 *Representa cada estado de cada painel
 *cada estado representa o metodo que foi chamdao
 *asim o gerenciador de paineis pode saber onde 
 *no ciclo de vida cada painel esta 
 * @author ramon
 */
public enum EstadosDeTela {
    /**
     * Indica que o metodo criado() foi chamado
     */
    Criar,
    /**
     * Indica que o metodo start() foi chamado
     */
    Iniciar,
    /**
     * Indica que o metodo parar() foi chamado
     */
    Parar,
    /**
     * Indica que o metodo finalizar() foi chamado
     */  
    Finalizar
}
