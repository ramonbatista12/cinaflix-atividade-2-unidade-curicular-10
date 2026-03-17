/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.atividade2uc10ramonbatista.bd.daos;

import com.mycompany.atividade2uc10ramonbatista.bd.GerenciadorDeEntidades;
import com.mycompany.atividade2uc10ramonbatista.bd.entidades.EntidadeFilmes;
import jakarta.persistence.criteria.CriteriaQuery;
import jakarta.persistence.criteria.Root;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

/**
 *Classe de acesso aos dados da entidadeFilmes 
 * ela atua como intermidiadora entre a aplicacao e o bancoa de dados
 * pasando comandos sql e realiza as sequites operacoes
 * select update delet create 
 * @author ramon
 */
public class DaoEntidadeFilme {
   private GerenciadorDeEntidades g;
   public DaoEntidadeFilme(GerenciadorDeEntidades g){
    this.g=g;
   }
   /**
    *funcao salva os dados no bancao de dados 
    *recebe
    *@param f entidadefilmes
    */
   public void salvar(EntidadeFilmes f){
       var entitimanager =g.getEntitiManager();
       try {
           entitimanager.getTransaction().begin();
           entitimanager.persist(f);
           entitimanager.getTransaction().commit();
           
       } catch (Exception e) {
           e.printStackTrace();
           entitimanager.getTransaction().rollback();
           throw new RuntimeException("Erro ao salvar regitro de filme "+f.getNome());
           
           
       }finally{
           entitimanager.clear();
           entitimanager.close();
       }
   }
   /**
    *funacao que realiza a modificacao dos dados
    * recebe 
    *@param f entidadefilmes
    */
   public void update(EntidadeFilmes f){
       
  var entitimanager =g.getEntitiManager();
       try {
           System.err.println("atualizando filme "+f.getNome());
           entitimanager.getTransaction().begin();
           entitimanager.merge(f);
           entitimanager.getTransaction().commit();
           
       } catch (Exception e) {
           e.printStackTrace();
           entitimanager.getTransaction().rollback();
           throw new RuntimeException("Erro ao atualizar filme "+f.getNome());
           
       }finally{
           entitimanager.clear();
           entitimanager.close();
       }
   }
   /**
    *funcao que apaga dados no banco de dados
    *recebe 
    *@param f entidadefilmes 
    */
   public void excluir(EntidadeFilmes f){
   var entitimanager =g.getEntitiManager();
       try {
          entitimanager.getTransaction().begin();
          var lista =entitimanager.merge(f);
          entitimanager.remove(lista);
          entitimanager.getTransaction().commit();
       } catch (Exception e) {
           e.printStackTrace();
           entitimanager.getTransaction().rollback();
           throw new RuntimeException("Erro ao excluir filme "+f.getNome());
       }finally{
       entitimanager.clear();
       entitimanager.close();
       }
   
   }
   /**
    *seleciona todos os filmes
    *@return uma List do tipo EntidadeFilmes 
    */
   public List<EntidadeFilmes> listar(){
          var entitimanager =g.getEntitiManager();
       try {
         var criteria = entitimanager.getCriteriaBuilder();
         CriteriaQuery<EntidadeFilmes> query = criteria.createQuery(EntidadeFilmes.class);
         Root<EntidadeFilmes> root =query.from(EntidadeFilmes.class);
         query.select(root);
         var resultado= entitimanager.createQuery(query);
         return (List<EntidadeFilmes>) resultado.getResultList();
           
       } catch (Exception e) {
           e.printStackTrace();
           
           return new ArrayList<>();
           
       }finally{
           entitimanager.clear();
           entitimanager.close();
       }
   }
   /**
    *celeciona os filmes com base em sua categoria
    *@return uma lista do tipo EntidadeFilemes
    */
   public List<EntidadeFilmes> categoria(String categoria){
      var entitimanager = g.getEntitiManager();
       try {
           var criteria =entitimanager.getCriteriaBuilder();
           var query= criteria.createQuery(EntidadeFilmes.class);
           var root=query.from(EntidadeFilmes.class);
           var like =criteria.like(root.get("categoria"),"%"+categoria+"%");
           query.select(root).where(like);
           var resultado = entitimanager.createQuery(query);
           return resultado.getResultList();
       } catch (Exception e) {
           e.printStackTrace();
           return new ArrayList<>();
       }finally{
        entitimanager.clear();
        entitimanager.close();
       }
       
       
   }
   /**
    *celeciona os filmes com base em sua data
    *@return retorna uma lista do tipo EntidadeFilmes
    */
   public List<EntidadeFilmes> data(LocalDate d){
   var entitimanager =g.getEntitiManager();
       try {
           var criteria = entitimanager.getCriteriaBuilder();
           var query=criteria.createQuery(EntidadeFilmes.class);
           var root =query.from(EntidadeFilmes.class);
           var condicao=criteria.equal(root.get("dataLancamento"),d );
           query.select(root).where(condicao);
           var resultado =entitimanager.createQuery(query);
           return resultado.getResultList();
       } catch (Exception e) {
           e.printStackTrace();
           return new ArrayList<>();
       }
       finally{
       entitimanager.clear();
       entitimanager.close();
       }
   }
   /**
    *celeciona os filmes com base em seu nome
    *@return retorna uma lista do tipo EntidadeFilmes
    */ 
   public List<EntidadeFilmes> nome(String n){
   var entitimanager =g.getEntitiManager();
   try{
       var criteria=entitimanager.getCriteriaBuilder();
       var query=criteria.createQuery(EntidadeFilmes.class);
       var root =query.from(EntidadeFilmes.class);
       var condicao=criteria.like(root.get("nome"),"%"+n+"%");
       query.select(root).where(condicao);
       var resultado =entitimanager.createQuery(query);
       return resultado.getResultList();
   }catch(Exception e){
   e.printStackTrace();
   return new ArrayList<>();
   }finally{
   entitimanager.clear();
   entitimanager.close();
   }
   
   }
   public void finalizar(){
   g=null;
   }
}
