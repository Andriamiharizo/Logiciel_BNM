package connection;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class ConnexionBD {
   private static final String URL = "jdbc:mysql://localhost:3306/biblio_bnm?useSSL=false&serverTimezone=Europe/Paris";
   private static final String USER = "root";
   private static final String PASSWORD = "";
   
   public static Connection connecterDB() {
       Connection con = null;
       try{
           con = DriverManager.getConnection(URL, USER, PASSWORD);
           System.out.println("Connexion reussie !");
       }catch(SQLException e){
           System.out.println("Erreur de connexion!" + e.getMessage());
       }
       return con;
   }
}
