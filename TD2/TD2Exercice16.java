package TD2;
import java.util.ArrayList;
import java.util.Collections;

public class TD2Exercice16 {
    public static void main(String[] args) {
        ArrayList<Integer> nombres = new ArrayList<>();
        nombres.add(15);
        nombres.add(8);
        nombres.add(22);
        nombres.add(5);
        nombres.add(18);
        nombres.add(12);
        nombres.add(10);
        nombres.add(20);
        
        System.out.println("Liste avant tri :");
        for (int nombre : nombres) {
            System.out.print(nombre + " ");
        }
        System.out.println();
        
        Collections.sort(nombres);
        
        System.out.println("Liste apres tri :");
        for (int nombre : nombres) {
            System.out.print(nombre + " ");
        }
        System.out.println();
        
        double mediane;
        int taille = nombres.size();
        if (taille % 2 == 0) {
            mediane = (nombres.get(taille / 2 - 1) + nombres.get(taille / 2)) / 2.0;
        } else {
            mediane = nombres.get(taille / 2);
        }
        
        System.out.println("Mediane : " + mediane);
    }
}

