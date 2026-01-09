package TD3;

public class Exercice1 {
    public static class Livre {
        String titre;
        String auteur;
        int anneePublication;
        boolean disponible;
        
        public Livre(String titre, String auteur, int anneePublication, boolean disponible) {
            this.titre = titre;
            this.auteur = auteur;
            this.anneePublication = anneePublication;
            this.disponible = disponible;
        }
    }
    
    public static void main(String[] args) {
        Livre livre1 = new Livre("Le Petit Prince", "Antoine de Saint-Exupéry", 1943, true);
        Livre livre2 = new Livre("1984", "George Orwell", 1949, false);
        Livre livre3 = new Livre("L'Étranger", "Albert Camus", 1942, true);
        
        System.out.println(livre1.titre + " par " + livre1.auteur + " (" + livre1.anneePublication + ") - Disponible : " + livre1.disponible);
        System.out.println(livre2.titre + " par " + livre2.auteur + " (" + livre2.anneePublication + ") - Disponible : " + livre2.disponible);
        System.out.println(livre3.titre + " par " + livre3.auteur + " (" + livre3.anneePublication + ") - Disponible : " + livre3.disponible);
    }
}

