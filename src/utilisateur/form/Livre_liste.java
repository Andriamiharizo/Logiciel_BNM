
package utilisateur.form;

import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.io.File;
import java.io.IOException;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;
import java.util.logging.Level;
import java.util.logging.Logger;
import javax.swing.*;
import javax.swing.table.AbstractTableModel;
import javax.swing.table.TableCellRenderer;
import javax.swing.table.TableRowSorter;
import utilisateur.classe.Livre;



public class Livre_liste extends javax.swing.JPanel {
    
    private List<Livre> livres;
    private LivreTableModel tableModel;
    private TableRowSorter<LivreTableModel> sorter;
   
    public Livre_liste() {
        initComponents();
        initComponent();
        initCustomComponents();
    }
    
        
    private void initCustomComponents() {
        livres = new ArrayList<>();
        tableModel = new LivreTableModel(livres);
        table1.setModel(tableModel);
        sorter = new TableRowSorter<>(tableModel);
        table1.setRowSorter(sorter);
        
        //tri
        List<RowSorter.SortKey> sortKeys = new ArrayList<>();
        sortKeys.add(new RowSorter.SortKey(0, SortOrder.ASCENDING));
        sorter.setSortKeys(sortKeys);
        sorter.sort();
        
        chargerLivreBD();
        ajusterColonneAction();
        ajouterRechercheEnTempsReel();
    }
    
    private void ajouterRechercheEnTempsReel(){
        txtrecherche.getDocument().addDocumentListener(new javax.swing.event.DocumentListener(){
            @Override
            public void insertUpdate(javax.swing.event.DocumentEvent e) {
                updateFilter();
            }
            
            @Override
            public void removeUpdate(javax.swing.event.DocumentEvent e){
                updateFilter();
            }
            
            @Override
            public void changedUpdate(javax.swing.event.DocumentEvent e){
                updateFilter();
            }
            
            private void updateFilter(){
                String text = txtrecherche.getText().trim();
                if(text.isEmpty()){
                    sorter.setRowFilter(null);
                }else{
                    sorter.setRowFilter(RowFilter.regexFilter("(?i)" + text));
                }
            }
        });
    }
    
    public void chargerLivreBD(){
        String sql = "SELECT id_livre, comite, sous_comite, reference, titre, date_edition, prix, nbre_page, fichier FROM livre";
        try{
            Connection con = connection.ConnexionBD.connecterDB();
            PreparedStatement pst = con.prepareStatement(sql);
            ResultSet rs = pst.executeQuery();
            livres.clear();
            while(rs.next()){
                Livre livre = new Livre(
                    rs.getInt("id_livre"),
                    rs.getString("comite"),
                    rs.getString("sous_comite"),
                    rs.getString("reference"),
                    rs.getString("titre"),
                    rs.getDate("date_edition"),
                    rs.getString("prix"),
                    rs.getString("nbre_page"),
                    rs.getString("fichier")
                );
                
                livres.add(livre);
            }
            
            tableModel.fireTableDataChanged();
            
        }catch(SQLException ex){
            Logger.getLogger(Livre_liste.class.getName()).log(Level.SEVERE, null, ex);
            JOptionPane.showMessageDialog(this, "Erreur BD : " + ex.getMessage(), "Erreur", JOptionPane.ERROR_MESSAGE);
            
        }
    }
    
    private void ajusterColonneAction(){
        int actionColumnIndex = tableModel.getColumnCount() - 1;
        table1.getColumnModel().getColumn(actionColumnIndex).setCellRenderer(new ButtonRenderer());
        table1.getColumnModel().getColumn(actionColumnIndex).setCellEditor(new ButtonEditor(new JCheckBox()));
        table1.setRowHeight(35);
    }
    
    class LivreTableModel extends AbstractTableModel {
        
        private final String[] colonnes = {"Comité", "Sous_comité", "Référence", "Titre", "Date d'édition", "Prix", "Nombre de page", "Action"};
        private final List<Livre> livres;
        
        public LivreTableModel(List<Livre> livres){
            this.livres = livres;
        }
        
        @Override
        public int getRowCount(){
            return livres.size();
        }
        
        @Override
        public int getColumnCount(){
            return colonnes.length;
        }
        
        @Override
        public String getColumnName(int column){
            return colonnes[column];
        }
        
        @Override
        public Object getValueAt(int rowIndex, int columnIndex){
            Livre livre = livres.get(rowIndex);
            switch(columnIndex){
                case 0: return livre.getComite();
                case 1: return livre.getSousComite();
                case 2: return livre.getReference();
                case 3: return livre.getTitre();
                case 4: return livre.getDateEdition();
                case 5: return livre.getPrix();
                case 6: return livre.getNombrePage();
                case 7: return "Lire";
                default: return null;
            }
        }
        @Override
        public Class<?> getColumnClass(int columnIndex){
            if(columnIndex == 7) return String.class;
            Object value = getValueAt(0, columnIndex);
            return value != null ? value.getClass() : Object.class;
        }
        
        @Override
        public boolean isCellEditable(int rowIndex, int columnIndex){
            return columnIndex == 7;
        }
    }
    
    class ButtonRenderer extends JButton implements TableCellRenderer {
        public ButtonRenderer(){
            setOpaque(true);
            setText("Lire");
            setHorizontalAlignment(JButton.CENTER);
            setBackground(new Color(0, 102, 204));
            setForeground(Color.WHITE);
            setFont(new Font("Arial", Font.BOLD, 12));
        }
        @Override
        public Component getTableCellRendererComponent(JTable table, Object value, boolean isSelected, boolean hasFocus, int row, int column){
            return this;
        }
    }
    
    class ButtonEditor extends DefaultCellEditor {
        protected JButton button;
        private String label;
        private boolean isPushed;
        
        public ButtonEditor(JCheckBox checkBox){
            super(checkBox);
            button = new JButton();
            button.setOpaque(true);
            button.addActionListener(e -> fireEditingStopped());
        }
        
        @Override
        public Component getTableCellEditorComponent(JTable table, Object value, boolean isSelected, int row, int column){
            label = "Lire";
            button.setText(label);
            isPushed = true;
            return button;
        }
        
        @Override
        public Object getCellEditorValue(){
            if(isPushed){
                int modelRow = table1.convertRowIndexToModel(table1.getEditingRow());
                Livre livre = livres.get(modelRow);
                ouvrirPDF(livre.getFichier());
            }
            isPushed = false;
            return label;
        }
        
       public boolean stopCellEditor(){
           isPushed = false;
           return super.stopCellEditing();
       }
        @Override
        protected void fireEditingStopped(){
            super.fireEditingStopped();
        }
    }
    
    private void ouvrirPDF(String chemin){
        if(chemin == null || chemin.trim().isEmpty()){
            JOptionPane.showMessageDialog(this, "Chemin du pdf non défini.", "Erreur", JOptionPane.WARNING_MESSAGE);
            return;
        }
        
        File pdfFile = new File(chemin);
        if(!pdfFile.exists()){
            JOptionPane.showMessageDialog(this, "Fihier introuvable :\n" + chemin, "Erreur", JOptionPane.ERROR_MESSAGE);
            return;
        }
        
        try{
            Desktop.getDesktop().open(pdfFile);
            
        }catch(IOException ex){
            Logger.getLogger(Livre_liste.class.getName()).log(Level.SEVERE, null, ex);
            JOptionPane.showMessageDialog(this, "Impossible d'ouvrir le PDF.", "Erreur", JOptionPane.ERROR_MESSAGE);
        }
    }
    
    public void recharger(){
        chargerLivreBD();
        sorter.sort();
    }

    private void initComponent(){
           jScrollPane1 = new javax.swing.JScrollPane();
        
        setLayout(new java.awt.BorderLayout());
        
        table1.setModel(new javax.swing.table.DefaultTableModel(
        new Object[][] {},
                new String [] {
                    "Comité", "Sous-comité", "Référence", "Titre", "Date d'édition", "Prix", "Nombre de page" ,"Action"
                }
        ));
        jScrollPane1.setViewportView(table1);
        
        add(jScrollPane1, BorderLayout.CENTER);
        
    }
    
    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        roundPanel1 = new swing.RoundPanel();
        txtrecherche = new javax.swing.JTextField();
        jButton1 = new javax.swing.JButton();
        jPanel1 = new javax.swing.JPanel();
        jScrollPane1 = new javax.swing.JScrollPane();
        table1 = new table.Table();

        setBackground(new java.awt.Color(255, 255, 255));

        roundPanel1.setBackground(new java.awt.Color(255, 255, 255));

        jButton1.setIcon(new javax.swing.ImageIcon(getClass().getResource("/image/rechercher2.png"))); // NOI18N
        jButton1.setContentAreaFilled(false);
        jButton1.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));

        javax.swing.GroupLayout roundPanel1Layout = new javax.swing.GroupLayout(roundPanel1);
        roundPanel1.setLayout(roundPanel1Layout);
        roundPanel1Layout.setHorizontalGroup(
            roundPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(roundPanel1Layout.createSequentialGroup()
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addComponent(txtrecherche, javax.swing.GroupLayout.PREFERRED_SIZE, 306, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(jButton1)
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );
        roundPanel1Layout.setVerticalGroup(
            roundPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(roundPanel1Layout.createSequentialGroup()
                .addGap(25, 25, 25)
                .addGroup(roundPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(txtrecherche, javax.swing.GroupLayout.PREFERRED_SIZE, 45, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jButton1, javax.swing.GroupLayout.PREFERRED_SIZE, 45, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addContainerGap(44, Short.MAX_VALUE))
        );

        jPanel1.setBackground(new java.awt.Color(255, 255, 255));

        table1.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {
                {null, null, null, null, null, null, null, null},
                {null, null, null, null, null, null, null, null},
                {null, null, null, null, null, null, null, null},
                {null, null, null, null, null, null, null, null}
            },
            new String [] {
                "Comité", "Sous_comité", "Référence", "Titre", "Date d'édition", "Nombre de page", "Prix", "Action"
            }
        ));
        jScrollPane1.setViewportView(table1);

        javax.swing.GroupLayout jPanel1Layout = new javax.swing.GroupLayout(jPanel1);
        jPanel1.setLayout(jPanel1Layout);
        jPanel1Layout.setHorizontalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel1Layout.createSequentialGroup()
                .addGap(44, 44, 44)
                .addComponent(jScrollPane1, javax.swing.GroupLayout.DEFAULT_SIZE, 976, Short.MAX_VALUE)
                .addGap(45, 45, 45))
        );
        jPanel1Layout.setVerticalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel1Layout.createSequentialGroup()
                .addGap(37, 37, 37)
                .addComponent(jScrollPane1, javax.swing.GroupLayout.DEFAULT_SIZE, 421, Short.MAX_VALUE)
                .addGap(23, 23, 23))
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
                .addGap(30, 30, 30)
                .addComponent(roundPanel1, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(56, 56, 56)
                .addComponent(jPanel1, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addGap(30, 30, 30))
        );
    }// </editor-fold>//GEN-END:initComponents


    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton jButton1;
    private javax.swing.JPanel jPanel1;
    private javax.swing.JScrollPane jScrollPane1;
    private swing.RoundPanel roundPanel1;
    private table.Table table1;
    private javax.swing.JTextField txtrecherche;
    // End of variables declaration//GEN-END:variables
}
