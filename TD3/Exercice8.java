package TD3;

public class Exercice8 {
    public static class Vehicule {
        protected String immatriculation;
        protected String marque;
        protected int annee;
        
        public Vehicule(String immatriculation, String marque, int annee) {
            this.immatriculation = immatriculation;
            this.marque = marque;
            this.annee = annee;
        }
        
        public void afficherInfos() {
            System.out.println("Immatriculation : " + immatriculation);
            System.out.println("Marque : " + marque);
            System.out.println("Annee : " + annee);
        }
    }
    
    public static class Camion extends Vehicule {
        private int chargeMaximale;
        
        public Camion(String immatriculation, String marque, int annee, int chargeMaximale) {
            super(immatriculation, marque, annee);
            this.chargeMaximale = chargeMaximale;
        }
        
        public void afficherInfosCamion() {
            afficherInfos();
            System.out.println("Charge maximale : " + chargeMaximale + " kg");
        }
    }
    
    public static class Moto extends Vehicule {
        private int cylindree;
        
        public Moto(String immatriculation, String marque, int annee, int cylindree) {
            super(immatriculation, marque, annee);
            this.cylindree = cylindree;
        }
        
        public void afficherInfosMoto() {
            afficherInfos();
            System.out.println("Cylindree : " + cylindree + " cm³");
        }
    }
    
    public static void main(String[] args) {
        Camion camion1 = new Camion("AB-123-CD", "Mercedes", 2020, 15000);
        Camion camion2 = new Camion("EF-456-GH", "Volvo", 2022, 20000);
        
        Moto moto1 = new Moto("IJ-789-KL", "Yamaha", 2021, 600);
        Moto moto2 = new Moto("MN-012-OP", "Honda", 2023, 750);
        
        System.out.println("=== CAMIONS ===");
        System.out.println("\nCamion 1 :");
        camion1.afficherInfosCamion();
        System.out.println("\nCamion 2 :");
        camion2.afficherInfosCamion();
        
        System.out.println("\n=== MOTOS ===");
        System.out.println("\nMoto 1 :");
        moto1.afficherInfosMoto();
        System.out.println("\nMoto 2 :");
        moto2.afficherInfosMoto();
    }
}

