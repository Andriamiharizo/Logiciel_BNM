package frame;

import utilisateur.login.Login2;
import main.Main;

public class Bienvenue extends javax.swing.JFrame {

   
    public Bienvenue() {
        initComponents();
    }

    
    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        jPanel1 = new javax.swing.JPanel();
        jLabel1 = new javax.swing.JLabel();
        jLabel2 = new javax.swing.JLabel();
        jLabel3 = new javax.swing.JLabel();
        btnAdministrateur = new javax.swing.JButton();
        btnUtlisateur = new javax.swing.JButton();
        btnDecscription = new javax.swing.JButton();
        btnquitter = new javax.swing.JButton();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);
        setUndecorated(true);

        jPanel1.setBackground(new java.awt.Color(255, 255, 255));

        jLabel1.setIcon(new javax.swing.ImageIcon(getClass().getResource("/image/bnm.png"))); // NOI18N

        jLabel2.setFont(new java.awt.Font("Segoe UI", 1, 18)); // NOI18N
        jLabel2.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        jLabel2.setText("Bienvenue sur le bibliothèque numérique de BNM !");

        jLabel3.setFont(new java.awt.Font("Segoe UI", 1, 18)); // NOI18N
        jLabel3.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        jLabel3.setText("(Bureau des Normes de Madagascar)");

        btnAdministrateur.setBackground(new java.awt.Color(167, 232, 167));
        btnAdministrateur.setFont(new java.awt.Font("Segoe UI", 1, 18)); // NOI18N
        btnAdministrateur.setIcon(new javax.swing.ImageIcon(getClass().getResource("/image/admin.png"))); // NOI18N
        btnAdministrateur.setText("Administateur");
        btnAdministrateur.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
        btnAdministrateur.setHorizontalTextPosition(javax.swing.SwingConstants.CENTER);
        btnAdministrateur.setIconTextGap(5);
        btnAdministrateur.setVerticalTextPosition(javax.swing.SwingConstants.BOTTOM);
        btnAdministrateur.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnAdministrateurActionPerformed(evt);
            }
        });

        btnUtlisateur.setBackground(new java.awt.Color(179, 238, 179));
        btnUtlisateur.setFont(new java.awt.Font("Segoe UI", 1, 18)); // NOI18N
        btnUtlisateur.setIcon(new javax.swing.ImageIcon(getClass().getResource("/image/util.png"))); // NOI18N
        btnUtlisateur.setText("Utilisateur");
        btnUtlisateur.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
        btnUtlisateur.setHorizontalTextPosition(javax.swing.SwingConstants.CENTER);
        btnUtlisateur.setVerticalTextPosition(javax.swing.SwingConstants.BOTTOM);
        btnUtlisateur.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnUtlisateurActionPerformed(evt);
            }
        });

        btnDecscription.setFont(new java.awt.Font("Segoe UI", 1, 18)); // NOI18N
        btnDecscription.setText("C'est quoi le BNM ?");
        btnDecscription.setContentAreaFilled(false);
        btnDecscription.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
        btnDecscription.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnDecscriptionActionPerformed(evt);
            }
        });

        btnquitter.setIcon(new javax.swing.ImageIcon(getClass().getResource("/image/quitter.png"))); // NOI18N
        btnquitter.setContentAreaFilled(false);
        btnquitter.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
        btnquitter.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnquitterActionPerformed(evt);
            }
        });

        javax.swing.GroupLayout jPanel1Layout = new javax.swing.GroupLayout(jPanel1);
        jPanel1.setLayout(jPanel1Layout);
        jPanel1Layout.setHorizontalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel1Layout.createSequentialGroup()
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(jPanel1Layout.createSequentialGroup()
                        .addGap(256, 256, 256)
                        .addComponent(btnUtlisateur, javax.swing.GroupLayout.PREFERRED_SIZE, 225, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(184, 184, 184)
                        .addComponent(btnAdministrateur, javax.swing.GroupLayout.PREFERRED_SIZE, 226, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addGroup(jPanel1Layout.createSequentialGroup()
                        .addGap(521, 521, 521)
                        .addComponent(jLabel1))
                    .addGroup(jPanel1Layout.createSequentialGroup()
                        .addGap(481, 481, 481)
                        .addComponent(btnDecscription))
                    .addGroup(jPanel1Layout.createSequentialGroup()
                        .addGap(350, 350, 350)
                        .addComponent(jLabel2))
                    .addGroup(jPanel1Layout.createSequentialGroup()
                        .addGap(416, 416, 416)
                        .addComponent(jLabel3)))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, 220, Short.MAX_VALUE)
                .addComponent(btnquitter))
        );
        jPanel1Layout.setVerticalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel1Layout.createSequentialGroup()
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(jPanel1Layout.createSequentialGroup()
                        .addGap(30, 30, 30)
                        .addComponent(jLabel1))
                    .addComponent(btnquitter, javax.swing.GroupLayout.PREFERRED_SIZE, 40, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(jLabel2, javax.swing.GroupLayout.PREFERRED_SIZE, 19, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(jLabel3)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, 131, Short.MAX_VALUE)
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                    .addComponent(btnUtlisateur, javax.swing.GroupLayout.PREFERRED_SIZE, 123, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(btnAdministrateur, javax.swing.GroupLayout.PREFERRED_SIZE, 123, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(146, 146, 146)
                .addComponent(btnDecscription)
                .addGap(68, 68, 68))
        );

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(jPanel1, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(jPanel1, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
        );

        pack();
        setLocationRelativeTo(null);
    }// </editor-fold>//GEN-END:initComponents

    private void btnAdministrateurActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnAdministrateurActionPerformed
        Login log = new Login();
        log.setVisible(true);
        this.dispose();
    }//GEN-LAST:event_btnAdministrateurActionPerformed

    private void btnUtlisateurActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnUtlisateurActionPerformed
        Login2 log2 = new Login2();
        log2.setVisible(true);
        this.dispose();
    }//GEN-LAST:event_btnUtlisateurActionPerformed

    private void btnquitterActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnquitterActionPerformed
        this.dispose();
    }//GEN-LAST:event_btnquitterActionPerformed

    private void btnDecscriptionActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnDecscriptionActionPerformed
        Description_BNM desc = new Description_BNM();
        desc.setVisible(true);
        this.dispose();
    }//GEN-LAST:event_btnDecscriptionActionPerformed

private void openAdmin() {
        Main mainFrame = new Main();
        mainFrame.setVisible(true);
        this.dispose();
    }

    private void openUtilisateur() {
        Login2 log2 = new Login2();
        log2.setVisible(true);
        this.dispose();
    }

    private void openDescription() {
        Description_BNM desc = new Description_BNM();
        desc.setVisible(true);
        this.dispose();
    }

    public static void main(String args[]) {
        try {
            for (javax.swing.UIManager.LookAndFeelInfo info : javax.swing.UIManager.getInstalledLookAndFeels()) {
                if ("Nimbus".equals(info.getName())) {
                    javax.swing.UIManager.setLookAndFeel(info.getClassName());
                    break;
                }
            }
        } catch (Exception ex) {
            ex.printStackTrace();
        }
        java.awt.EventQueue.invokeLater(() -> new Bienvenue().setVisible(true));
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton btnAdministrateur;
    private javax.swing.JButton btnDecscription;
    private javax.swing.JButton btnUtlisateur;
    private javax.swing.JButton btnquitter;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JLabel jLabel2;
    private javax.swing.JLabel jLabel3;
    private javax.swing.JPanel jPanel1;
    // End of variables declaration//GEN-END:variables
}
