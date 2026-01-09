package TD2;
public class TD2Exercice1 {
    public static void main(String[] args) {
        int niveauEtudes = 3;
        
        if (niveauEtudes >= 2) {
            System.out.println("Inscription validee – Niveau suffisant");
        } else {
            System.out.println("Inscription refusee – Niveau insuffisant");
        }
        
        System.out.println("\nTest avec niveauEtudes = 1 :");
        niveauEtudes = 1;
        if (niveauEtudes >= 2) {
            System.out.println("Inscription validee – Niveau suffisant");
        } else {
            System.out.println("Inscription refusee – Niveau insuffisant");
        }
        
        System.out.println("\nTest avec niveauEtudes = 4 :");
        niveauEtudes = 4;
        if (niveauEtudes >= 2) {
            System.out.println("Inscription validee – Niveau suffisant");
        } else {
            System.out.println("Inscription refusee – Niveau insuffisant");
        }
    }
}

