package form;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import javax.swing.table.DefaultTableModel;
import javax.swing.*;
import javax.swing.table.TableCellRenderer;
import java.awt.*;
import javax.swing.table.TableCellEditor;
import java.text.MessageFormat;
import java.awt.print.PrinterException;


public class Utilisateur_List extends javax.swing.JPanel {

   
    public Utilisateur_List() {
        initComponents();
        loadUtilisateur();
        loadTotalUtilisateur();
        
        table1.getColumn("Action").setCellRenderer(new ButtonsRenderer());
        table1.getColumn("Action").setCellEditor(new ButtonsEditor(table1));
        
        table1.addMouseListener(new java.awt.event.MouseAdapter() {
            @Override
            public void mouseClicked(java.awt.event.MouseEvent evt){
                int viewCol = table1.columnAtPoint(evt.getPoint());
                int viewRow = table1.rowAtPoint(evt.getPoint());
                if(viewRow < 0 || viewCol < 0) return;
                
                int actionCol = table1.getColumnModel().getColumnIndex("Action");
                if(viewCol == actionCol){
                    int modelRow = table1.convertRowIndexToModel(viewRow);
                    
                    openEditDialog(modelRow);
                }
            }
        });
    }
    
    private void loadTotalUtilisateur(){
        String sql = "SELECT COUNT(*) AS total FROM utilisateur";
        try{
            Connection con = connection.ConnexionBD.connecterDB();
            PreparedStatement pst = con.prepareStatement(sql);
            ResultSet rs = pst.executeQuery();
            
            if(rs.next()){
                int total = rs.getInt("total");
                lbtotal.setText(String.valueOf(total));
            }
        }catch(SQLException ex){
            lbtotal.setText("Erreur");
            ex.printStackTrace();
        }
    }
    
    
    
    class ButtonsEditor extends AbstractCellEditor implements TableCellEditor {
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
                if(viewRow == -1){
                    System.out.println("btnEdit clicked but editingRow == -1");
                    return;
                }
                
                 int modelRow = table.convertRowIndexToModel(viewRow);
                 
                fireEditingStopped();
                
                openEditDialog(modelRow);
                
            });
            
            btnDel.addActionListener(e -> {
                
                int viewRow = table.getEditingRow();
                if(viewRow == -1){
                    System.out.println("btnDel clicked but editingRow == -1");
                    return;
                }
                
                int modelRow = table.convertRowIndexToModel(viewRow);
                
                fireEditingStopped();
                
                int confirm = JOptionPane.showConfirmDialog(null, "Supprimer cet utilisateur ?", "Confirmer", JOptionPane.YES_NO_OPTION);
                if(confirm == JOptionPane.YES_OPTION){
                    int id = (int) model.getValueAt(modelRow, 0);
                    deleteUtilisateur(id);
                    model.removeRow(modelRow);
                    loadTotalUtilisateur();
                }
            });
        }
        
        @Override
        public Component getTableCellEditorComponent(JTable table, Object value, boolean isSelected, int row, int column) {
            return panel;
        }
        
        @Override
        public Object getCellEditorValue(){
            return null;
        }
        
    }
    
    private void deleteUtilisateur(int id){
        String sql = "DELETE FROM utilisateur WHERE id_utilisateur = ?";
        try{
            Connection con = connection.ConnexionBD.connecterDB();
            PreparedStatement pst = con.prepareStatement(sql);
            pst.setInt(1, id);
            pst.executeUpdate();
        }catch(SQLException ex){
            ex.printStackTrace();
        }
    }
    
    private void openEditDialog(int modelRow){
        DefaultTableModel model = (DefaultTableModel) table1.getModel();
        int id_utilisateur = (int) model.getValueAt(modelRow, 0);
        String nom_utilisateur = model.getValueAt(modelRow, 1).toString();
        String prenom_utilisateur = model.getValueAt(modelRow, 2).toString();
        String email = model.getValueAt(modelRow, 3).toString();
        String secteur = model.getValueAt(modelRow, 4).toString();
        String telephone = model.getValueAt(modelRow, 5).toString();
        String adresse = model.getValueAt(modelRow, 6).toString();
        String code_postal = model.getValueAt(modelRow, 7).toString();
        String mdp_utilisateur = model.getValueAt(modelRow, 8).toString();
        
        JTextField txtnom = new JTextField(nom_utilisateur);
        JTextField txtprenom = new JTextField(prenom_utilisateur);
        JTextField txtemail = new JTextField(email);
        JTextField txtsecteur = new JTextField(secteur);
        JTextField txttel = new JTextField(telephone);
        JTextField txtadresse = new JTextField(adresse);
        JTextField txtcode_postal = new JTextField(code_postal);
        JTextField txtmdp = new JTextField(mdp_utilisateur);
        
        JPanel p = new JPanel(new GridLayout(8, 2, 5, 5));
        p.add(new JLabel("Nom: ")); p.add(txtnom);
        p.add(new JLabel("Prénom: ")); p.add(txtprenom);
        p.add(new JLabel("Email: ")); p.add(txtemail);
        p.add(new JLabel("Secteur: ")); p.add(txtsecteur);
        p.add(new JLabel("Contact: ")); p.add(txttel);
        p.add(new JLabel("Adresse: ")); p.add(txtadresse);
        p.add(new JLabel("Code Postal: ")); p.add(txtcode_postal);
        p.add(new JLabel("Mot de passe: ")); p.add(txtmdp);
        
        int option = JOptionPane.showConfirmDialog(this, p, "Modifier cet utilisateur", JOptionPane.OK_CANCEL_OPTION, JOptionPane.PLAIN_MESSAGE);
        if(option == JOptionPane.OK_OPTION){
            String newNom = txtnom.getText().trim();
            String newPrenom = txtprenom.getText().trim();
            String newEmail = txtemail.getText().trim();
            String newSecteur = txtsecteur.getText().trim();
            String newTel = txttel.getText().trim();
            String newAdresse = txtadresse.getText().trim();
            String newCodepost = txtcode_postal.getText().trim();
            String newMdp = txtmdp.getText().trim();
            
            updateUtilisateur(id_utilisateur, newNom, newPrenom, newEmail, newSecteur, newTel, newAdresse, newCodepost, newMdp);
            
            
            model.setValueAt(newNom, modelRow, 1);
            model.setValueAt(newPrenom, modelRow, 2);
            model.setValueAt(newEmail, modelRow, 3);
            model.setValueAt(newSecteur, modelRow, 4);
            model.setValueAt(newTel, modelRow, 5);
            model.setValueAt(newAdresse, modelRow, 6);
            model.setValueAt(newCodepost, modelRow, 7);
            model.setValueAt(newMdp, modelRow, 8);
        }
        
    }
    
    
    
    private void updateUtilisateur(int id, String nom, String prenom, String email, String secteur, String tel, String adresse, String codepost, String mdp){
        String sql = "UPDATE utilisateur SET nom_utilisateur = ?, prenom_utilisateur = ?, email= ?, secteur = ?, telephone = ?, adresse = ?, code_postal = ?, mdp_utilisateur = ? WHERE id_utilisateur = ?";
        try{
            Connection con = connection.ConnexionBD.connecterDB();
            PreparedStatement pst = con.prepareStatement(sql);
            pst.setString(1, nom);
            pst.setString(2, prenom);
            pst.setString(3, email);
            pst.setString(4, secteur);
            pst.setString(5, tel);
            pst.setString(6, adresse);
            pst.setString(7, codepost);
            pst.setString(8, mdp);
            pst.setInt(9, id);
            pst.executeUpdate();
            
        }catch(SQLException ex){
            JOptionPane.showMessageDialog(this, "Erreur de mis à jour : " + ex.getMessage(), "Erreur", JOptionPane.ERROR_MESSAGE);
            ex.printStackTrace();       
        }
    }
    
    class ButtonsRenderer extends JPanel implements TableCellRenderer {
        
        private final JButton btnEdit = new JButton("Modifier");
        private final JButton btnDel = new JButton("Supprimer");
        
        public ButtonsRenderer(){
            setBorder(BorderFactory.createEmptyBorder(2, 0, 2, 0));
            setLayout(new FlowLayout(FlowLayout.CENTER, 5, 0));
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

    public void loadUtilisateur(){
        
        table1.getColumnModel().getColumn(9).setMinWidth(150);
        table1.getColumnModel().getColumn(9).setPreferredWidth(180);
        
        DefaultTableModel model = new DefaultTableModel(new Object[] {"ID", "Nom", "Prénom(s)", "Email", "Secteur", "Téléphone", "Adresse", "Code postal", "Mot de passe", "Action"}, 0
        ){
          @Override
          public boolean isCellEditable(int row, int column){
              return column == 9;
          }
        };
        
        String sql = "SELECT id_utilisateur, nom_utilisateur, prenom_utilisateur, email, secteur, telephone, adresse, code_postal, mdp_utilisateur FROM utilisateur";
        try{
            Connection con = connection.ConnexionBD.connecterDB();
            PreparedStatement pst = con.prepareStatement(sql);
            ResultSet rs = pst.executeQuery();
            
            while(rs.next()){
                model.addRow(new Object[]{
                    rs.getInt("id_utilisateur"),
                    rs.getString("nom_utilisateur"),
                    rs.getString("prenom_utilisateur"),
                    rs.getString("email"),
                    rs.getString("secteur"),
                    rs.getString("telephone"),
                    rs.getString("adresse"),
                    rs.getString("code_postal"),
                    rs.getString("mdp_utilisateur"),
                    ""
                });
            }
        }catch(SQLException ex){
            ex.printStackTrace();
        }
        
        table1.setModel(model);
        table1.setRowHeight(30);
    }
    
    
    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        roundPanel1 = new swing.RoundPanel();
        jLabel1 = new javax.swing.JLabel();
        lbtotal = new javax.swing.JLabel();
        txtrecherche = new javax.swing.JTextField();
        jButton1 = new javax.swing.JButton();
        btnImprimer = new javax.swing.JButton();
        jPanel1 = new javax.swing.JPanel();
        jScrollPane1 = new javax.swing.JScrollPane();
        table1 = new table.Table();

        setBackground(new java.awt.Color(255, 255, 255));

        roundPanel1.setBackground(new java.awt.Color(255, 255, 255));

        jLabel1.setFont(new java.awt.Font("Segoe UI", 1, 18)); // NOI18N
        jLabel1.setText("Total des utilisateurs : ");

        lbtotal.setFont(new java.awt.Font("Segoe UI", 1, 18)); // NOI18N
        lbtotal.setText("Chiffre");

        jButton1.setIcon(new javax.swing.ImageIcon(getClass().getResource("/image/rechercher2.png"))); // NOI18N
        jButton1.setContentAreaFilled(false);
        jButton1.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));

        btnImprimer.setIcon(new javax.swing.ImageIcon(getClass().getResource("/image/imprimante2.png"))); // NOI18N
        btnImprimer.setContentAreaFilled(false);
        btnImprimer.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
        btnImprimer.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnImprimerActionPerformed(evt);
            }
        });

        javax.swing.GroupLayout roundPanel1Layout = new javax.swing.GroupLayout(roundPanel1);
        roundPanel1.setLayout(roundPanel1Layout);
        roundPanel1Layout.setHorizontalGroup(
            roundPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(roundPanel1Layout.createSequentialGroup()
                .addContainerGap()
                .addComponent(jLabel1, javax.swing.GroupLayout.PREFERRED_SIZE, 205, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(lbtotal)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addComponent(txtrecherche, javax.swing.GroupLayout.PREFERRED_SIZE, 373, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(jButton1)
                .addGap(33, 33, 33)
                .addComponent(btnImprimer)
                .addContainerGap())
        );
        roundPanel1Layout.setVerticalGroup(
            roundPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(roundPanel1Layout.createSequentialGroup()
                .addGap(30, 30, 30)
                .addGroup(roundPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(jButton1)
                    .addComponent(btnImprimer)
                    .addGroup(roundPanel1Layout.createSequentialGroup()
                        .addGap(3, 3, 3)
                        .addGroup(roundPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(jLabel1)
                            .addComponent(lbtotal)
                            .addComponent(txtrecherche, javax.swing.GroupLayout.PREFERRED_SIZE, 34, javax.swing.GroupLayout.PREFERRED_SIZE))))
                .addGap(30, 30, 30))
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
                "ID", "Nom", "Prénom(s)", "Email", "Secteur", "Téléphone", "Adresse", "Code Postal", "Mot de passe", "Action"
            }
        ));
        jScrollPane1.setViewportView(table1);

        javax.swing.GroupLayout jPanel1Layout = new javax.swing.GroupLayout(jPanel1);
        jPanel1.setLayout(jPanel1Layout);
        jPanel1Layout.setHorizontalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel1Layout.createSequentialGroup()
                .addGap(30, 30, 30)
                .addComponent(jScrollPane1, javax.swing.GroupLayout.PREFERRED_SIZE, 983, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );
        jPanel1Layout.setVerticalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel1Layout.createSequentialGroup()
                .addGap(30, 30, 30)
                .addComponent(jScrollPane1, javax.swing.GroupLayout.DEFAULT_SIZE, 424, Short.MAX_VALUE)
                .addGap(30, 30, 30))
        );

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(this);
        this.setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, layout.createSequentialGroup()
                .addGap(30, 30, 30)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(roundPanel1, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(jPanel1, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                .addGap(30, 30, 30))
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addGap(30, 30, 30)
                .addComponent(roundPanel1, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(30, 30, 30)
                .addComponent(jPanel1, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addGap(30, 30, 30))
        );
    }// </editor-fold>//GEN-END:initComponents

    private void btnImprimerActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnImprimerActionPerformed
        btnImprimer.addActionListener(e -> {
            try{
                MessageFormat header = new MessageFormat("Liste des utilisateurs");
                MessageFormat footer = new MessageFormat("Page {0}");
                table1.print(JTable.PrintMode.FIT_WIDTH, header, footer);
                
            }catch(java.awt.print.PrinterException ex){
                JOptionPane.showMessageDialog(this, "Erreur d'impression : " + ex.getMessage(), "Erreur", JOptionPane.ERROR_MESSAGE);
                ex.printStackTrace();
            }
        });
    }//GEN-LAST:event_btnImprimerActionPerformed


    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton btnImprimer;
    private javax.swing.JButton jButton1;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JPanel jPanel1;
    private javax.swing.JScrollPane jScrollPane1;
    private javax.swing.JLabel lbtotal;
    private swing.RoundPanel roundPanel1;
    private table.Table table1;
    private javax.swing.JTextField txtrecherche;
    // End of variables declaration//GEN-END:variables
}
