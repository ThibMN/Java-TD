package gestion_employes;

public class MainEmploye {
    public static void main(String[] args) {
        System.out.println("Nombre d'employes crees : " + Employe.getNombreEmployes());
        
        Employe employe1 = new Employe("Dupont", 30, 3500.0);
        System.out.println("Nombre d'employes crees : " + Employe.getNombreEmployes());
        
        Employe employe2 = new Employe("Martin", 25, 2800.0);
        System.out.println("Nombre d'employes crees : " + Employe.getNombreEmployes());
        
        System.out.println("\nDetails de l'employe 1 :");
        employe1.AfficherDetails();
        
        System.out.println("\nDetails de l'employe 2 :");
        employe2.AfficherDetails();
        
        System.out.println("\nModification du salaire de l'employe 1 :");
        employe1.setSalaire(4000.0);
        employe1.AfficherDetails();
    }
}

