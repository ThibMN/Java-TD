package TD3;

public class Exercice7 {
    public static class Abonnement {
        private String idAbonnement;
        private String email;
        private String formule;
        private double prixMensuel;
        private boolean actif;
        
        public Abonnement(String idAbonnement, String email, String formule, double prixMensuel, boolean actif) {
            this.idAbonnement = idAbonnement;
            this.email = email;
            this.formule = formule;
            this.prixMensuel = prixMensuel;
            this.actif = actif;
        }
        
        public String getIdAbonnement() {
            return idAbonnement;
        }
        
        public String getEmail() {
            return email;
        }
        
        public String getFormule() {
            return formule;
        }
        
        public double getPrixMensuel() {
            return prixMensuel;
        }
        
        public boolean isActif() {
            return actif;
        }
        
        public void setEmail(String email) {
            if (email.contains("@") && email.contains(".")) {
                this.email = email;
                System.out.println("Email modifie : " + email);
            } else {
                System.out.println("Erreur : Email invalide");
            }
        }
        
        public void setFormule(String formule) {
            if (formule.equals("Basic") || formule.equals("Standard") || formule.equals("Premium")) {
                this.formule = formule;
                if (formule.equals("Basic")) {
                    this.prixMensuel = 9.99;
                } else if (formule.equals("Standard")) {
                    this.prixMensuel = 14.99;
                } else if (formule.equals("Premium")) {
                    this.prixMensuel = 19.99;
                }
                System.out.println("Formule modifiee : " + formule + " - Prix mensuel : " + prixMensuel + " €");
            } else {
                System.out.println("Erreur : Formule invalide (Basic, Standard ou Premium uniquement)");
            }
        }
        
        public void setActif(boolean actif) {
            this.actif = actif;
        }
        
        public void afficherDetails() {
            System.out.println("ID : " + idAbonnement);
            System.out.println("Email : " + email);
            System.out.println("Formule : " + formule);
            System.out.println("Prix mensuel : " + prixMensuel + " €");
            System.out.println("Actif : " + actif);
        }
        
        public double calculerCoutAnnuel() {
            if (actif) {
                return prixMensuel * 12;
            } else {
                return 0;
            }
        }
    }
    
    public static void main(String[] args) {
        Abonnement abo1 = new Abonnement("ABO001", "user1@example.com", "Basic", 9.99, true);
        Abonnement abo2 = new Abonnement("ABO002", "user2@example.com", "Standard", 14.99, true);
        Abonnement abo3 = new Abonnement("ABO003", "user3@example.com", "Premium", 19.99, true);
        
        System.out.println("Details des abonnements :");
        System.out.println("\nAbonnement 1 :");
        abo1.afficherDetails();
        System.out.println("\nAbonnement 2 :");
        abo2.afficherDetails();
        System.out.println("\nAbonnement 3 :");
        abo3.afficherDetails();
        
        System.out.println("\nDesactivation de l'abonnement 2 :");
        abo2.setActif(false);
        
        System.out.println("\nTentative de changement de formule du 1er abonnement en VIP :");
        abo1.setFormule("VIP");
        
        System.out.println("\nChangement de formule du 1er abonnement en Premium :");
        abo1.setFormule("Premium");
        
        Abonnement[] abonnements = {abo1, abo2, abo3};
        double coutTotalAnnuel = 0;
        for (Abonnement abo : abonnements) {
            coutTotalAnnuel += abo.calculerCoutAnnuel();
        }
        
        System.out.println("\nCout annuel total de tous les abonnements actifs : " + coutTotalAnnuel + " €");
    }
}

