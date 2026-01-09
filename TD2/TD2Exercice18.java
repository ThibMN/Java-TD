package TD2;
import java.util.ArrayList;
import java.util.Scanner;

public class TD2Exercice18 {
    private static ArrayList<Double> notes = new ArrayList<>();
    private static Scanner scanner = new Scanner(System.in);
    
    public static void main(String[] args) {
        int choix;
        do {
            afficherMenu();
            choix = scanner.nextInt();
            
            switch (choix) {
                case 1:
                    ajouterNote();
                    break;
                case 2:
                    supprimerNote();
                    break;
                case 3:
                    afficherNotes();
                    break;
                case 4:
                    calculerMoyenne();
                    break;
                case 5:
                    notesSuperieures();
                    break;
                case 6:
                    System.out.println("Au revoir !");
                    break;
                default:
                    System.out.println("Choix invalide");
            }
        } while (choix != 6);
        
        scanner.close();
    }
    
    private static void afficherMenu() {
        System.out.println("\n=== GESTION DES NOTES ===");
        System.out.println("1. Ajouter une note");
        System.out.println("2. Supprimer une note");
        System.out.println("3. Afficher toutes les notes");
        System.out.println("4. Calculer la moyenne");
        System.out.println("5. Afficher notes > moyenne");
        System.out.println("6. Quitter");
        System.out.print("Votre choix : ");
    }
    
    private static void ajouterNote() {
        System.out.print("Entrez une note : ");
        double note = scanner.nextDouble();
        notes.add(note);
        System.out.println("Note ajoutee");
    }
    
    private static void supprimerNote() {
        if (notes.isEmpty()) {
            System.out.println("Aucune note a supprimer");
            return;
        }
        System.out.print("Entrez l'index de la note a supprimer : ");
        int index = scanner.nextInt();
        if (index >= 0 && index < notes.size()) {
            notes.remove(index);
            System.out.println("Note supprimee");
        } else {
            System.out.println("Index invalide");
        }
    }
    
    private static void afficherNotes() {
        if (notes.isEmpty()) {
            System.out.println("Aucune note");
            return;
        }
        for (int i = 0; i < notes.size(); i++) {
            System.out.println("Note " + i + " : " + notes.get(i));
        }
    }
    
    private static void calculerMoyenne() {
        if (notes.isEmpty()) {
            System.out.println("Aucune note");
            return;
        }
        double somme = 0;
        for (double note : notes) {
            somme += note;
        }
        double moyenne = somme / notes.size();
        System.out.println("La moyenne est : " + moyenne);
    }
    
    private static void notesSuperieures() {
        if (notes.isEmpty()) {
            System.out.println("Aucune note");
            return;
        }
        double somme = 0;
        for (double note : notes) {
            somme += note;
        }
        double moyenne = somme / notes.size();
        
        System.out.println("Notes superieures a la moyenne (" + moyenne + ") :");
        for (int i = 0; i < notes.size(); i++) {
            if (notes.get(i) > moyenne) {
                System.out.println("Note " + i + " : " + notes.get(i));
            }
        }
    }
}

