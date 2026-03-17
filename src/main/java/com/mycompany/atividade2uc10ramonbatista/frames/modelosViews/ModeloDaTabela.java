/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.atividade2uc10ramonbatista.frames.modelosViews;

import com.mycompany.atividade2uc10ramonbatista.bd.dominio.Filme;
import java.util.ArrayList;
import javax.swing.table.AbstractTableModel;

/**
 *representa o modelo da tabela
 * foi amelhor forma achada
 * para que seja pasada diretamente um lista de filme para
 * a jtable
 * ela e respsonsavel por tradusir os dados para que 
 * a jtable possa comsumilos
 * @author ramon
 */
public class ModeloDaTabela extends AbstractTableModel{
    private ArrayList<Filme> lista =new ArrayList<>();
    private String[] cabesalho = new String[]{"Nome","Categoria","Data de Lancamento"};
    @Override
    public int getRowCount() {
      return lista.size();
    }

    @Override
    public int getColumnCount() {
       return cabesalho.length;
    }

    @Override
    public String getColumnName(int column) {
        return cabesalho[column];
    }
    
    @Override
    public Object getValueAt(int rowIndex, int columnIndex) {
        var fime=lista.get(rowIndex);
       return switch (columnIndex) {
            case 0 -> fime.nome();
            case 1 -> fime.categoria();
            case 2 -> fime.data();
            default ->"";
        };
    }
    /**
     * Funcao que atualiza a lista visualizada
     * @param  l ArrayList de Filme que sera atualizado
     */
    public void updateLIst(ArrayList<Filme> l){
     lista=l;
     super.fireTableDataChanged();
    }
    /**
     * Permite obter um determonadao filme da lista
     *@param index indice que aponta para o Filme desejado
     * @return  retorna o Filme desejadao
     */
    public Filme getObjeto(int index){
    return lista.get(index);
    }
}
