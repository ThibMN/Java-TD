package TD4;

public class Exercice2 {
    public interface Rechargeable {
        void recharger();
        int getNiveauBatterie();
        void afficherBatterie();
    }
    
    public interface Portable {
        double getPoids();
        void afficherPortabilite();
    }
    
    public interface Connecte {
        void connecterWifi(String reseau);
        void deconnecter();
        boolean estConnecte();
    }
    
    public static abstract class AppareilElectronique {
        protected String marque;
        protected String modele;
        protected double prix;
        
        public AppareilElectronique(String marque, String modele, double prix) {
            this.marque = marque;
            this.modele = modele;
            this.prix = prix;
        }
        
        public abstract void allumer();
        
        public void afficherCaracteristiques() {
            System.out.println("Marque : " + marque);
            System.out.println("Modele : " + modele);
            System.out.println("Prix : " + prix + " €");
        }
    }
    
    public static class Smartphone extends AppareilElectronique implements Rechargeable, Portable, Connecte {
        private int niveauBatterie;
        private double poids;
        private boolean wifiActif;
        private String nomReseauWifi;
        
        public Smartphone(String marque, String modele, double prix, int niveauBatterie, double poids) {
            super(marque, modele, prix);
            this.niveauBatterie = niveauBatterie;
            this.poids = poids;
            this.wifiActif = false;
            this.nomReseauWifi = "";
        }
        
        @Override
        public void allumer() {
            System.out.println("Smartphone allume - Ecran tactile active");
        }
        
        @Override
        public void recharger() {
            niveauBatterie = 100;
            System.out.println("Smartphone recharge - Batterie a 100%");
        }
        
        @Override
        public int getNiveauBatterie() {
            return niveauBatterie;
        }
        
        @Override
        public void afficherBatterie() {
            System.out.println("Niveau de batterie : " + niveauBatterie + "%");
        }
        
        @Override
        public double getPoids() {
            return poids;
        }
        
        @Override
        public void afficherPortabilite() {
            System.out.println("Poids : " + poids + " kg - Tres portable");
        }
        
        @Override
        public void connecterWifi(String reseau) {
            wifiActif = true;
            nomReseauWifi = reseau;
            System.out.println("Smartphone connecte au WiFi : " + reseau);
        }
        
        @Override
        public void deconnecter() {
            wifiActif = false;
            nomReseauWifi = "";
            System.out.println("Smartphone deconnecte du WiFi");
        }
        
        @Override
        public boolean estConnecte() {
            return wifiActif;
        }
    }
    
    public static class OrdinateurPortable extends AppareilElectronique implements Rechargeable, Portable, Connecte {
        private int niveauBatterie;
        private double poids;
        private boolean wifiActif;
        private String nomReseauWifi;
        
        public OrdinateurPortable(String marque, String modele, double prix, int niveauBatterie, double poids) {
            super(marque, modele, prix);
            this.niveauBatterie = niveauBatterie;
            this.poids = poids;
            this.wifiActif = false;
            this.nomReseauWifi = "";
        }
        
        @Override
        public void allumer() {
            System.out.println("Ordinateur portable allume - Systeme d'exploitation en cours de demarrage");
        }
        
        @Override
        public void recharger() {
            niveauBatterie = 100;
            System.out.println("Ordinateur portable recharge - Batterie a 100%");
        }
        
        @Override
        public int getNiveauBatterie() {
            return niveauBatterie;
        }
        
        @Override
        public void afficherBatterie() {
            System.out.println("Niveau de batterie : " + niveauBatterie + "%");
        }
        
        @Override
        public double getPoids() {
            return poids;
        }
        
        @Override
        public void afficherPortabilite() {
            System.out.println("Poids : " + poids + " kg - Portable mais plus lourd qu'un smartphone");
        }
        
        @Override
        public void connecterWifi(String reseau) {
            wifiActif = true;
            nomReseauWifi = reseau;
            System.out.println("Ordinateur portable connecte au WiFi : " + reseau);
        }
        
        @Override
        public void deconnecter() {
            wifiActif = false;
            nomReseauWifi = "";
            System.out.println("Ordinateur portable deconnecte du WiFi");
        }
        
        @Override
        public boolean estConnecte() {
            return wifiActif;
        }
    }
    
    public static class Tablette extends AppareilElectronique implements Rechargeable, Portable {
        private int niveauBatterie;
        private double poids;
        
        public Tablette(String marque, String modele, double prix, int niveauBatterie, double poids) {
            super(marque, modele, prix);
            this.niveauBatterie = niveauBatterie;
            this.poids = poids;
        }
        
        @Override
        public void allumer() {
            System.out.println("Tablette allumee - Interface tactile activee");
        }
        
        @Override
        public void recharger() {
            niveauBatterie = 100;
            System.out.println("Tablette rechargee - Batterie a 100%");
        }
        
        @Override
        public int getNiveauBatterie() {
            return niveauBatterie;
        }
        
        @Override
        public void afficherBatterie() {
            System.out.println("Niveau de batterie : " + niveauBatterie + "%");
        }
        
        @Override
        public double getPoids() {
            return poids;
        }
        
        @Override
        public void afficherPortabilite() {
            System.out.println("Poids : " + poids + " kg - Portable, intermediaire entre smartphone et ordinateur");
        }
    }
    
    public static class TestAppareils {
        public static void cycleRecharge(Rechargeable appareil) {
            System.out.println("=== Cycle de recharge ===");
            appareil.afficherBatterie();
            appareil.recharger();
            appareil.afficherBatterie();
            System.out.println();
        }
        
        public static void main(String[] args) {
            Smartphone smartphone = new Smartphone("Samsung", "Galaxy S21", 800.0, 45, 0.17);
            OrdinateurPortable ordinateur = new OrdinateurPortable("Dell", "XPS 13", 1200.0, 30, 1.3);
            Tablette tablette = new Tablette("Apple", "iPad Air", 600.0, 60, 0.46);
            
            System.out.println("=== SMARTPHONE ===");
            smartphone.afficherCaracteristiques();
            smartphone.allumer();
            smartphone.afficherBatterie();
            smartphone.recharger();
            smartphone.afficherPortabilite();
            smartphone.connecterWifi("ReseauMaison");
            System.out.println("WiFi connecte : " + smartphone.estConnecte());
            System.out.println();
            
            System.out.println("=== ORDINATEUR PORTABLE ===");
            ordinateur.afficherCaracteristiques();
            ordinateur.allumer();
            ordinateur.afficherBatterie();
            ordinateur.recharger();
            ordinateur.afficherPortabilite();
            ordinateur.connecterWifi("ReseauBureau");
            System.out.println("WiFi connecte : " + ordinateur.estConnecte());
            System.out.println();
            
            System.out.println("=== TABLETTE ===");
            tablette.afficherCaracteristiques();
            tablette.allumer();
            tablette.afficherBatterie();
            tablette.recharger();
            tablette.afficherPortabilite();
            System.out.println();
            
            System.out.println("=== CYCLES DE RECHARGE ===");
            cycleRecharge(smartphone);
            cycleRecharge(ordinateur);
            cycleRecharge(tablette);
        }
    }
}

