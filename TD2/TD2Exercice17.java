package TD2;
import java.util.HashMap;

public class TD2Exercice17 {
    public static void main(String[] args) {
        HashMap<String, Integer> ages = new HashMap<>();
        
        ages.put("Alice", 25);
        ages.put("Bob", 30);
        ages.put("Charlie", 22);
        
        System.out.println("Age de Bob : " + ages.get("Bob"));
        
        ages.put("Alice", 26);
        
        System.out.println("Age de Alice : " + ages.get("Alice"));
        
        System.out.println("Toutes les entrees :");
        for (String nom : ages.keySet()) {
            System.out.println(nom + " : " + ages.get(nom) + " ans");
        }
    }
}

