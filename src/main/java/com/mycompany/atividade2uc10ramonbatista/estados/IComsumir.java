/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.atividade2uc10ramonbatista.estados;

/**
 *contrato de observacao usado para notificar observadores
 * registrados para um determinado estado
 * @param <T> representa o tipo do ICOmsumir
 * @author ramon
 */
public interface IComsumir<T> {
    /**
     * @param <T> representa o tipo do valor a ser comsumido
     * @param valor eo valor que sera propagado
     * 
     */
    public <T> void comsumir(T valor);
}
