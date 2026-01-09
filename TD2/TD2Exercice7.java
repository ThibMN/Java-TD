package TD2;
public class TD2Exercice7 {
    public static void main(String[] args) {
        double[] chiffreAffaires = {12500.0, 9800.0, 15200.0, 11000.0, 18500.0, 13700.0};
        
        System.out.println("Chiffres d'affaires mensuels :");
        for (int i = 0; i < chiffreAffaires.length; i++) {
            System.out.println("Mois " + (i + 1) + " : " + chiffreAffaires[i] + " €");
        }
        
        double total = 0;
        for (int i = 0; i < chiffreAffaires.length; i++) {
            total += chiffreAffaires[i];
        }
        
        double moyenne = total / chiffreAffaires.length;
        System.out.println("Chiffre d'affaires total : " + total + " €");
        System.out.println("Chiffre d'affaires moyen : " + moyenne + " €");
        
        int moisAuDessus = 0;
        for (int i = 0; i < chiffreAffaires.length; i++) {
            if (chiffreAffaires[i] > moyenne) {
                moisAuDessus++;
            }
        }
        System.out.println("Nombre de mois au-dessus de la moyenne : " + moisAuDessus);
    }
}

