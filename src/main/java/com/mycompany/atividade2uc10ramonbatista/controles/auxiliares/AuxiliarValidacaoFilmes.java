/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.atividade2uc10ramonbatista.controles.auxiliares;

import com.mycompany.atividade2uc10ramonbatista.bd.dominio.Filme;
import com.mycompany.atividade2uc10ramonbatista.frames.contratos.ResultadosDeAcoes;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;

/**
 * classe responsavel por validar um filme
 * foi a melhor forma achada para facilitar
 * a validacao dos dados
 * ela representa ua validacao de um filme
 * @author ramon
 */
public class AuxiliarValidacaoFilmes {
    private boolean  ok=true;
    private String mensagem ="";
    
    /**
     * realiza a validacao de um filma
     * @param f  
     */
    public void validar(Filme f){
                try {
                Thread.sleep(1000);
            } catch (Exception e) {
            }
            if(f.nome().isBlank()){
            mensagem="o nome do filme esta vasio";
            ok=false;
             return;
            }
            if(f.categoria().isBlank()){
            mensagem="a categoria nao pode ser vasia";
            ok=false;
            return;
            }
            if(!f.data().matches("\\d{2}/\\d{2}/\\d{4}")){
             mensagem="data no formato invalido";
             ok=false;
             return;
            }
            try{
               LocalDate.parse(f.data(),DateTimeFormatter.ofPattern("dd/MM/yyyy"));
            }catch(Exception ex){
            mensagem="data informada e invalida";
            ok=false;
            return;
            }
    }
    /**
     * permite que seja checado
     * a validacao realizadada
     * pela classe 
     * ela responde a pergunta
     * o objeto tem todos os dados validados
     * @return boolean
     */
    public boolean estaOk(){
    return ok;
    }
    /**
     * retorna a mensagem caso o objeto seja invalido 
     * cada mensagem ja e feita para retornar um valor 
     * amigavel para a notificacao da ui
     * @return String mensagem
     */
    public String getMensagem(){
    return mensagem;
    }
    
}
