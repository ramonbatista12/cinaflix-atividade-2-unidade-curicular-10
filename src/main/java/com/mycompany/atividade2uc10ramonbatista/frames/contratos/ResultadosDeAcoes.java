/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.atividade2uc10ramonbatista.frames.contratos;

/**
 *representa os estados de uma acao feita pela 
 *ui
 *que pode represnetar
 *Erro ->que a acao falhou e carega a mensagem que sera transmitida a ui
 *Resultado-> que a acao ocoreu com sucesso e carrega o resultado dessa acao
 *Looding-> que a acao esta ocorendo
 *ResultadoVasio  -> reresenta que a acao ocoreu comsucesso mas que nao e nessesario a pasagem de valor 
 *@param <T> representa o tipo da acao 
 * @author ramon
 */
public sealed  interface ResultadosDeAcoes<T> {
    /**
     *Classe que representa um erro e guarda
     * @param  mensagem que pode ser transmitida
     */
    public record Erro<T>(String mensagem)implements ResultadosDeAcoes{}
    /**
     *Classe que representa um resultado que ocoreu com sucesso 
     *e que pode ser transmitido 
     *ela recebe :
     *@param resultado generico do mesmo tipo da acao 
     */
    public record Resultado<T>(T resultado) implements ResultadosDeAcoes{}
    /**
     *Classe que representa um resultado que ocoreu com sucesso
     *mas nao presisa ser transmitido 
     */
    public record ResultadoVasio<T>() implements ResultadosDeAcoes{}
    /**
     * Representa um resultadoa de caregamento 
     * ela diss que algo esta acontecendo
     */
    public record Looding<T>()implements ResultadosDeAcoes{}
}
