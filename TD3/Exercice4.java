package TD3;

public class Exercice4 {
    public static class CompteBancaire {
        String numeroCompte;
        String nomTitulaire;
        double solde;
        String typeCompte;
        
        public CompteBancaire() {
            this.numeroCompte = "000000";
            this.nomTitulaire = "Anonyme";
            this.solde = 0.0;
            this.typeCompte = "Courant";
        }
        
        public CompteBancaire(String numeroCompte, String nomTitulaire, double solde, String typeCompte) {
            this.numeroCompte = numeroCompte;
            this.nomTitulaire = nomTitulaire;
            this.solde = solde;
            this.typeCompte = typeCompte;
        }
        
        public CompteBancaire(CompteBancaire autre) {
            this.numeroCompte = autre.numeroCompte;
            this.nomTitulaire = autre.nomTitulaire;
            this.solde = autre.solde;
            this.typeCompte = autre.typeCompte;
        }
        
        public void afficherInfos() {
            System.out.println("Numero compte : " + numeroCompte);
            System.out.println("Nom titulaire : " + nomTitulaire);
            System.out.println("Solde : " + solde + " €");
            System.out.println("Type compte : " + typeCompte);
        }
    }
    
    public static void main(String[] args) {
        System.out.println("Compte avec constructeur par defaut :");
        CompteBancaire compte1 = new CompteBancaire();
        compte1.afficherInfos();
        
        System.out.println("\nCompte avec constructeur parametre :");
        CompteBancaire compte2 = new CompteBancaire("FR123456", "Sophie Leblanc", 2500.00, "Épargne");
        compte2.afficherInfos();
        
        System.out.println("\nCopie du compte 2 :");
        CompteBancaire compte3 = new CompteBancaire(compte2);
        compte3.nomTitulaire = "Jean Leblanc";
        compte3.afficherInfos();
        
        System.out.println("\nCompte original (vérification indépendance) :");
        compte2.afficherInfos();
    }
}

