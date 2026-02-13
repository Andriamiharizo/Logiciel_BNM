package frame;

import frame.Bienvenue;
import java.awt.*;
import javax.swing.*;
import javax.swing.border.Border;

public class Description_BNM extends JFrame {

    private JPanel contentPanel;
    private CardLayout cardLayout;

    public Description_BNM() {
        setTitle("Description du BNM Madagascar");
        setSize(1200, 800);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setLayout(new BorderLayout());

        // --- MENU PANEL ---
        JPanel menuPanel = new JPanel();
        menuPanel.setBackground(new Color(46, 204, 113)); // vert BNM
        menuPanel.setPreferredSize(new Dimension(250, getHeight()));
        menuPanel.setLayout(new BoxLayout(menuPanel, BoxLayout.Y_AXIS));

        // Logo BNM avec image
        JLabel logoLabel;
        try {
            ImageIcon logoIcon = new ImageIcon(getClass().getResource("/image/bnm.png"));
            logoLabel = new JLabel(logoIcon);
        } catch (Exception e) {
            logoLabel = new JLabel("BNM");
            logoLabel.setFont(new Font("Segoe UI", Font.BOLD, 20));
            logoLabel.setForeground(Color.WHITE);
        }
        logoLabel.setAlignmentX(Component.CENTER_ALIGNMENT);
        logoLabel.setBorder(BorderFactory.createEmptyBorder(20, 10, 20, 10));
        
        // Texte sous le logo
        JLabel logoText = new JLabel("Bureau des Normes de Madagascar");
        logoText.setFont(new Font("Segoe UI", Font.BOLD, 14));
        logoText.setForeground(Color.WHITE);
        logoText.setAlignmentX(Component.CENTER_ALIGNMENT);

        // Buttons
        JButton btnMission = createMenuButton("Mission");
        JButton btnHistorique = createMenuButton("Historique");
        JButton btnProcessus = createMenuButton("Processus");
        JButton btnAcces = createMenuButton("Accès");

        // Add to menu panel
        menuPanel.add(logoLabel);
        menuPanel.add(logoText);
        menuPanel.add(Box.createVerticalStrut(20));
        menuPanel.add(btnMission);
        menuPanel.add(Box.createVerticalStrut(10));
        menuPanel.add(btnHistorique);
        menuPanel.add(Box.createVerticalStrut(10));
        menuPanel.add(btnProcessus);
        menuPanel.add(Box.createVerticalStrut(10));
        menuPanel.add(btnAcces);
        menuPanel.add(Box.createVerticalGlue());

        // --- CONTENT PANEL ---
        cardLayout = new CardLayout();
        contentPanel = new JPanel(cardLayout);
        contentPanel.setBackground(Color.WHITE);

        // Tabs content
        contentPanel.add(createContentPanel(getMissionContent()), "Mission");
        contentPanel.add(createContentPanel(getHistoriqueContent()), "Historique");
        contentPanel.add(createContentPanel(getProcessusContent()), "Processus");
        contentPanel.add(createContentPanel(getAccesContent()), "Acces");

        // Button actions
        btnMission.addActionListener(e -> cardLayout.show(contentPanel, "Mission"));
        btnHistorique.addActionListener(e -> cardLayout.show(contentPanel, "Historique"));
        btnProcessus.addActionListener(e -> cardLayout.show(contentPanel, "Processus"));
        btnAcces.addActionListener(e -> cardLayout.show(contentPanel, "Acces"));

        // Add panels to frame
        add(menuPanel, BorderLayout.WEST);
        add(contentPanel, BorderLayout.CENTER);
    }

    private JButton createMenuButton(String text) {
        JButton button = new JButton(text);
        button.setAlignmentX(Component.CENTER_ALIGNMENT);
        button.setMaximumSize(new Dimension(220, 45));
        button.setBackground(new Color(240, 240, 240));
        button.setForeground(Color.BLACK);
        button.setFocusPainted(false);
        button.setFont(new Font("Segoe UI", Font.BOLD, 16));
        
        // Bordure améliorée
        Border lineBorder = BorderFactory.createLineBorder(new Color(200, 200, 200));
        Border emptyBorder = BorderFactory.createEmptyBorder(5, 15, 5, 15);
        Border compoundBorder = BorderFactory.createCompoundBorder(lineBorder, emptyBorder);
        button.setBorder(compoundBorder);
        
        return button;
    }

    private JPanel createContentPanel(String htmlText) {
        JPanel panel = new JPanel(new BorderLayout());
        panel.setBackground(Color.WHITE);
        
        // Bouton retour avec icône Unicode (flèche)
        JButton backButton = new JButton("\u2190"); // ←
        backButton.setFont(new Font("Segoe UI", Font.BOLD, 18));
        backButton.setForeground(new Color(70, 130, 180));
        backButton.setBackground(new Color(240, 248, 255));
        backButton.setBorder(BorderFactory.createCompoundBorder(
            BorderFactory.createLineBorder(new Color(173, 216, 230)),
            BorderFactory.createEmptyBorder(5, 10, 5, 10)
        ));
        backButton.setCursor(new Cursor(Cursor.HAND_CURSOR));
        backButton.setToolTipText("Retour à l'accueil");
        backButton.addActionListener(e -> {
            new Bienvenue().setVisible(true);
            this.dispose();
        });
        
        JPanel topPanel = new JPanel(new BorderLayout());
        topPanel.setBackground(new Color(240, 248, 255));
        topPanel.setBorder(BorderFactory.createMatteBorder(0, 0, 1, 0, new Color(220, 220, 220)));
        
        // Ajout du bouton à droite
        JPanel buttonPanel = new JPanel(new FlowLayout(FlowLayout.RIGHT));
        buttonPanel.setBackground(new Color(240, 248, 255));
        buttonPanel.add(backButton);
        topPanel.add(buttonPanel, BorderLayout.EAST);
        
        JTextPane textPane = new JTextPane();
        textPane.setContentType("text/html");
        textPane.setText(htmlText);
        textPane.setEditable(false);
        textPane.setBackground(new Color(250, 250, 250));
        textPane.setCaretPosition(0);
        
        JScrollPane scrollPane = new JScrollPane(textPane);
        scrollPane.setBorder(BorderFactory.createEmptyBorder());
        
        panel.add(topPanel, BorderLayout.NORTH);
        panel.add(scrollPane, BorderLayout.CENTER);
        return panel;
    }

      private String getMissionContent() {
        return "<html>"
                + "<style>"
                + "  body { font-family: Segoe UI; font-size: 16px; line-height: 1.6; }"
                + "  h1 { color: #2ecc71; font-size: 24px; border-bottom: 2px solid #27ae60; padding-bottom: 10px; }"
                + "  h2 { color: #27ae60; font-size: 20px; margin-top: 25px; }"
                + "  h3 { color: #16a085; font-size: 18px; margin-top: 20px; }"
                + "  ul { margin-left: 20px; }"
                + "  li { margin-bottom: 10px; }"
                + "  .content-block { background: #f9f9f9; border-left: 4px solid #2ecc71; padding: 15px; margin: 15px 0; }"
                + "</style>"
                + "<body>"
                + "<h1>Mission du BNM</h1>"
                + "<div class='content-block'>"
                + "<h2>Les missions du BNM</h2>"
                + "<p>Les principales missions du BNM sont :</p>"
                + "<ul>"
                + "<li>Développer des normes nationales malagasy dans différents secteurs économiques</li>"
                + "<li>Offrir des services de certification nationale</li>"
                + "<li>Veiller au respect des normes de sécurité et de qualité</li>"
                + "<li>Sensibiliser les acteurs économiques et les consommateurs</li>"
                + "<li>Représenter Madagascar dans les organisations internationales</li>"
                + "<li>Fournir des formations et une assistance technique</li>"
                + "</ul>"
                + "</div>"
                
                + "<div class='content-block'>"
                + "<h2>Les différentes activités</h2>"
                + "<p>Les différents domaines d'activités du Bureau sont :</p>"
                + "<h3>La Normalisation</h3>"
                + "<ul>"
                + "<li>Planification, coordination et supervision des activités</li>"
                + "<li>Secrétariat technique des comités</li>"
                + "<li>Participation aux travaux régionaux et internationaux</li>"
                + "</ul>"
                
                + "<h3>L'Assurance qualité</h3>"
                + "<ul>"
                + "<li>Certification des produits selon les normes nationales</li>"
                + "<li>Homologation des produits</li>"
                + "<li>Audits qualité</li>"
                + "<li>Mise en place de systèmes de traçabilité</li>"
                + "<li>Gestion de la marque nationale de conformité</li>"
                + "<li>Conseils et assistance aux opérateurs</li>"
                + "</ul>"
                + "</div>"
                
                + "<div class='content-block'>"
                + "<h3>Affiliations</h3>"
                + "<p>Le BNM représente Madagascar auprès des organismes :</p>"
                + "<ul>"
                + "<li>ISO : International Organization for Standardization</li>"
                + "<li>CEI : Commission Électrotechnique Internationale</li>"
                + "<li>ARSO/ORAN : Organisation Régionale Africaine de Normalisation</li>"
                + "<li>COMESA STANDARDIZATION</li>"
                + "<li>SADC STANDARDISATION</li>"
                + "</ul>"
                + "</div>"
                + "</body></html>";
    }

    private String getHistoriqueContent() {
        return "<html>"
                + "<style>"
                + "  body { font-family: Segoe UI; font-size: 16px; line-height: 1.6; }"
                + "  h1 { color: #2ecc71; font-size: 24px; border-bottom: 2px solid #27ae60; padding-bottom: 10px; }"
                + "  h2 { color: #27ae60; font-size: 20px; margin-top: 25px; }"
                + "  .timeline { position: relative; margin: 30px 0 0 30px; }"
                + "  .timeline::before { content: ''; position: absolute; left: 7px; top: 0; height: 100%; width: 2px; background: #2ecc71; }"
                + "  .timeline-item { position: relative; margin-bottom: 20px; }"
                + "  .timeline-item::before { content: ''; position: absolute; left: 0; top: 5px; width: 16px; height: 16px; border-radius: 50%; background: #27ae60; }"
                + "  .timeline-content { margin-left: 30px; }"
                + "  .highlight { background: #f1f9f1; padding: 10px; border-radius: 5px; border-left: 3px solid #2ecc71; margin: 15px 0; }"
                + "</style>"
                + "<body>"
                + "<h1>Historique du BNM</h1>"
                
                + "<div class='highlight'>"
                + "<h2>Historique de la normalisation à Madagascar</h2>"
                + "<p>L'histoire de la normalisation à Madagascar remonte à l'époque coloniale. Depuis l'indépendance, l'organisme chargé de la normalisation a évolué à travers différentes structures :</p>"
                + "<ul>"
                + "<li>1960 : Service du conditionnement (Ministère de l'Agriculture)</li>"
                + "<li>1966 : Madagascar devient membre de l'ISO</li>"
                + "<li>1984 : Rattachement au Ministère du Commerce</li>"
                + "<li>1989 : Direction de la Qualité et de la Métrologie Légale</li>"
                + "<li>1994 : Direction de la Qualité et des Normes</li>"
                + "<li>1997 : Direction de la Normalisation et de la Qualité</li>"
                + "<li>1998 : Création du Bureau des Normes de Madagascar (BNM)</li>"
                + "</ul>"
                + "</div>"
                
                + "<div class='timeline'>"
                + "<h2>Chronologie des événements marquants</h2>"
                
                + "<div class='timeline-item'>"
                + "<div class='timeline-content'>"
                + "<strong>1971</strong> : Première tentative de création d'un organisme national de normalisation"
                + "</div></div>"
                
                + "<div class='timeline-item'>"
                + "<div class='timeline-content'>"
                + "<strong>1990</strong> : Deuxième tentative avec l'appui de l'AFNOR et de l'ONUDI"
                + "</div></div>"
                
                + "<div class='timeline-item'>"
                + "<div class='timeline-content'>"
                + "<strong>1996</strong> : Symposium sur la Normalisation/Qualité à Maurice"
                + "</div></div>"
                
                + "<div class='timeline-item'>"
                + "<div class='timeline-content'>"
                + "<strong>1998</strong> : Création officielle du BNM par décret"
                + "</div></div>"
                
                + "<div class='timeline-item'>"
                + "<div class='timeline-content'>"
                + "<strong>2002</strong> : Premier appui financier de l'Union Européenne"
                + "</div></div>"
                
                + "<div class='timeline-item'>"
                + "<div class='timeline-content'>"
                + "<strong>2009</strong> : Adhésion au Réseau Normalisation et Francophonie"
                + "</div></div>"
                
                + "<div class='timeline-item'>"
                + "<div class='timeline-content'>"
                + "<strong>2016</strong> : Programme de normalisation internationale de l'ISO"
                + "</div></div>"
                
                + "<div class='timeline-item'>"
                + "<div class='timeline-content'>"
                + "<strong>2021</strong> : Première certification NMG"
                + "</div></div>"
                + "</div>"
                
                + "<div class='highlight'>"
                + "<p>Le BNM a été créé pour réaliser les travaux de normalisation et d'assurance qualité afin d'appuyer les entreprises malgaches dans l'amélioration de la qualité de leurs produits et services.</p>"
                + "</div>"
                + "</body></html>";
    }

    private String getProcessusContent() {
        return "<html>"
                + "<style>"
                + "  body { font-family: Segoe UI; font-size: 16px; line-height: 1.6; }"
                + "  h1 { color: #2ecc71; font-size: 24px; border-bottom: 2px solid #27ae60; padding-bottom: 10px; }"
                + "  h2 { color: #27ae60; font-size: 20px; margin-top: 25px; }"
                + "  .step { background: #f9f9f9; border-left: 4px solid #2ecc71; padding: 15px; margin: 15px 0; border-radius: 0 5px 5px 0; }"
                + "  .step-number { display: inline-block; width: 30px; height: 30px; background: #2ecc71; color: white; text-align: center; line-height: 30px; border-radius: 50%; margin-right: 10px; font-weight: bold; }"
                + "  .process-container { display: flex; flex-wrap: wrap; gap: 20px; margin-top: 20px; }"
                + "  .process-card { flex: 1; min-width: 250px; background: #f1f9f1; padding: 20px; border-radius: 8px; box-shadow: 0 2px 5px rgba(0,0,0,0.1); }"
                + "  .process-card h3 { color: #16a085; margin-top: 0; }"
                + "</style>"
                + "<body>"
                + "<h1>Processus de Normalisation</h1>"
                + "<p>Le processus de normalisation au niveau du BNM comprend plusieurs étapes fondamentales :</p>"
                
                + "<div class='process-container'>"
                + "<div class='process-card'>"
                + "<h3><span class='step-number'>1</span> Proposition</h3>"
                + "<p>Demande soumise au BNM pour inscription au programme de normalisation selon la stratégie nationale.</p>"
                + "</div>"
                
                + "<div class='process-card'>"
                + "<h3><span class='step-number'>2</span> Étude de faisabilité</h3>"
                + "<p>Analyse des ressources, documents et compétences nécessaires pour le travail.</p>"
                + "</div>"
                
                + "<div class='process-card'>"
                + "<h3><span class='step-number'>3</span> Phase préliminaire</h3>"
                + "<p>Élaboration de la charte et du plan de projet, identification des membres du comité technique.</p>"
                + "</div>"
                
                + "<div class='process-card'>"
                + "<h3><span class='step-number'>4</span> Avant-projet</h3>"
                + "<p>Collecte des documents de base et rédaction de l'avant-projet par un comité restreint.</p>"
                + "</div>"
                
                + "<div class='process-card'>"
                + "<h3><span class='step-number'>5</span> Projet de norme</h3>"
                + "<p>Étude et discussion du projet par le comité technique jusqu'à l'obtention d'un consensus.</p>"
                + "</div>"
                
                + "<div class='process-card'>"
                + "<h3><span class='step-number'>6</span> Enquête publique</h3>"
                + "<p>Diffusion du projet pendant 60 jours pour recueillir les commentaires du public.</p>"
                + "</div>"
                
                + "<div class='process-card'>"
                + "<h3><span class='step-number'>7</span> Approbation</h3>"
                + "<p>Validation finale par le comité technique et approbation par le Conseil d'administration.</p>"
                + "</div>"
                
                + "<div class='process-card'>"
                + "<h3><span class='step-number'>8</span> Publication</h3>"
                + "<p>Codification et publication au Journal Officiel de la République de Madagascar.</p>"
                + "</div>"
                + "</div>"
                
                + "<div class='step'>"
                + "<p><i>Source : BNM, 2024</i></p>"
                + "</div>"
                + "</body></html>";
    }

    private String getAccesContent() {
        return "<html>"
                + "<style>"
                + "  body { font-family: Segoe UI; font-size: 16px; line-height: 1.6; }"
                + "  h1 { color: #2ecc71; font-size: 24px; border-bottom: 2px solid #27ae60; padding-bottom: 10px; }"
                + "  .access-card { background: #f1f9f1; padding: 25px; border-radius: 8px; margin: 20px 0; box-shadow: 0 2px 10px rgba(0,0,0,0.05); }"
                + "  .contact-info { background: #e8f5e9; padding: 15px; border-radius: 5px; margin: 20px 0; border-left: 4px solid #4caf50; }"
                + "  .icon { font-size: 20px; margin-right: 10px; color: #2ecc71; vertical-align: middle; }"
                + "</style>"
                + "<body>"
                + "<h1>Accès aux Normes</h1>"
                
                + "<div class='access-card'>"
                + "<h2 style='color:#27ae60;'>Consultation des normes</h2>"
                + "<p>Le BNM autorise la consultation sur place des normes gratuitement dans ses locaux.</p>"
                + "<p>📚 <strong>Horaires d'ouverture :</strong> Lundi-Vendredi, 8h-16h</p>"
                + "<p>🏢 <strong>Adresse :</strong> 06 bis, Rue Rainandriamampandry - Soarano, Antananarivo</p>"
                + "</div>"
                
                + "<div class='access-card'>"
                + "<h2 style='color:#27ae60;'>Acquisition des normes</h2>"
                + "<p>Le public peut acquérir les normes malagasy et ISO auprès du BNM.</p>"
                + "<p>📋 <strong>Procédure :</strong></p>"
                + "<ol>"
                + "<li>Demander un devis par email</li>"
                + "<li>Paiement selon les modalités indiquées</li>"
                + "<li>Récupération des documents normatifs</li>"
                + "</ol>"
                + "</div>"
                
                + "<div class='contact-info'>"
                + "<h3>Contact pour l'accès aux normes</h3>"
                + "<p>✉️ <strong>Email :</strong> bnm@bnm.mg</p>"
                + "<p>📞 <strong>Téléphone :</strong> +261 3x xx xxx xx</p>"
                + "<p>🌐 <strong>Site web :</strong> www.bnm.mg</p>"
                + "</div>"
                
                + "<div style='margin-top:20px; font-style:italic;'>"
                + "<p>« Une norme est un document, établi par consensus et approuvé par un organisme reconnu, qui fournit pour des usages communs et répétés des règles, lignes directrices ou caractéristiques garantissant un niveau d'ordre optimal dans un contexte donné. » - ISO</p>"
                + "<p style='text-align:right;'><i>Source : BNM, 2024</i></p>"
                + "</div>"
                + "</body></html>";
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            Description_BNM frame = new Description_BNM();
            frame.setVisible(true);
        });
    }
}