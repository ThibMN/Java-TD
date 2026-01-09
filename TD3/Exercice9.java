package TD3;

public class Exercice9 {
    public static class Personnel {
        protected String matricule;
        protected String nom;
        protected String prenom;
        protected double salaireBase;
        
        public Personnel(String matricule, String nom, String prenom, double salaireBase) {
            this.matricule = matricule;
            this.nom = nom;
            this.prenom = prenom;
            this.salaireBase = salaireBase;
        }
        
        public double calculerSalaire() {
            return salaireBase;
        }
        
        public void afficherFiche() {
            System.out.println("Matricule : " + matricule);
            System.out.println("Nom : " + nom);
            System.out.println("Prenom : " + prenom);
            System.out.println("Salaire : " + calculerSalaire() + " €");
        }
    }
    
    public static class Commercial extends Personnel {
        private double chiffreAffaires;
        private double tauxCommission;
        
        public Commercial(String matricule, String nom, String prenom, double salaireBase, double chiffreAffaires, double tauxCommission) {
            super(matricule, nom, prenom, salaireBase);
            this.chiffreAffaires = chiffreAffaires;
            this.tauxCommission = tauxCommission;
        }
        
        @Override
        public double calculerSalaire() {
            return salaireBase + (chiffreAffaires * tauxCommission);
        }
        
        public void afficherFicheCommercial() {
            afficherFiche();
            System.out.println("Chiffre d'affaires : " + chiffreAffaires + " €");
            System.out.println("Taux commission : " + (tauxCommission * 100) + "%");
        }
    }
    
    public static class Technicien extends Personnel {
        private int nombreHeuresSupp;
        private double tauxHoraire;
        
        public Technicien(String matricule, String nom, String prenom, double salaireBase, int nombreHeuresSupp, double tauxHoraire) {
            super(matricule, nom, prenom, salaireBase);
            this.nombreHeuresSupp = nombreHeuresSupp;
            this.tauxHoraire = tauxHoraire;
        }
        
        @Override
        public double calculerSalaire() {
            return salaireBase + (nombreHeuresSupp * tauxHoraire);
        }
        
        public void afficherFicheTechnicien() {
            afficherFiche();
            System.out.println("Heures supplementaires : " + nombreHeuresSupp);
            System.out.println("Taux horaire : " + tauxHoraire + " €");
        }
    }
    
    public static class Manager extends Personnel {
        private double prime;
        
        public Manager(String matricule, String nom, String prenom, double salaireBase, double prime) {
            super(matricule, nom, prenom, salaireBase);
            this.prime = prime;
        }
        
        @Override
        public double calculerSalaire() {
            return salaireBase + prime;
        }
        
        public void afficherFicheManager() {
            afficherFiche();
            System.out.println("Prime : " + prime + " €");
        }
    }
    
    public static void main(String[] args) {
        Commercial commercial1 = new Commercial("COM001", "Dupont", "Jean", 2000.0, 50000.0, 0.05);
        Commercial commercial2 = new Commercial("COM002", "Martin", "Sophie", 2200.0, 60000.0, 0.05);
        
        Technicien technicien1 = new Technicien("TEC001", "Bernard", "Pierre", 2500.0, 10, 25.0);
        Technicien technicien2 = new Technicien("TEC002", "Dubois", "Marie", 2400.0, 8, 25.0);
        
        Manager manager1 = new Manager("MAN001", "Lefebvre", "Paul", 3500.0, 1000.0);
        
        System.out.println("=== FICHES PERSONNEL ===");
        System.out.println("\nCommercial 1 :");
        commercial1.afficherFicheCommercial();
        System.out.println("\nCommercial 2 :");
        commercial2.afficherFicheCommercial();
        System.out.println("\nTechnicien 1 :");
        technicien1.afficherFicheTechnicien();
        System.out.println("\nTechnicien 2 :");
        technicien2.afficherFicheTechnicien();
        System.out.println("\nManager 1 :");
        manager1.afficherFicheManager();
        
        Personnel[] personnel = {commercial1, commercial2, technicien1, technicien2, manager1};
        double masseSalariale = 0;
        for (Personnel p : personnel) {
            masseSalariale += p.calculerSalaire();
        }
        
        System.out.println("\n=== MASSE SALARIALE ===");
        System.out.println("Masse salariale totale : " + masseSalariale + " €");
    }
}

