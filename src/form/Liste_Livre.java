package form;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import javax.swing.table.DefaultTableModel;
import javax.swing.*;
import javax.swing.table.TableCellRenderer;
import java.awt.*;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import javax.swing.table.TableCellEditor;
import java.text.MessageFormat;
import java.awt.print.PrinterException;

public class Liste_Livre extends javax.swing.JPanel {

   
    public Liste_Livre() {
        initComponents();
        loadLivre();
        loadTotalLivre();
        table1.getColumn("Action").setCellRenderer(new ButtonsRenderer());
        table1.getColumn("Action").setCellEditor(new ButtonsEditor(table1));
        table1.addMouseListener(new MouseAdapter(){
            @Override
            public void mouseClicked(MouseEvent evt){
                int viewCol = table1.columnAtPoint(evt.getPoint());
                int viewCRow = table1.rowAtPoint(evt.getPoint());
                
                if(viewCRow < 0 || viewCol < 0) return;
                int actionCol = table1.getColumnModel().getColumnIndex("Action");
                if(viewCol == actionCol) {
                    int modelRow = table1.convertRowIndexToModel(viewCRow);
                    openEditDialog(modelRow);
                }
            }
        });
       
    }
    
    class ButtonsRenderer extends JPanel implements TableCellRenderer {
        private final JButton btnEdit = new JButton("Modifier");
        private final JButton btnDel = new JButton("Supprimer");
        
        public ButtonsRenderer(){
            setLayout(new FlowLayout(FlowLayout.CENTER, 5, 0));
            setBorder(BorderFactory.createEmptyBorder(2, 0, 0, 2));
            btnEdit.setFocusable(false);
            btnDel.setFocusable(false);
            btnEdit.setMargin(new Insets(2, 8, 2, 8));
            btnDel.setMargin(new Insets(2, 8, 2, 8));
            add(btnEdit);
            add(btnDel);
        }
        
        @Override
        public Component getTableCellRendererComponent(JTable table, Object value, boolean isSelected, boolean hasFocus, int row, int column){
            return this;
        }
    }
    
    class ButtonsEditor extends AbstractCellEditor implements TableCellEditor{
        private final JPanel panel = new JPanel(new FlowLayout(FlowLayout.CENTER, 5, 0));
        private final JButton btnEdit = new JButton("Modifier");
        private final JButton btnDel = new JButton("Supprimer");
        private final JTable table;
        private final DefaultTableModel model;
        
        public ButtonsEditor(JTable table){
            this.table = table;
            this.model = (DefaultTableModel) table.getModel();
            btnEdit.setFocusable(false);
            btnDel.setFocusable(false);
            panel.add(btnEdit);
            panel.add(btnDel);
            
            btnEdit.addActionListener(e -> {
                int viewRow = table.getEditingRow();
                if(viewRow == -1) return;
                int modelRow = table.convertRowIndexToModel(viewRow);
                fireEditingStopped();
                openEditDialog(modelRow);
            });
            
            btnDel.addActionListener(e -> {
                int viewRow = table.getEditingRow();
                if(viewRow == -1) return;
                int modelRow = table.convertColumnIndexToModel(viewRow);
                fireEditingStopped();
                int confirm = JOptionPane.showConfirmDialog(null, "Supprimer ce livre ?", "Confirmer", JOptionPane.YES_NO_OPTION);
                if(confirm == JOptionPane.YES_OPTION){
                    int id = (int) model.getValueAt(modelRow, 0);
                    deleteLivre(id);
                    model.removeRow(modelRow);
                    loadTotalLivre();
                }
            });
        }
        
        @Override
        public Component getTableCellEditorComponent(JTable table, Object value, boolean isSelected, int row, int column){
            return panel;
        }
        
        @Override
        public Object getCellEditorValue(){
            return null;
        }
    }
    
    private void deleteLivre(int id){
        String sql = "DELETE FROM livre WHERE id_livre = ?";
        try{
            Connection con = connection.ConnexionBD.connecterDB();
            PreparedStatement pst = con.prepareStatement(sql);
            pst.setInt(1, id);
            pst.executeUpdate();
        }catch(SQLException ex){
            ex.printStackTrace();
            JOptionPane.showMessageDialog(this, "Erreur lors de la suppression : " + ex.getMessage(), "Erreur", JOptionPane.ERROR_MESSAGE);
        }
    }
    
    private void openEditDialog(int modelRow){
        DefaultTableModel model = (DefaultTableModel) table1.getModel();
        int id_livre = (int) model.getValueAt(modelRow, 0);
        String comite = model.getValueAt(modelRow, 1).toString();
        String sousComite = model.getValueAt(modelRow, 2).toString();
        String reference = model.getValueAt(modelRow, 3).toString();
        String titre = model.getValueAt(modelRow, 4).toString();
        String dateEdition = model.getValueAt(modelRow, 5).toString();
        String nbPages = model.getValueAt(modelRow, 6).toString();
        String prix = model.getValueAt(modelRow, 7).toString();
        String fichier = model.getValueAt(modelRow, 8).toString();
        
        JTextField txtcomite = new JTextField(comite);
        JTextField txtscomite = new JTextField(sousComite);
        JTextField txtref = new JTextField(reference);
        JTextField txttitre = new JTextField(titre);
        JTextField txtdate = new JTextField(dateEdition);
        JTextField txtnbr = new JTextField(nbPages);
        JTextField txtprix = new JTextField(prix);
        JTextField txtfichier = new JTextField(fichier);
        
        JPanel p = new JPanel(new GridLayout(9, 2, 5, 5));
        p.add(new JLabel("Comite: ")); p.add(txtcomite);
        p.add(new JLabel("Sous-comité: ")); p.add(txtscomite);
        p.add(new JLabel("Référence: ")); p.add(txtref);
        p.add(new JLabel("Titre: ")); p.add(txttitre);
        p.add(new JLabel("Date: ")); p.add(txtdate);
        p.add(new JLabel("Nombre de page: ")); p.add(txtnbr);
        p.add(new JLabel("Prix: ")); p.add(txtprix);
        p.add(new JLabel("Fichier: ")); p.add(txtfichier);
        
        int option = JOptionPane.showConfirmDialog(this, p, "Modifier ce livre", JOptionPane.OK_CANCEL_OPTION, JOptionPane.PLAIN_MESSAGE);
        if(option == JOptionPane.OK_OPTION){
            updateLivre(
                id_livre,
                txtcomite.getText().trim(),
                txtscomite.getText().trim(),
                txtref.getText().trim(),
                txttitre.getText().trim(),
                txtdate.getText().trim(),
                txtnbr.getText().trim(),
                txtprix.getText().trim(),
                txtfichier.getText().trim()
                );
            model.setValueAt(txtcomite, modelRow, 1);
            model.setValueAt(txtscomite, modelRow, 2);
            model.setValueAt(txtref, modelRow, 3);
            model.setValueAt(txttitre, modelRow, 4);
            model.setValueAt(txtdate, modelRow, 5);
            model.setValueAt(txtnbr, modelRow, 6);
            model.setValueAt(txtprix, modelRow, 7);
            model.setValueAt(txtfichier, modelRow, 8);
        }
    }
        
        private void updateLivre(int id_livre, String comite, String souscomite, String ref, String titre, String date, String nbr, String prix, String fichier){
            String sql = "UPDATE livre SET comite =?, sous_comite =?, reference =?, titre =?, date_edition =?, nbre_page =?, prix =?, fichier =? WHERE id_livre =?";
            try{
                Connection con = connection.ConnexionBD.connecterDB();
                PreparedStatement pst = con.prepareStatement(sql);
                pst.setString(1, comite);
                pst.setString(2, souscomite);
                pst.setString(3, ref);
                pst.setString(4, titre);
                pst.setString(5, date);
                pst.setString(6, nbr);
                pst.setString(7, prix);
                pst.setString(8, fichier);
                pst.setInt(9, id_livre);
                pst.executeUpdate();
            }catch(SQLException ex){
                JOptionPane.showMessageDialog(this, "Erreur de mis à jour : " + ex.getMessage(), "Erreur", JOptionPane.ERROR_MESSAGE );
            }
        }
        
        private void loadLivre(){
            DefaultTableModel model = new DefaultTableModel(new Object[]{
                "ID", "Comité", "Sous-comité", "Référence", "Titre", "Date d'édition", "Nombre de pages", "Prix", "Fichier", "Action" 
            }, 0){
                @Override
                public boolean isCellEditable(int row, int column){
                    return column == 9;
                }
            };
            
            String sql = "SELECT id_livre, comite, sous_comite, reference, titre, date_edition, nbre_page, prix, fichier FROM livre";
            try{
                Connection con = connection.ConnexionBD.connecterDB();
                PreparedStatement pst = con.prepareStatement(sql);
                ResultSet rs = pst.executeQuery();
                
                while(rs.next()){
                    model.addRow(new Object[]{
                        rs.getInt("id_livre"),
                        rs.getString("comite"),
                        rs.getString("sous_comite"),
                        rs.getString("reference"),
                        rs.getString("titre"),
                        rs.getString("date_edition"),
                        rs.getString("nbre_page"),
                        rs.getString("prix"),
                        rs.getString("fichier"),
                        ""
                    });
                }
            }catch(SQLException ex){
                ex.printStackTrace();
            }
            
            table1.setModel(model);
            table1.setRowHeight(30);
            table1.getColumnModel().getColumn(9).setMinWidth(150);
            table1.getColumnModel().getColumn(9).setPreferredWidth(180);
        }
        
        private void loadTotalLivre(){
            String sql = "SELECT COUNT(*) AS total FROM livre";
            try{
                Connection con = connection.ConnexionBD.connecterDB();
                PreparedStatement pst = con.prepareStatement(sql);
                ResultSet rs = pst.executeQuery();
                if(rs.next()){
                    lbtotal.setText(String.valueOf(rs.getInt("total")));
                }
            }catch(SQLException ex){
                lbtotal.setText("Erreur");
                ex.printStackTrace();
            }
        }

    
    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        roundPanel1 = new swing.RoundPanel();
        jTextField1 = new javax.swing.JTextField();
        jButton1 = new javax.swing.JButton();
        btnImpression = new javax.swing.JButton();
        jLabel1 = new javax.swing.JLabel();
        lbtotal = new javax.swing.JLabel();
        jPanel1 = new javax.swing.JPanel();
        jScrollPane1 = new javax.swing.JScrollPane();
        table1 = new table.Table();

        setBackground(new java.awt.Color(255, 255, 255));

        roundPanel1.setBackground(new java.awt.Color(255, 255, 255));

        jButton1.setIcon(new javax.swing.ImageIcon(getClass().getResource("/image/rechercher2.png"))); // NOI18N
        jButton1.setContentAreaFilled(false);
        jButton1.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));

        btnImpression.setIcon(new javax.swing.ImageIcon(getClass().getResource("/image/imprimante2.png"))); // NOI18N
        btnImpression.setContentAreaFilled(false);
        btnImpression.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
        btnImpression.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnImpressionActionPerformed(evt);
            }
        });

        jLabel1.setFont(new java.awt.Font("Segoe UI", 1, 18)); // NOI18N
        jLabel1.setText("Total des livres : ");

        lbtotal.setFont(new java.awt.Font("Segoe UI", 1, 18)); // NOI18N
        lbtotal.setText("Chiffres");

        javax.swing.GroupLayout roundPanel1Layout = new javax.swing.GroupLayout(roundPanel1);
        roundPanel1.setLayout(roundPanel1Layout);
        roundPanel1Layout.setHorizontalGroup(
            roundPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(roundPanel1Layout.createSequentialGroup()
                .addGap(28, 28, 28)
                .addComponent(jLabel1)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(lbtotal)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, 122, Short.MAX_VALUE)
                .addComponent(jTextField1, javax.swing.GroupLayout.PREFERRED_SIZE, 287, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(jButton1)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, 127, Short.MAX_VALUE)
                .addComponent(btnImpression)
                .addGap(16, 16, 16))
        );
        roundPanel1Layout.setVerticalGroup(
            roundPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, roundPanel1Layout.createSequentialGroup()
                .addContainerGap(71, Short.MAX_VALUE)
                .addGroup(roundPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, roundPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                        .addComponent(jTextField1, javax.swing.GroupLayout.PREFERRED_SIZE, 40, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addComponent(jLabel1)
                        .addComponent(lbtotal))
                    .addComponent(jButton1, javax.swing.GroupLayout.Alignment.TRAILING, javax.swing.GroupLayout.PREFERRED_SIZE, 40, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(btnImpression, javax.swing.GroupLayout.Alignment.TRAILING))
                .addGap(55, 55, 55))
        );

        jPanel1.setBackground(new java.awt.Color(255, 255, 255));

        table1.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {
                {null, null, null, null, null, null, null, null, null, null},
                {null, null, null, null, null, null, null, null, null, null},
                {null, null, null, null, null, null, null, null, null, null},
                {null, null, null, null, null, null, null, null, null, null}
            },
            new String [] {
                "ID", "Comité", "Sous-comité", "Référence", "Titre", "Date d'édition", "Nombre de page", "Prix", "Fichier", "Action"
            }
        ));
        jScrollPane1.setViewportView(table1);

        javax.swing.GroupLayout jPanel1Layout = new javax.swing.GroupLayout(jPanel1);
        jPanel1.setLayout(jPanel1Layout);
        jPanel1Layout.setHorizontalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel1Layout.createSequentialGroup()
                .addGap(30, 30, 30)
                .addComponent(jScrollPane1)
                .addGap(30, 30, 30))
        );
        jPanel1Layout.setVerticalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel1Layout.createSequentialGroup()
                .addGap(30, 30, 30)
                .addComponent(jScrollPane1, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap(30, Short.MAX_VALUE))
        );

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(this);
        this.setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, layout.createSequentialGroup()
                .addGap(30, 30, 30)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                    .addComponent(jPanel1, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(roundPanel1, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                .addGap(30, 30, 30))
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addGap(23, 23, 23)
                .addComponent(roundPanel1, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(30, 30, 30)
                .addComponent(jPanel1, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );
    }// </editor-fold>//GEN-END:initComponents

    private void btnImpressionActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnImpressionActionPerformed
        btnImpression.addActionListener(e -> {
            try{
                MessageFormat header = new MessageFormat("Liste des livres");
                MessageFormat footer = new MessageFormat("Page {0}");
                table1.print(JTable.PrintMode.FIT_WIDTH, header, footer);
                
            }catch(java.awt.print.PrinterException ex){
                JOptionPane.showMessageDialog(this, "Erreur d'impression : " + ex.getMessage(), "Erreur", JOptionPane.ERROR_MESSAGE);
                ex.printStackTrace();
            }
        });
    }//GEN-LAST:event_btnImpressionActionPerformed


    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton btnImpression;
    private javax.swing.JButton jButton1;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JPanel jPanel1;
    private javax.swing.JScrollPane jScrollPane1;
    private javax.swing.JTextField jTextField1;
    private javax.swing.JLabel lbtotal;
    private swing.RoundPanel roundPanel1;
    private table.Table table1;
    // End of variables declaration//GEN-END:variables
}
