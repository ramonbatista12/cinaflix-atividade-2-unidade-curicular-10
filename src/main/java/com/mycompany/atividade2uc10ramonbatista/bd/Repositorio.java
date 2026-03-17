/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.atividade2uc10ramonbatista.bd;

import com.mycompany.atividade2uc10ramonbatista.bd.daos.DaoEntidadeFilme;
import com.mycompany.atividade2uc10ramonbatista.bd.dominio.Filme;
import com.mycompany.atividade2uc10ramonbatista.bd.entidades.EntidadeFilmes;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;

/**
 *classe responsavel por abstrair a compexidade
 *da camada de dados das outras camadas
 *ele nao transmite entides e nem as recebe
 *ele filtra os dados e os transforma nos dados 
 *nessesesarios para cada acao 
 *ela e uma classe singleton pois 
 *nao e bom que setenha mais de uma instancia
 *do repositorio na aplicao pois muitos dos dados
 *usados pelas camados do baco de dados sao pesados 
 *e ficar os recriando e ruim 
 * @author ramon
 */
public class Repositorio {
    private static  Repositorio r ;
    private DaoEntidadeFilme daoFilmes;
    private GerenciadorDeEntidades g;
    private Repositorio(){
     g =GerenciadorDeEntidades.getInstancia();   
    daoFilmes=new DaoEntidadeFilme(g);
    }
    
    /**
     * retorna a instacia atual do repositorio
     * se nao esistir ele a cria e permite que 
     * outras areas da aplicacao referenciem a unica instancia do repositorio
     * @return instancia atual do repositorio
     * 
     */
    public Repositorio getInstacia(){
    if(r==null)r=new Repositorio();
    return r;
    }
    
    /**
     *salva um filme 
     *recebe um 
     *@param f  Filme a ser inserido 
     */
    public void inserirFilme(Filme f){
        var entidadeFIlme = new EntidadeFilmes();
        entidadeFIlme.setId(null);
        entidadeFIlme.setNome(f.nome());
        entidadeFIlme.setCategoria(f.categoria());
        entidadeFIlme.setDataLancamento(LocalDate.parse(f.data(), DateTimeFormatter.ofPattern("dd/MM/yyyy")));
     daoFilmes.salvar(entidadeFIlme);
    }
    
    /**
     * atualiza um filme
     * recebe um 
     * @param f filme a ser atualizado
      */
    public void atualizar(Filme f){
        var entidadeFIlme = new EntidadeFilmes();
        entidadeFIlme.setId(f.id());
        entidadeFIlme.setNome(f.nome());
        entidadeFIlme.setCategoria(f.categoria());
        entidadeFIlme.setDataLancamento(LocalDate.parse(f.data(), DateTimeFormatter.ofPattern("dd/MM/yyyy")));
     daoFilmes.update(entidadeFIlme);
    }
    /**
     * apaga um filme
     * recebe um
     * @param f filme a ser apagado
     */    
    public void apagarFilme(Filme f){
     var entidade =new EntidadeFilmes();
     entidade.setId(f.id());
     entidade.setNome(f.nome());
     entidade.setCategoria(f.categoria());
     entidade.setDataLancamento(LocalDate.parse(f.data(),DateTimeFormatter.ofPattern("dd/MM/yyyy")));
     daoFilmes.excluir(entidade);
    }
    public static Repositorio getInstancia(){
    if(r==null)r= new Repositorio();
    return r;
    }
    /**
     * retorna todos os filmes salvos no banco de dados
     * @return  um ArrayLis de fileme
     */
    public ArrayList<Filme> listar(){
      var lisita= daoFilmes.listar();
      var listaResultado= lisita.stream().map((f)->new Filme(f.getId(),f.getNome(),f.getDataLancamento().format(DateTimeFormatter.ofPattern("dd/MM/yyyy")),f.getCategoria()))
                                         .collect(()->new ArrayList<Filme>(),(l,f)->l.add(f),(l1,l2)->l1.addAll(l2));
    return listaResultado;
    }
    /**
     * retorna tosdos os filmes 
     * com um determinado nome
     * @return  um ArrayLis de filme
     */    
    public ArrayList<Filme> pesquisarNome(String nome){
    return daoFilmes.nome(nome).stream()
                                 .map((ef)->new Filme(ef.getId(),ef.getNome(),ef.getDataLancamento().format(DateTimeFormatter.ofPattern("dd/MM/yyyy")),ef.getCategoria()))
                                 .collect(()->new ArrayList<Filme>(),(l,f)->l.add(f),(l1,l2)->l1.addAll(l2));
    }
    
    /**
     * retorna todos os filmes para uma determinada data
     * @return  um ArrayLis de filme
     */
    public ArrayList<Filme> pesquisarData(String data){
    LocalDate l =LocalDate.parse(data, DateTimeFormatter.ofPattern("dd/MM/yyyy"));;
       
     var lista =daoFilmes.data(l).stream()
                                    .map((ef)->new Filme(ef.getId(),ef.getNome(),ef.getDataLancamento().format(DateTimeFormatter.ofPattern("dd/MM/yyyy")),ef.getCategoria()))
                                    .collect(()->new ArrayList<Filme>(),(list,f)->list.add(f),(list1,list2)->list1.addAll(list2));
     return lista;
     
    }
    /**
     * retorna todos os fimes para uma determinada categoria
     * @return  um ArrayLis de filme
     */    
    public ArrayList<Filme> pesquisarCategoria(String c){
    var lista=daoFilmes.categoria(c).stream()
                                               .map((ef)->new Filme(ef.getId(),ef.getNome(),ef.getDataLancamento().format(DateTimeFormatter.ofPattern("dd/MM/yyyy")),ef.getCategoria()))
                                               .collect(()-> new ArrayList<Filme>(),(l,f)->l.add(f),(l1,l2)->l1.addAll(l2));;
    return lista;
    }
    
    /**
     * permite que a aplicacao
     * libere os dados do bancoa de dados
     * e indicado usala quando o frame principal 
     * for finalizado para que nao ocora vasamentos de memoria
     * ela deve ser usada nos eventos fechamento do JFrame principal
     * pois quado limpa todo o contexto sera perdido
     */
    public void finalizar(){
    daoFilmes.finalizar();
    g.finalizar();
    g=null;
    daoFilmes=null;
    }
}
