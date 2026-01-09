package TD2;
import java.util.ArrayList;
import java.util.Scanner;

public class TD2Exercice19 {
    private static ArrayList<String> nomsProduits = new ArrayList<>();
    private static ArrayList<Integer> quantites = new ArrayList<>();
    private static ArrayList<Double> prix = new ArrayList<>();
    private static Scanner scanner = new Scanner(System.in);
    
    public static void main(String[] args) {
        int choix;
        do {
            afficherMenu();
            choix = scanner.nextInt();
            scanner.nextLine();
            
            switch (choix) {
                case 1:
                    ajouterProduit();
                    break;
                case 2:
                    afficherStock();
                    break;
                case 3:
                    rechercherProduit();
                    break;
                case 4:
                    mettreAJourQuantite();
                    break;
                case 5:
                    calculerValeurTotale();
                    break;
                case 6:
                    identifierRuptures();
                    break;
                case 7:
                    System.out.println("Au revoir !");
                    break;
                default:
                    System.out.println("Choix invalide");
            }
        } while (choix != 7);
        
        scanner.close();
    }
    
    private static void afficherMenu() {
        System.out.println("\n=== GESTION DE STOCK ===");
        System.out.println("1. Ajouter un produit");
        System.out.println("2. Afficher le stock complet");
        System.out.println("3. Rechercher un produit par nom");
        System.out.println("4. Mettre a jour la quantite");
        System.out.println("5. Calculer la valeur totale du stock");
        System.out.println("6. Identifier les produits en rupture");
        System.out.println("7. Quitter");
        System.out.print("Votre choix : ");
    }
    
    private static void ajouterProduit() {
        System.out.print("Nom du produit : ");
        String nom = scanner.nextLine();
        System.out.print("Quantite : ");
        int quantite = scanner.nextInt();
        System.out.print("Prix unitaire : ");
        double prixUnitaire = scanner.nextDouble();
        
        nomsProduits.add(nom);
        quantites.add(quantite);
        prix.add(prixUnitaire);
        
        System.out.println("Produit ajoute");
    }
    
    private static void afficherStock() {
        if (nomsProduits.isEmpty()) {
            System.out.println("Stock vide");
            return;
        }
        
        System.out.println("|  ID | Nom | Quantite | Prix unitaire | Valeur stock  |");
        System.out.println("| --- | --- | --- | --- | --- |");
        
        for (int i = 0; i < nomsProduits.size(); i++) {
            double valeurStock = quantites.get(i) * prix.get(i);
            System.out.printf("|  %d | %s | %d | %.2f | € %.2f  |%n", 
                i, nomsProduits.get(i), quantites.get(i), prix.get(i), valeurStock);
        }
    }
    
    private static void rechercherProduit() {
        System.out.print("Nom du produit a rechercher : ");
        String nomRecherche = scanner.nextLine();
        
        boolean trouve = false;
        for (int i = 0; i < nomsProduits.size(); i++) {
            if (nomsProduits.get(i).equals(nomRecherche)) {
                System.out.println("Produit trouve :");
                System.out.println("Index : " + i);
                System.out.println("Quantite : " + quantites.get(i));
                System.out.println("Prix : " + prix.get(i) + " €");
                trouve = true;
                break;
            }
        }
        
        if (!trouve) {
            System.out.println("Produit introuvable");
        }
    }
    
    private static void mettreAJourQuantite() {
        System.out.print("Index du produit : ");
        int index = scanner.nextInt();
        
        if (index >= 0 && index < nomsProduits.size()) {
            System.out.print("Nouvelle quantite : ");
            int nouvelleQuantite = scanner.nextInt();
            quantites.set(index, nouvelleQuantite);
            System.out.println("Quantite mise a jour");
        } else {
            System.out.println("Index invalide");
        }
    }
    
    private static void calculerValeurTotale() {
        double valeurTotale = 0;
        for (int i = 0; i < nomsProduits.size(); i++) {
            valeurTotale += quantites.get(i) * prix.get(i);
        }
        System.out.println("Valeur totale du stock : " + valeurTotale + " €");
    }
    
    private static void identifierRuptures() {
        boolean rupture = false;
        System.out.println("Produits en rupture :");
        for (int i = 0; i < nomsProduits.size(); i++) {
            if (quantites.get(i) == 0) {
                System.out.println("- " + nomsProduits.get(i) + " (Index : " + i + ")");
                rupture = true;
            }
        }
        if (!rupture) {
            System.out.println("Aucun produit en rupture");
        }
    }
}

