package mail.util;


public class generation_code_verification {
     public static String generateCode() {
        int code = (int)(Math.random() * 900000) + 100000;
        return String.valueOf(code); // 6 chiffres aléatoires
    }
}
