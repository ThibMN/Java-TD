package TD2;
public class TD2Exercice4 {
    public static void main(String[] args) {
        int ancienneteEmploi = 4;
        double revenuMensuel = 2800.0;
        boolean incidentsPayement = false;
        
        if (ancienneteEmploi >= 2 && revenuMensuel >= 2500 && !incidentsPayement) {
            System.out.println("Pret accorde – Profil valide");
        } else {
            System.out.println("Pret refuse – Criteres non satisfaits");
            if (ancienneteEmploi < 2) {
                System.out.println("Anciennete insuffisante");
            }
            if (revenuMensuel < 2500) {
                System.out.println("Revenu insuffisant");
            }
            if (incidentsPayement) {
                System.out.println("Incidents de paiement");
            }
        }
        
        System.out.println("\nProfil 1 : anciennete=1, revenu=3000, incidents=false");
        ancienneteEmploi = 1;
        revenuMensuel = 3000.0;
        incidentsPayement = false;
        if (ancienneteEmploi >= 2 && revenuMensuel >= 2500 && !incidentsPayement) {
            System.out.println("Pret accorde – Profil valide");
        } else {
            System.out.println("Pret refuse – Criteres non satisfaits");
            if (ancienneteEmploi < 2) {
                System.out.println("Anciennete insuffisante");
            }
            if (revenuMensuel < 2500) {
                System.out.println("Revenu insuffisant");
            }
            if (incidentsPayement) {
                System.out.println("Incidents de paiement");
            }
        }
        
        System.out.println("\nProfil 2 : anciennete=5, revenu=2200, incidents=false");
        ancienneteEmploi = 5;
        revenuMensuel = 2200.0;
        incidentsPayement = false;
        if (ancienneteEmploi >= 2 && revenuMensuel >= 2500 && !incidentsPayement) {
            System.out.println("Pret accorde – Profil valide");
        } else {
            System.out.println("Pret refuse – Criteres non satisfaits");
            if (ancienneteEmploi < 2) {
                System.out.println("Anciennete insuffisante");
            }
            if (revenuMensuel < 2500) {
                System.out.println("Revenu insuffisant");
            }
            if (incidentsPayement) {
                System.out.println("Incidents de paiement");
            }
        }
        
        System.out.println("\nProfil 3 : anciennete=3, revenu=3500, incidents=true");
        ancienneteEmploi = 3;
        revenuMensuel = 3500.0;
        incidentsPayement = true;
        if (ancienneteEmploi >= 2 && revenuMensuel >= 2500 && !incidentsPayement) {
            System.out.println("Pret accorde – Profil valide");
        } else {
            System.out.println("Pret refuse – Criteres non satisfaits");
            if (ancienneteEmploi < 2) {
                System.out.println("Anciennete insuffisante");
            }
            if (revenuMensuel < 2500) {
                System.out.println("Revenu insuffisant");
            }
            if (incidentsPayement) {
                System.out.println("Incidents de paiement");
            }
        }
    }
}

