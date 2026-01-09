package TD2;
import java.util.ArrayList;

public class TD2Exercice14 {
    public static void main(String[] args) {
        ArrayList<Integer> nombres = new ArrayList<>();
        nombres.add(5);
        nombres.add(12);
        nombres.add(8);
        nombres.add(20);
        nombres.add(3);
        
        int somme = 0;
        for (int nombre : nombres) {
            somme += nombre;
        }
        
        double moyenne = (double) somme / nombres.size();
        
        System.out.println("Somme : " + somme);
        System.out.println("Moyenne : " + moyenne);
        
        int max = nombres.get(0);
        for (int nombre : nombres) {
            if (nombre > max) {
                max = nombre;
            }
        }
        System.out.println("Maximum : " + max);
    }
}

