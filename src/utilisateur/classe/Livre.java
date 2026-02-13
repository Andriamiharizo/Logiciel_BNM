
package utilisateur.classe;

import java.math.BigDecimal;
import java.util.Date;

public class Livre {
    private int id;
    private String comite;
    private String sousComite;
    private String reference;
    private String titre;
    private Date dateEdition;
    private String prix;
    private String nbrePage;
    private String fichier;
    
    public Livre(int id, String comite, String sousComite, String reference, String titre, Date dateEdition, String prix, String nbrePage, String fichier){
        this.id = id;
        this.comite = comite;
        this.sousComite = sousComite;
        this.reference = reference;
        this.titre = titre;
        this.dateEdition = dateEdition;
        this.prix = prix;
        this.nbrePage = nbrePage;
        this.fichier = fichier;
    }
    
    public int getId(){ return id;}
    public String getComite(){return comite;}
    public String getSousComite(){ return sousComite;}
    public String getReference(){return reference;}
    public String getTitre(){return titre;}
    public Date getDateEdition(){return dateEdition;}
    public String getPrix(){return prix;}
    public String getNombrePage(){return nbrePage;}
    public String getFichier(){return fichier;}
    
}
