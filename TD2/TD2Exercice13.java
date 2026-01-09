package TD2;
import java.util.ArrayList;

public class TD2Exercice13 {
    public static void main(String[] args) {
        ArrayList<String> noms = new ArrayList<>();
        
        noms.add("Alice");
        noms.add("Bob");
        noms.add("Charlie");
        
        System.out.println("Liste avant modification :");
        for (String nom : noms) {
            System.out.println(nom);
        }
        
        noms.add(1, "David");
        noms.remove(2);
        
        System.out.println("Liste apres modification :");
        for (String nom : noms) {
            System.out.println(nom);
        }
        
        System.out.println("Taille de la liste : " + noms.size());
    }
}

