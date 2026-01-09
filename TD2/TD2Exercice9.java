package TD2;
public class TD2Exercice9 {
    public static void main(String[] args) {
        int[] temperatures = {15, 18, 12, 20, 16, 14, 19};
        
        int max = temperatures[0];
        int min = temperatures[0];
        int somme = 0;
        
        for (int i = 0; i < temperatures.length; i++) {
            if (temperatures[i] > max) {
                max = temperatures[i];
            }
            if (temperatures[i] < min) {
                min = temperatures[i];
            }
            somme += temperatures[i];
        }
        
        double moyenne = (double) somme / temperatures.length;
        
        System.out.println("Temperature maximale : " + max);
        System.out.println("Temperature minimale : " + min);
        System.out.println("Temperature moyenne : " + moyenne);
    }
}

