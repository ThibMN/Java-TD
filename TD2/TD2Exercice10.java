package TD2;
public class TD2Exercice10 {
    public static void main(String[] args) {
        String texte = "Bonjour le monde";
        
        int longueur = texte.length();
        System.out.println("Longueur : " + longueur);
        
        String majuscules = texte.toUpperCase();
        System.out.println("En majuscules : " + majuscules);
        
        String minuscules = texte.toLowerCase();
        System.out.println("En minuscules : " + minuscules);
        
        char premierCaractere = texte.charAt(0);
        System.out.println("Premier caractere : " + premierCaractere);
        
        boolean contient = texte.contains("monde");
        System.out.println("Contient 'monde' : " + contient);
    }
}

