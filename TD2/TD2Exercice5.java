package TD2;
public class TD2Exercice5 {
    public static void main(String[] args) {
        String codeProduit = "EL";
        String categorie = "";
        double tauxTVA = 0.0;
        
        switch (codeProduit) {
            case "AL":
                categorie = "Alimentation";
                tauxTVA = 0.055;
                break;
            case "EL":
                categorie = "Electronique";
                tauxTVA = 0.20;
                break;
            case "VT":
                categorie = "Vetements";
                tauxTVA = 0.20;
                break;
            case "MB":
                categorie = "Meubles";
                tauxTVA = 0.20;
                break;
            case "LV":
                categorie = "Livres";
                tauxTVA = 0.055;
                break;
            default:
                categorie = "Categorie inconnue";
        }
        
        System.out.println("Categorie : " + categorie);
        if (!categorie.equals("Categorie inconnue")) {
            System.out.println("Taux de TVA : " + (tauxTVA * 100) + "%");
        }
        
        String[] tests = {"AL", "EL", "XX"};
        for (String code : tests) {
            System.out.println("\nTest avec codeProduit = \"" + code + "\" :");
            categorie = "";
            tauxTVA = 0.0;
            switch (code) {
                case "AL":
                    categorie = "Alimentation";
                    tauxTVA = 0.055;
                    break;
                case "EL":
                    categorie = "Electronique";
                    tauxTVA = 0.20;
                    break;
                case "VT":
                    categorie = "Vetements";
                    tauxTVA = 0.20;
                    break;
                case "MB":
                    categorie = "Meubles";
                    tauxTVA = 0.20;
                    break;
                case "LV":
                    categorie = "Livres";
                    tauxTVA = 0.055;
                    break;
                default:
                    categorie = "Categorie inconnue";
            }
            System.out.println("Categorie : " + categorie);
            if (!categorie.equals("Categorie inconnue")) {
                System.out.println("Taux de TVA : " + (tauxTVA * 100) + "%");
            }
        }
    }
}

