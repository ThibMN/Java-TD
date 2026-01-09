public class TD1Exercice7 {
    public static void main(String[] args) {
        double prixHT = 100.0;
        double tauxTVA = 0.20;
        
        double montantTVA = prixHT * tauxTVA;
        double prixTTC = prixHT + montantTVA;
        
        System.out.println("Prix HT : " + prixHT + " €");
        System.out.println("Taux TVA : " + (tauxTVA * 100) + " %");
        System.out.println("Montant TVA : " + montantTVA + " €");
        System.out.println("Prix TTC : " + prixTTC + " €");
    }
}

