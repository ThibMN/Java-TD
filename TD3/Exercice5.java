package TD3;

public class Exercice5 {
    public static class ProduitElectronique {
        String reference;
        String nom;
        double prix;
        int stock;
        int garantieAnnees;
        
        public ProduitElectronique() {
            this.reference = "REF000";
            this.nom = "Produit generique";
            this.prix = 0.0;
            this.stock = 0;
            this.garantieAnnees = 1;
        }
        
        public ProduitElectronique(String reference, String nom, double prix, int stock, int garantieAnnees) {
            this.reference = reference;
            this.nom = nom;
            this.prix = prix;
            this.stock = stock;
            this.garantieAnnees = garantieAnnees;
        }
        
        public ProduitElectronique(String reference, String nom, double prix) {
            this.reference = reference;
            this.nom = nom;
            this.prix = prix;
            this.stock = 10;
            this.garantieAnnees = 2;
        }
        
        public ProduitElectronique(ProduitElectronique autre) {
            this.reference = autre.reference;
            this.nom = autre.nom;
            this.prix = autre.prix;
            this.stock = autre.stock;
            this.garantieAnnees = autre.garantieAnnees;
        }
        
        public void afficherInfos() {
            System.out.println("Reference : " + reference);
            System.out.println("Nom : " + nom);
            System.out.println("Prix : " + prix + " €");
            System.out.println("Stock : " + stock);
            System.out.println("Garantie : " + garantieAnnees + " an(s)");
        }
    }
    
    public static void main(String[] args) {
        System.out.println("Produit 1 (constructeur par defaut) :");
        ProduitElectronique produit1 = new ProduitElectronique();
        produit1.afficherInfos();
        
        System.out.println("\nProduit 2 (constructeur parametre complet) :");
        ProduitElectronique produit2 = new ProduitElectronique("REF001", "Smartphone", 599.99, 25, 2);
        produit2.afficherInfos();
        
        System.out.println("\nProduit 3 (constructeur parametre partiel) :");
        ProduitElectronique produit3 = new ProduitElectronique("REF002", "Tablette", 299.99);
        produit3.afficherInfos();
        
        System.out.println("\nProduit 4 (copie du produit 2) :");
        ProduitElectronique produit4 = new ProduitElectronique(produit2);
        produit4.stock = 50;
        produit4.afficherInfos();
        
        System.out.println("\nProduit 2 original (verification independance) :");
        produit2.afficherInfos();
    }
}

