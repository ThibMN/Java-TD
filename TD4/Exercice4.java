package TD4;

public class Exercice4 {
    public static abstract class Equipement {
        protected String reference;
        protected String emplacement;
        protected boolean enService;
        
        public Equipement(String reference, String emplacement, boolean enService) {
            this.reference = reference;
            this.emplacement = emplacement;
            this.enService = enService;
        }
        
        public abstract void effectuerMaintenance();
        
        public void afficherEtat() {
            System.out.println("Reference : " + reference);
            System.out.println("Emplacement : " + emplacement);
            System.out.println("En service : " + (enService ? "Oui" : "Non"));
        }
    }
    
    public static class Ordinateur extends Equipement {
        private String systemeExploitation;
        
        public Ordinateur(String reference, String emplacement, boolean enService, String systemeExploitation) {
            super(reference, emplacement, enService);
            this.systemeExploitation = systemeExploitation;
        }
        
        @Override
        public void effectuerMaintenance() {
            System.out.println("Maintenance ordinateur : Nettoyage des fichiers temporaires, verification antivirus, mise a jour systeme");
        }
        
        public void redemarrer() {
            System.out.println("Redemarrage de l'ordinateur en cours...");
        }
    }
    
    public static class Imprimante extends Equipement {
        private int niveauEncre;
        
        public Imprimante(String reference, String emplacement, boolean enService, int niveauEncre) {
            super(reference, emplacement, enService);
            this.niveauEncre = niveauEncre;
        }
        
        @Override
        public void effectuerMaintenance() {
            System.out.println("Maintenance imprimante : Nettoyage des tetes d'impression, verification des cartouches, test d'impression");
        }
        
        public void remplacerCartouche() {
            System.out.println("Remplacement de la cartouche d'encre...");
            niveauEncre = 100;
        }
    }
    
    public static class Serveur extends Equipement {
        private int nombreCPU;
        
        public Serveur(String reference, String emplacement, boolean enService, int nombreCPU) {
            super(reference, emplacement, enService);
            this.nombreCPU = nombreCPU;
        }
        
        @Override
        public void effectuerMaintenance() {
            System.out.println("Maintenance serveur : Verification des logs, controle de temperature, test des disques, verification de la securite");
        }
        
        public void sauvegarder() {
            System.out.println("Sauvegarde des donnees du serveur en cours...");
        }
    }
    
    public static class GestionParc {
        public static void diagnostiquerEquipement(Equipement eq) {
            System.out.println("=== DIAGNOSTIC EQUIPEMENT ===");
            eq.afficherEtat();
            eq.effectuerMaintenance();
            
            if (eq instanceof Ordinateur) {
                Ordinateur ord = (Ordinateur) eq;
                System.out.println("Systeme d'exploitation : " + ord.systemeExploitation);
                ord.redemarrer();
            } else if (eq instanceof Imprimante) {
                Imprimante imp = (Imprimante) eq;
                System.out.println("Niveau d'encre : " + imp.niveauEncre + "%");
                if (imp.niveauEncre < 20) {
                    imp.remplacerCartouche();
                }
            } else if (eq instanceof Serveur) {
                Serveur serv = (Serveur) eq;
                System.out.println("Nombre de CPUs : " + serv.nombreCPU);
                serv.sauvegarder();
            }
            System.out.println();
        }
    }
    
    public static class TestParc {
        public static void main(String[] args) {
            Equipement[] equipements = {
                new Ordinateur("ORD001", "Bureau 101", true, "Windows 11"),
                new Imprimante("IMP001", "Bureau 102", true, 15),
                new Serveur("SRV001", "Salle serveurs", true, 16),
                new Ordinateur("ORD002", "Bureau 201", false, "Linux Ubuntu"),
                new Imprimante("IMP002", "Bureau 202", true, 85),
                new Serveur("SRV002", "Salle serveurs", true, 32),
                new Ordinateur("ORD003", "Bureau 301", true, "macOS")
            };
            
            for (Equipement eq : equipements) {
                GestionParc.diagnostiquerEquipement(eq);
            }
            
            int nbOrdinateurs = 0;
            int nbImprimantes = 0;
            int nbServeurs = 0;
            
            for (Equipement eq : equipements) {
                if (eq instanceof Ordinateur) {
                    nbOrdinateurs++;
                } else if (eq instanceof Imprimante) {
                    nbImprimantes++;
                } else if (eq instanceof Serveur) {
                    nbServeurs++;
                }
            }
            
            System.out.println("=== STATISTIQUES FINALES ===");
            System.out.println("Nombre d'ordinateurs : " + nbOrdinateurs);
            System.out.println("Nombre d'imprimantes : " + nbImprimantes);
            System.out.println("Nombre de serveurs : " + nbServeurs);
            System.out.println("Total d'equipements : " + equipements.length);
        }
    }
}

