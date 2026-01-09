package TD3;

public class Exercice2 {
    public static class Voiture {
        String marque;
        String modele;
        int kilometrage;
        double prixLocationJour;
        
        public Voiture(String marque, String modele, int kilometrage, double prixLocationJour) {
            this.marque = marque;
            this.modele = modele;
            this.kilometrage = kilometrage;
            this.prixLocationJour = prixLocationJour;
        }
    }
    
    public static void main(String[] args) {
        Voiture voiture1 = new Voiture("Renault", "Clio", 45000, 35.50);
        Voiture voiture2 = new Voiture("Peugeot", "3008", 12000, 55.00);
        Voiture voiture3 = new Voiture("Citroën", "C3", 78000, 30.00);
        Voiture voiture4 = new Voiture("Toyota", "Yaris", 5000, 40.00);
        
        Voiture[] voitures = {voiture1, voiture2, voiture3, voiture4};
        
        System.out.println("Voitures avec kilometrage < 50000 km :");
        double prixTotal = 0;
        int nombreJours = 7;
        
        for (Voiture v : voitures) {
            if (v.kilometrage < 50000) {
                System.out.println(v.marque + " " + v.modele + " - " + v.kilometrage + " km - " + v.prixLocationJour + " €/jour");
                prixTotal += v.prixLocationJour * nombreJours;
            }
        }
        
        System.out.println("\nPrix total pour " + nombreJours + " jours : " + prixTotal + " €");
    }
}

