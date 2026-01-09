package TD2;
public class TD2Exercice3 {
    public static void main(String[] args) {
        int choixMenu = 2;
        
        switch (choixMenu) {
            case 1:
                System.out.println("Consulter les statistiques");
                break;
            case 2:
                System.out.println("Exporter les donnees");
                break;
            case 3:
                System.out.println("Importer un fichier");
                break;
            case 4:
                System.out.println("Parametres");
                break;
            default:
                System.out.println("Erreur : option invalide");
        }
        
        int[] tests = {1, 3, 5, 10};
        for (int choix : tests) {
            System.out.println("\nTest avec choixMenu = " + choix + " :");
            switch (choix) {
                case 1:
                    System.out.println("Consulter les statistiques");
                    break;
                case 2:
                    System.out.println("Exporter les donnees");
                    break;
                case 3:
                    System.out.println("Importer un fichier");
                    break;
                case 4:
                    System.out.println("Parametres");
                    break;
                default:
                    System.out.println("Erreur : option invalide");
            }
        }
    }
}

