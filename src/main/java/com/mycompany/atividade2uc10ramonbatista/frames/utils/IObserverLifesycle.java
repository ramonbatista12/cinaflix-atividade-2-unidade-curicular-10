/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.atividade2uc10ramonbatista.frames.utils;

/**
 * interface que representa o contrato
 * de de observacao do cilclo de vida 
 * ela e quem permite o observador ser notificado 
 * acada ciclo 
 * @author ramon
 */
public interface IObserverLifesycle {
    public void criado();
    public void iniciado();
    public void parado();
    public void finalizado();
}
