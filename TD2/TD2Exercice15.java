package TD2;
import java.util.ArrayList;

public class TD2Exercice15 {
    public static void main(String[] args) {
        ArrayList<String> mots = new ArrayList<>();
        mots.add("chat");
        mots.add("chien");
        mots.add("oiseau");
        mots.add("poisson");
        mots.add("chat");
        
        String motRecherche = "chat";
        int compteur = 0;
        
        for (String mot : mots) {
            if (mot.equals(motRecherche)) {
                compteur++;
            }
        }
        
        System.out.println("Le mot '" + motRecherche + "' apparait " + compteur + " fois");
        
        ArrayList<String> motsFiltres = new ArrayList<>();
        for (String mot : mots) {
            if (mot.length() > 4) {
                motsFiltres.add(mot);
            }
        }
        
        System.out.println("Mots de plus de 4 caracteres :");
        for (String mot : motsFiltres) {
            System.out.println(mot);
        }
    }
}

