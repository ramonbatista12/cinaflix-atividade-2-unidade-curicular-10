/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.atividade2uc10ramonbatista.controles;

import com.mycompany.atividade2uc10ramonbatista.bd.Repositorio;
import com.mycompany.atividade2uc10ramonbatista.bd.dominio.Filme;
import com.mycompany.atividade2uc10ramonbatista.estados.Estado;
import com.mycompany.atividade2uc10ramonbatista.frames.contratos.Pesquisa;
import com.mycompany.atividade2uc10ramonbatista.frames.contratos.ResultadosDeAcoes;
import com.mycompany.atividade2uc10ramonbatista.sicrono.Executores;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.concurrent.CompletableFuture;

/**
 *classe responsavel por separar a regra de negocio
 *da ui ele e responsavel por conter a regra de negocio
 *e fazer chamadas a camada do banco de dados
 *para que a ui conheca apenas coisas de ui  
 * @author ramon
 */
public class ControleLista {
    private Repositorio r;
    private Executores ex;
    private Estado<ArrayList<Filme>> listaDeFilme= new Estado<>(new ArrayList<>());
    private Estado<ResultadosDeAcoes<Void>> loodAcoes = new Estado<>(new ResultadosDeAcoes.ResultadoVasio ());
    private Estado<Pesquisa> pesquisa= new Estado<>(new Pesquisa.Nome(""));
    /**
     * metodo comstrutor 
     * @param  r repositorio
     * @param ex executores classe que permite fazer as tarefas de forma asyncrona
     */
    public ControleLista(Repositorio r, Executores ex){
     this.r=r;
     this.ex=ex;
    }
    /**
     * funcao que lista todos os dados no bancos de daos 
     * ela atualiza o estado com uma lista de filme 
     * @return CompletableFuture com a lista de filmes
     */
    public CompletableFuture<ArrayList<Filme>> listar(){
     return ex.submit(()->{
         try {
             Thread.sleep(1000);
         } catch (Exception e) {
         }
        return  r.listar();
     });
    }
    /**
     * funcao que exclui um determinado filme
     * ela recebe 
     * @param f um fime e faz a chamada de exclusao 
     * na camada de banco de dados
     */
    public void excluir(Filme f){
     loodAcoes.update(new ResultadosDeAcoes.Looding<>());
     ex.run(()->{
         try {
            Thread.sleep(1000); 
         } catch (Exception e) {
         }
         
         r.apagarFilme(f);
         loodAcoes.update(new ResultadosDeAcoes.ResultadoVasio<>());
         atualizarLista();
     }).exceptionally((ex)->{
         loodAcoes.update(new ResultadosDeAcoes.Erro<>(ex.getCause().getLocalizedMessage()));
      return null;
     });
    }
    /**
     * retorna o estado observavel da lista de filmes
     * @return Estado observavel  com alista de filmes
     */
    public Estado<ArrayList<Filme>> getLista(){
     return listaDeFilme;
    }
    /**
     * retorna o estado observavel de acoes 
     * realizadas
     * pormeio desse estado a ui e notificada a
     * cada acao
     *  @return Estado observavel com o resultado das acoes
     */
    public Estado<ResultadosDeAcoes<Void>> loodAcoes(){
    return loodAcoes;
    }
    /**
     * funcao que carega a lista iniciao
     * ela realiza a comsulta que lista todos os 
     * dados
     */
    public void caregarListaInicial() {
        loodAcoes.update(new ResultadosDeAcoes.Looding<>());
       listar().exceptionally((e)->{
           try {
               Thread.sleep(1000);
           } catch (Exception ex) {
               
           }
        loodAcoes.update(new ResultadosDeAcoes.Erro<>(e.getMessage().toString()));
        return  new ArrayList<>();
       }).thenAccept((l)->{
         loodAcoes.update(new ResultadosDeAcoes.ResultadoVasio<>());
         listaDeFilme.update(l);
        try {
               Thread.sleep(1000);
           } catch (Exception ex) {
               
           }
       });
    }
    /**
     * Atualiza a lista com a ultima
     * pesquisa realizada por default
     * ela comesa com a pesquisa nome e sua estring esta vasia
     * 
     */
    public void atualizarLista(){
        pesquisar(pesquisa.getvalor());
    }    
    /**
     * funcao que realiza a pesquisa no banco de dados
     * ela recebe um
     * @param p objeto do tipo Pesquisa que pode representar 
     * pesquise por nome 
     * pesquise por data
     * pesquise por categoria
     * ela filtra o objeto e carega
     * o conjunto de danos pedido
     */
     public void pesquisar(Pesquisa p){
     loodAcoes.update(new ResultadosDeAcoes.Looding<>() );
     ex.submit(()->{
         pesquisa.update(p);
         try {
             Thread.sleep(1000);
         } catch (Exception e) {
         }
        
        if( p instanceof Pesquisa.Data d ){
        if(d.data().isBlank()){return r.listar();}
        if(!d.data().matches("\\d{2}/\\d{2}/\\d{4}")){
          throw new RuntimeException("data no formato invalido");
         
        }
        try{
            LocalDate.parse(d.data(),DateTimeFormatter.ofPattern("dd/MM/yyyy"));
        }catch(Exception e){
        throw new RuntimeException("A data que voce quer procurar nao e valida");
        }
        }
        
      
       if(p instanceof Pesquisa.Nome n) return r.pesquisarNome(n.nome());
       if( p instanceof Pesquisa.Data d){
             System.err.println("data digitada "+d.data());
            return r.pesquisarData(d.data());
       }
       if(p instanceof Pesquisa.Categoria c) return r.pesquisarCategoria(c.categoria());
        
       return null;
     
     }).exceptionally((exc)->{
         loodAcoes.update(new ResultadosDeAcoes.Erro<>(exc.getCause().getLocalizedMessage()));
       return new ArrayList<Filme>();
      })
       .thenAccept((l)->{
      loodAcoes.update(new ResultadosDeAcoes.ResultadoVasio<>());
      listaDeFilme.update(l);
     });
    }
    /**
     * realiza a limpeza dos dados
     * referenciados pela classe
     * para liberar memoria
     */
    public void clear(){
     listaDeFilme.clear();
     loodAcoes.clear();
     pesquisa.clear();
     listaDeFilme=null;
     loodAcoes=null;
     pesquisa=null;
     r=null;
     ex=null;
    }

     
}
