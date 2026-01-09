package TD2;
public class TD2Exercice6 {
    public static void main(String[] args) {
        int[] quantites = {45, 12, 78, 5, 60, 23};
        
        System.out.println("Premier produit : " + quantites[0]);
        System.out.println("Dernier produit : " + quantites[quantites.length - 1]);
        
        quantites[3] = 50;
        
        System.out.println("Tableau apres modification :");
        for (int i = 0; i < quantites.length; i++) {
            System.out.println("Produit " + i + " : " + quantites[i]);
        }
    }
}

