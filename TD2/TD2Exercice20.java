package TD2;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;

public class TD2Exercice20 {
    public static void main(String[] args) {
        ArrayList<Double> ventesQuotidiennes = new ArrayList<>(Arrays.asList(
            150.0, 200.0, 120.0, 300.0, 180.0, 220.0, 250.0,
            190.0, 280.0, 210.0, 160.0, 290.0, 230.0, 270.0
        ));
        
        System.out.println("=== ANALYSE DES VENTES ===\n");
        
        double venteTotale = 0;
        for (double vente : ventesQuotidiennes) {
            venteTotale += vente;
        }
        double venteMoyenne = venteTotale / ventesQuotidiennes.size();
        
        System.out.println("Vente totale : " + venteTotale + "€");
        System.out.println("Vente moyenne : " + String.format("%.2f", venteMoyenne) + "€");
        
        double venteMax = ventesQuotidiennes.get(0);
        int jourMax = 1;
        double venteMin = ventesQuotidiennes.get(0);
        int jourMin = 1;
        
        for (int i = 0; i < ventesQuotidiennes.size(); i++) {
            if (ventesQuotidiennes.get(i) > venteMax) {
                venteMax = ventesQuotidiennes.get(i);
                jourMax = i + 1;
            }
            if (ventesQuotidiennes.get(i) < venteMin) {
                venteMin = ventesQuotidiennes.get(i);
                jourMin = i + 1;
            }
        }
        
        System.out.println("Meilleure vente : " + venteMax + "€ (jour " + jourMax + ")");
        System.out.println("Pire vente : " + venteMin + "€ (jour " + jourMin + ")");
        
        int joursAuDessusMoyenne = 0;
        for (double vente : ventesQuotidiennes) {
            if (vente > venteMoyenne) {
                joursAuDessusMoyenne++;
            }
        }
        double pourcentagePerformants = (joursAuDessusMoyenne * 100.0) / ventesQuotidiennes.size();
        System.out.println("Jours > moyenne : " + joursAuDessusMoyenne + " (" + 
            String.format("%.2f", pourcentagePerformants) + "%)");
        
        double objectif = 250.0;
        int joursObjectifAtteint = 0;
        for (double vente : ventesQuotidiennes) {
            if (vente >= objectif) {
                joursObjectifAtteint++;
            }
        }
        double tauxAtteinte = (joursObjectifAtteint * 100.0) / ventesQuotidiennes.size();
        System.out.println("Objectif atteint : " + joursObjectifAtteint + " jours (" + 
            String.format("%.2f", tauxAtteinte) + "%)");
        
        ArrayList<Double> copie = new ArrayList<>(ventesQuotidiennes);
        Collections.sort(copie, Collections.reverseOrder());
        System.out.println("Top 3 des ventes : " + copie.get(0) + "€, " + 
            copie.get(1) + "€, " + copie.get(2) + "€");
        
        int tranche1 = 0, tranche2 = 0, tranche3 = 0, tranche4 = 0;
        for (double vente : ventesQuotidiennes) {
            if (vente <= 150) {
                tranche1++;
            } else if (vente <= 200) {
                tranche2++;
            } else if (vente <= 250) {
                tranche3++;
            } else {
                tranche4++;
            }
        }
        
        System.out.println("\nRepartition :");
        System.out.println("0-150€ : " + tranche1 + " jours");
        System.out.println("151-200€ : " + tranche2 + " jours");
        System.out.println("201-250€ : " + tranche3 + " jours");
        System.out.println(">250€ : " + tranche4 + " jours");
    }
}

