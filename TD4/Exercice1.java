package TD4;

public class Exercice1 {
    public static abstract class InstrumentMusique {
        protected String nom;
        protected String type;
        protected double prix;
        
        public InstrumentMusique(String nom, String type, double prix) {
            this.nom = nom;
            this.type = type;
            this.prix = prix;
        }
        
        public abstract void jouer();
        public abstract void accorder();
        
        public void afficherInfo() {
            System.out.println("Nom : " + nom);
            System.out.println("Type : " + type);
            System.out.println("Prix HT : " + prix + " €");
        }
        
        public double calculerPrixAvecTVA() {
            return prix * 1.20;
        }
    }
    
    public static class Guitare extends InstrumentMusique {
        private int nombreCordes;
        
        public Guitare(String nom, String type, double prix, int nombreCordes) {
            super(nom, type, prix);
            this.nombreCordes = nombreCordes;
        }
        
        @Override
        public void jouer() {
            System.out.println("🎸 Strum strum strum... Son de guitare");
        }
        
        @Override
        public void accorder() {
            System.out.println("Accordage : Ajuster chaque corde (Mi-La-Ré-Sol-Si-Mi)");
        }
    }
    
    public static class Piano extends InstrumentMusique {
        private int nombreTouches;
        
        public Piano(String nom, String type, double prix, int nombreTouches) {
            super(nom, type, prix);
            this.nombreTouches = nombreTouches;
        }
        
        @Override
        public void jouer() {
            System.out.println("🎹 Do ré mi fa sol la si do... Son de piano");
        }
        
        @Override
        public void accorder() {
            System.out.println("Accordage : Operation professionnelle requise - faire appel a un accordeur");
        }
    }
    
    public static class Batterie extends InstrumentMusique {
        private int nombreFuts;
        
        public Batterie(String nom, String type, double prix, int nombreFuts) {
            super(nom, type, prix);
            this.nombreFuts = nombreFuts;
        }
        
        @Override
        public void jouer() {
            System.out.println("🥁 Boom boom tchak... Son de batterie");
        }
        
        @Override
        public void accorder() {
            System.out.println("Accordage : Ajuster la tension des peaux de chaque fut");
        }
    }
    
    public static class TestInstruments {
        public static void main(String[] args) {
            InstrumentMusique[] instruments = {
                new Guitare("Guitare Classique", "Cordes", 250.0, 6),
                new Piano("Piano a queue", "Vent", 5000.0, 88),
                new Batterie("Batterie Acoustique", "Percussion", 800.0, 5),
                new Guitare("Guitare Electrique", "Cordes", 450.0, 6)
            };
            
            for (InstrumentMusique instrument : instruments) {
                System.out.println("=== " + instrument.nom + " ===");
                instrument.afficherInfo();
                System.out.println("Prix TTC : " + instrument.calculerPrixAvecTVA() + " €");
                instrument.jouer();
                instrument.accorder();
                System.out.println();
            }
        }
    }
}

