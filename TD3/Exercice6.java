package TD3;

public class Exercice6 {
    public static class ReservationHotel {
        private String numeroReservation;
        private String nomClient;
        private int nombreNuits;
        private double prixParNuit;
        
        public ReservationHotel(String numeroReservation, String nomClient, int nombreNuits, double prixParNuit) {
            this.numeroReservation = numeroReservation;
            this.nomClient = nomClient;
            this.nombreNuits = nombreNuits;
            this.prixParNuit = prixParNuit;
        }
        
        public String getNumeroReservation() {
            return numeroReservation;
        }
        
        public String getNomClient() {
            return nomClient;
        }
        
        public int getNombreNuits() {
            return nombreNuits;
        }
        
        public double getPrixParNuit() {
            return prixParNuit;
        }
        
        public void setNombreNuits(int nuits) {
            if (nuits >= 1 && nuits <= 30) {
                this.nombreNuits = nuits;
                System.out.println("Nombre de nuits modifie : " + nuits);
            } else {
                System.out.println("Erreur : Le nombre de nuits doit etre entre 1 et 30");
            }
        }
        
        public void setPrixParNuit(double prix) {
            if (prix >= 50.0 && prix <= 1000.0) {
                this.prixParNuit = prix;
                System.out.println("Prix par nuit modifie : " + prix);
            } else {
                System.out.println("Erreur : Le prix par nuit doit etre entre 50.0 et 1000.0");
            }
        }
        
        public double calculerCoutTotal() {
            return nombreNuits * prixParNuit;
        }
    }
    
    public static void main(String[] args) {
        ReservationHotel reservation = new ReservationHotel("RES2025001", "Marie Dubois", 3, 120.00);
        
        System.out.println("Cout total initial : " + reservation.calculerCoutTotal() + " €");
        
        System.out.println("\nTentative de modification du nombre de nuits a 35 :");
        reservation.setNombreNuits(35);
        
        System.out.println("\nModification du nombre de nuits a 5 :");
        reservation.setNombreNuits(5);
        
        System.out.println("\nNouveau cout total : " + reservation.calculerCoutTotal() + " €");
    }
}

