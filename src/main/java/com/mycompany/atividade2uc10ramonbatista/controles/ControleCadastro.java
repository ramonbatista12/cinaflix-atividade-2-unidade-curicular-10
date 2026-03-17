/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.atividade2uc10ramonbatista.controles;

import com.mycompany.atividade2uc10ramonbatista.bd.GerenciadorDeEntidades;
import com.mycompany.atividade2uc10ramonbatista.bd.Repositorio;
import com.mycompany.atividade2uc10ramonbatista.bd.dominio.Filme;
import com.mycompany.atividade2uc10ramonbatista.controles.auxiliares.AuxiliarValidacaoFilmes;
import com.mycompany.atividade2uc10ramonbatista.estados.Estado;
import com.mycompany.atividade2uc10ramonbatista.frames.contratos.ResultadosDeAcoes;
import com.mycompany.atividade2uc10ramonbatista.sicrono.Executores;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;

/**
 *Classe  responsavel por abstrair a logica de negocio
 *da ui para que a ui nao conheca a logica de negocio
 *e siga uma das boas praticas a ui conhece apenas coisas de ui
 *ela contem algumas das regras de negocio
 *e direciona  chamadas a camada de banco de dados 
 *que realizara as operacoes 
 * @author ramon
 */
public class ControleCadastro {
    private Repositorio repositorio;
    private Executores executores;
    private Estado<ResultadosDeAcoes<String>> lood=new Estado<>(new ResultadosDeAcoes.ResultadoVasio <>());
    public ControleCadastro(){
    repositorio=Repositorio.getInstancia();
    executores=Executores.getInstancia();
    }
    
    /**
     * salvar persiste os dados dos filmes no banco de dados
     * ela recebe como parametro 
     * @param f Filme  
     * @param calback o calback que sera usado
     * quando a operacao for comcluida com sucesso
     * 
     * 
     */
    public void salvar(Filme f,Runnable calback){
     executores.run(()->{
            lood.update(new ResultadosDeAcoes.Looding<>());
            var validador = new AuxiliarValidacaoFilmes();
            validador.validar(f);
            if(!validador.estaOk()){
                lood.update(new ResultadosDeAcoes.Erro<>(validador.getMensagem()));
                return;
            }
         repositorio.inserirFilme(f);
         lood.update(new ResultadosDeAcoes.Resultado<>("Valor foi adicionado com sucesso"));
         calback.run();
     }).exceptionally((ex)->{
                        lood.update(new ResultadosDeAcoes.Erro<>(ex.getCause().getLocalizedMessage()));
                    return null;
                    });
    }
    /**
     * atualizar persiste a atualiza dos dados de um filme
     * ela recebe o 
     * @param f Filme  que contem as atualizacoes
     * e um 
     * @param calback calback que vai ser chamado quando a operacao ocorer com
     * sucesso
     */
    public void atualizarFilme(Filme f,Runnable calback){
        executores.run(()->{
            lood.update(new ResultadosDeAcoes.Looding<>());
            var validador = new AuxiliarValidacaoFilmes();
            validador.validar(f);
            if(!validador.estaOk()){
                lood.update(new ResultadosDeAcoes.Erro<>(validador.getMensagem()));
                return;
            }
            repositorio.atualizar(f);
            lood.update(new ResultadosDeAcoes.Resultado<>("Valor foi atualizado com sucesso"));
            calback.run();
        }).exceptionally((ex)->{
                        lood.update(new ResultadosDeAcoes.Erro<>(ex.getCause().getLocalizedMessage()));
                    return null;
                    });
    }
    /**
     *retorna o estado observavel que representa o resultado das acoes 
     * feitas pela ui para que ela seja notificada
     * @return Estado observavel com o resultado das acoes
     */
    public Estado<ResultadosDeAcoes<String>> getEstadoCaregamento(){
    return lood;
    }
    
    /**
     * funcao que libera memoria
     * e limpa referencias apontadas pela classe
     */
    public void finalizar(){
    executores=null;
    repositorio=null;
    lood.clear();
    lood=null;
    }
}
