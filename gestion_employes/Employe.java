package gestion_employes;

public class Employe {
    private String nom;
    private int age;
    private double salaire;
    private static int nombreEmployes = 0;
    
    public Employe(String nom, int age, double salaire) {
        this.nom = nom;
        this.age = age;
        this.salaire = salaire;
        nombreEmployes++;
    }
    
    public String getNom() {
        return nom;
    }
    
    public void setNom(String nom) {
        this.nom = nom;
    }
    
    public int getAge() {
        return age;
    }
    
    public void setAge(int age) {
        this.age = age;
    }
    
    public double getSalaire() {
        return salaire;
    }
    
    public void setSalaire(double salaire) {
        this.salaire = salaire;
    }
    
    public void AfficherDetails() {
        System.out.println("Nom : " + nom);
        System.out.println("Age : " + age);
        System.out.println("Salaire : " + salaire);
    }
    
    public static int getNombreEmployes() {
        return nombreEmployes;
    }
}

