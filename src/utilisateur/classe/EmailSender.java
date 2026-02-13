package utilisateur.classe;


import java.util.Properties;
import javax.mail.*;
import javax.mail.internet.*;

public class EmailSender {
    private static final String EMAIL = "bibio.num.service@gmail.com";
    private static final String MDP = "service123bnm";
    
    public static boolean envoyerCodeConfirmation(String destinataire, String nom, String code){
        Properties props = new Properties();
        props.put("mail.smtp.host", "smtp.gmail.com");
        props.put("mail.smtp.port", "587");
        props.put("mail.smtp.auth", "true");
        props.put("mail.smtp.starttls.enable", "true");
        
        Session session = Session.getInstance(props, new Authenticator() {
            @Override
            protected PasswordAuthentication getPasswordAuthentication(){
                return new PasswordAuthentication(EMAIL, MDP);
            } 
        });
        
        try{
            Message message = new MimeMessage(session);
            message.setFrom(new InternetAddress(EMAIL));
            message.setRecipient(Message.RecipientType.TO, new InternetAddress(destinataire));
            message.setSubject("Confirmation d'inscription - Bibliothèque Numérique de BNM");
            
            String corps = String.format(
                    "<h2>Bonjour %s</h2>" + 
                    "<p>Votre inscription à la bibliothèque numérique est en cours de traitement.</p>" +
                    "<p><strong>Votre code de confirmation : </strong> <span style= 'font-size: 18px; color:#007bff,'>%s</span></p>" +
                    "<p>Veuillez saisir le code pour valider votre compte</p>" +
                    "<p>Cordialement, <br><strong>L'équipe Bibliothèque numérique de BNM</p>",
                    nom, code    
            );
            
            message.setContent(corps, "text/html; charset=utf-8");
            
            Transport.send(message);
            return true;
            
            
        }catch(Exception e){
            e.printStackTrace();
        }
        return false;
        
    }
}
