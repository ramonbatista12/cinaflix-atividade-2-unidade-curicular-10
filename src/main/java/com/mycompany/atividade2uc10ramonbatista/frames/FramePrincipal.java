/*
 * Frame  principal e quem da o contesto da aplicacao 
 * quando o frame principal more toda aplicaco morre junto
 *@author ramon
 */
package com.mycompany.atividade2uc10ramonbatista.frames;

import com.mycompany.atividade2uc10ramonbatista.bd.Repositorio;
import com.mycompany.atividade2uc10ramonbatista.bd.dominio.Filme;
import com.mycompany.atividade2uc10ramonbatista.frames.utils.GerenciadorDePaineis;
import com.mycompany.atividade2uc10ramonbatista.frames.utils.INavegavel;
import com.mycompany.atividade2uc10ramonbatista.frames.utils.Painel;
import com.mycompany.atividade2uc10ramonbatista.sicrono.Executores;
import java.awt.event.WindowAdapter;
import java.awt.event.WindowEvent;
import java.util.function.Supplier;

/**
 *classe que cria o frame princiapal 
 *ele representa o contexto da aplicacao 
 *quando ele terminar de esistir a aplicacao termina 
 * @author ramon
 */
public class FramePrincipal extends javax.swing.JFrame {
    
    private static final java.util.logging.Logger logger = java.util.logging.Logger.getLogger(FramePrincipal.class.getName());
    private GerenciadorDePaineis g = null;
    /**
     * metodo comstrutor do freme principal
     */
    public FramePrincipal() {
        initComponents();
        g = new GerenciadorDePaineis( jPanel2);
        g.colocarPainel(()->new PainelCadastro((o)->g.navegar("Filmes")),"Cadastro");
        g.colocarPainel(()->{return new PainelFilmes((o)->g.navegarComArgumentos("Cadastro", o));},"Filmes");
        g.navegar("Filmes");
        this.addWindowListener(new WindowAdapter(){
            @Override
            public void windowClosing(WindowEvent e) {
                try {
                  g.finalizar();  
                } catch (Exception ex) {
                }
                try {
                    Repositorio.getInstancia().finalizar();
                } catch (Exception ex) {
                }
             try{
                 Executores.getInstancia().finalizar();
             }catch(Exception ex){
             
             }
             
            }
        
        });
    }

    /**
     * metodo que inicia os componentes Frane
     */
    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        jPanel1 = new javax.swing.JPanel();
        jLabel1 = new javax.swing.JLabel();
        jPanel2 = new javax.swing.JPanel();
        jPanel3 = new javax.swing.JPanel();
        filler1 = new javax.swing.Box.Filler(new java.awt.Dimension(0, 0), new java.awt.Dimension(0, 0), new java.awt.Dimension(0, 32767));
        jMenuBar1 = new javax.swing.JMenuBar();
        jMenu2 = new javax.swing.JMenu();
        jMNavegarParaListaDeFilmes = new javax.swing.JMenuItem();
        jMNavegarParaInserir = new javax.swing.JMenu();
        jMenuItem4 = new javax.swing.JMenuItem();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);
        setMinimumSize(new java.awt.Dimension(950, 364));
        setPreferredSize(new java.awt.Dimension(950, 600));

        jPanel1.setBackground(new java.awt.Color(51, 51, 51));
        jPanel1.setName(""); // NOI18N
        jPanel1.setLayout(new javax.swing.BoxLayout(jPanel1, javax.swing.BoxLayout.Y_AXIS));

        jLabel1.setBackground(new java.awt.Color(51, 51, 51));
        jLabel1.setFont(new java.awt.Font("Segoe UI", 1, 48)); // NOI18N
        jLabel1.setForeground(new java.awt.Color(153, 0, 0));
        jLabel1.setText("CINAFLIX");
        jLabel1.setAlignmentX(java.awt.Component.CENTER_ALIGNMENT);
        jPanel1.add(jLabel1);

        jPanel2.setBackground(new java.awt.Color(51, 51, 51));
        jPanel2.setAlignmentX(CENTER_ALIGNMENT);
        jPanel2.setMaximumSize(new java.awt.Dimension(2147483647, 2147483647));
        jPanel2.setMinimumSize(new java.awt.Dimension(600, 300));
        jPanel2.setPreferredSize(new java.awt.Dimension(600, 300));
        jPanel2.setLayout(new javax.swing.BoxLayout(jPanel2, javax.swing.BoxLayout.Y_AXIS));

        jPanel3.setMinimumSize(new java.awt.Dimension(600, 10));
        jPanel3.setLayout(new javax.swing.BoxLayout(jPanel3, javax.swing.BoxLayout.LINE_AXIS));
        jPanel2.add(jPanel3);

        jPanel1.add(jPanel2);
        jPanel1.add(filler1);

        getContentPane().add(jPanel1, java.awt.BorderLayout.CENTER);

        jMenu2.setText("Filmes");
        jMenu2.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jMenu2ActionPerformed(evt);
            }
        });

        jMNavegarParaListaDeFilmes.setText("Lista de Filmes");
        jMNavegarParaListaDeFilmes.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jMNavegarParaListaDeFilmesActionPerformed(evt);
            }
        });
        jMenu2.add(jMNavegarParaListaDeFilmes);

        jMenuBar1.add(jMenu2);

        jMNavegarParaInserir.setText("Adicionar");

        jMenuItem4.setText("Adicionar");
        jMenuItem4.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jMenuItem4ActionPerformed(evt);
            }
        });
        jMNavegarParaInserir.add(jMenuItem4);

        jMenuBar1.add(jMNavegarParaInserir);

        setJMenuBar(jMenuBar1);

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void jMenu2ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jMenu2ActionPerformed
        //g.navegar("Filmes");
       
    }//GEN-LAST:event_jMenu2ActionPerformed

    private void jMenuItem4ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jMenuItem4ActionPerformed
        g.navegar("Cadastro");
        /*jPanel2.removeAll();
        var painel =new PainelCadastro();
        painel.criado();
        jPanel2.add(painel);
        jPanel2.revalidate();
        jPanel2.repaint();    
        jPanel2.doLayout();*/
    }//GEN-LAST:event_jMenuItem4ActionPerformed

    private void jMNavegarParaListaDeFilmesActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jMNavegarParaListaDeFilmesActionPerformed
        g.navegar("Filmes");
                //g.navegar("Cadastro");
       /*jPanel2.removeAll();
        var painel =new PainelFilmes();
        painel.criado();
        jPanel2.add(painel);
        jPanel2.revalidate();
        jPanel2.repaint();    
        jPanel2.doLayout();*/
    }//GEN-LAST:event_jMNavegarParaListaDeFilmesActionPerformed



    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.Box.Filler filler1;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JMenu jMNavegarParaInserir;
    private javax.swing.JMenuItem jMNavegarParaListaDeFilmes;
    private javax.swing.JMenu jMenu2;
    private javax.swing.JMenuBar jMenuBar1;
    private javax.swing.JMenuItem jMenuItem4;
    private javax.swing.JPanel jPanel1;
    private javax.swing.JPanel jPanel2;
    private javax.swing.JPanel jPanel3;
    // End of variables declaration//GEN-END:variables
}
