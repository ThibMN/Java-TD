package TD2;
public class TD2Exercice2 {
    public static void main(String[] args) {
        double montantPanier = 450.0;
        double tauxRemise = 0.0;
        
        if (montantPanier >= 500) {
            tauxRemise = 0.20;
        } else if (montantPanier >= 300) {
            tauxRemise = 0.15;
        } else if (montantPanier >= 100) {
            tauxRemise = 0.10;
        }
        
        double montantFinal = montantPanier * (1 - tauxRemise);
        
        System.out.println("Remise appliquee : " + (tauxRemise * 100) + "%");
        System.out.println("Montant final : " + montantFinal + " €");
        
        double[] tests = {50.0, 150.0, 350.0, 600.0};
        for (double montant : tests) {
            System.out.println("\nTest avec " + montant + " € :");
            tauxRemise = 0.0;
            if (montant >= 500) {
                tauxRemise = 0.20;
            } else if (montant >= 300) {
                tauxRemise = 0.15;
            } else if (montant >= 100) {
                tauxRemise = 0.10;
            }
            montantFinal = montant * (1 - tauxRemise);
            System.out.println("Remise appliquee : " + (tauxRemise * 100) + "%");
            System.out.println("Montant final : " + montantFinal + " €");
        }
    }
}

