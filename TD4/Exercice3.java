package TD4;

public class Exercice3 {
    public static abstract class MoyenPaiement {
        protected String titulaire;
        protected double solde;
        
        public MoyenPaiement(String titulaire, double solde) {
            this.titulaire = titulaire;
            this.solde = solde;
        }
        
        public abstract boolean payer(double montant);
        public abstract String getTypePaiement();
        
        public void afficherSolde() {
            System.out.println("Solde actuel : " + solde + " €");
        }
        
        public boolean verifierSolde(double montant) {
            return solde >= montant;
        }
        
        public void effectuerTransaction(double montant) {
            if (payer(montant)) {
                System.out.println("Transaction reussie : " + montant + " €");
            } else {
                System.out.println("Transaction echouee : solde insuffisant");
            }
        }
        
        public void effectuerTransaction(double montant, String description) {
            System.out.println("Description : " + description);
            if (payer(montant)) {
                System.out.println("Transaction reussie : " + montant + " €");
            } else {
                System.out.println("Transaction echouee : solde insuffisant");
            }
        }
        
        public void effectuerTransaction(double montant, String description, double commission) {
            System.out.println("Description : " + description);
            double montantTotal = montant + commission;
            if (payer(montant)) {
                solde -= commission;
                System.out.println("Transaction reussie : " + montant + " € + commission " + commission + " € = " + montantTotal + " €");
            } else {
                System.out.println("Transaction echouee : solde insuffisant");
            }
        }
    }
    
    public static class CarteBancaire extends MoyenPaiement {
        private String numeroCarte;
        
        public CarteBancaire(String titulaire, double solde, String numeroCarte) {
            super(titulaire, solde);
            this.numeroCarte = numeroCarte;
        }
        
        private String masquerNumero() {
            if (numeroCarte.length() >= 4) {
                return "****-****-****-" + numeroCarte.substring(numeroCarte.length() - 4);
            }
            return "****";
        }
        
        @Override
        public boolean payer(double montant) {
            if (verifierSolde(montant)) {
                solde -= montant;
                System.out.println("Paiement par carte bancaire (" + masquerNumero() + ") : " + montant + " €");
                return true;
            } else {
                System.out.println("Erreur : Solde insuffisant pour effectuer le paiement");
                return false;
            }
        }
        
        @Override
        public String getTypePaiement() {
            return "Carte Bancaire";
        }
    }
    
    public static class PayPal extends MoyenPaiement {
        private String email;
        
        public PayPal(String titulaire, double solde, String email) {
            super(titulaire, solde);
            this.email = email;
        }
        
        @Override
        public boolean payer(double montant) {
            double commission = montant * 0.02;
            double montantTotal = montant + commission;
            
            if (verifierSolde(montantTotal)) {
                solde -= montantTotal;
                System.out.println("Paiement PayPal (" + email + ") : " + montant + " € + commission 2% (" + commission + " €) = " + montantTotal + " €");
                return true;
            } else {
                System.out.println("Erreur : Solde insuffisant pour effectuer le paiement (montant + commission)");
                return false;
            }
        }
        
        @Override
        public String getTypePaiement() {
            return "PayPal";
        }
    }
    
    public static class Crypto extends MoyenPaiement {
        private String adresseWallet;
        
        public Crypto(String titulaire, double solde, String adresseWallet) {
            super(titulaire, solde);
            this.adresseWallet = adresseWallet;
        }
        
        @Override
        public boolean payer(double montant) {
            double commission = montant * 0.01;
            double montantTotal = montant + commission;
            
            if (verifierSolde(montantTotal)) {
                solde -= montantTotal;
                System.out.println("Transaction blockchain validee");
                System.out.println("Paiement Crypto (wallet: " + adresseWallet.substring(0, 8) + "...) : " + montant + " € + commission 1% (" + commission + " €) = " + montantTotal + " €");
                return true;
            } else {
                System.out.println("Erreur : Solde insuffisant pour effectuer la transaction");
                return false;
            }
        }
        
        @Override
        public String getTypePaiement() {
            return "Cryptomonnaie";
        }
    }
    
    public static class TestPaiement {
        public static void main(String[] args) {
            MoyenPaiement[] moyens = {
                new CarteBancaire("Jean Dupont", 1000.0, "1234567890123456"),
                new PayPal("Marie Martin", 500.0, "marie.martin@email.com"),
                new Crypto("Paul Bernard", 2000.0, "0x742d35Cc6634C0532925a3b844Bc9e7595f0bEb")
            };
            
            for (MoyenPaiement moyen : moyens) {
                System.out.println("=== " + moyen.getTypePaiement() + " ===");
                System.out.println("Titulaire : " + moyen.titulaire);
                moyen.afficherSolde();
                
                System.out.println("\nTransaction simple (100 €) :");
                moyen.effectuerTransaction(100.0);
                moyen.afficherSolde();
                
                System.out.println("\nTransaction avec description (50 €) :");
                moyen.effectuerTransaction(50.0, "Achat en ligne");
                moyen.afficherSolde();
                
                System.out.println("\nTransaction avec commission (30 €) :");
                moyen.effectuerTransaction(30.0, "Service premium", 5.0);
                moyen.afficherSolde();
                
                System.out.println("\nSolde final :");
                moyen.afficherSolde();
                System.out.println();
            }
        }
    }
}

