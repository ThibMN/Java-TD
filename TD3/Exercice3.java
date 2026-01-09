package TD3;

public class Exercice3 {
    public static class TableRestaurant {
        int numeroTable;
        int nombrePlaces;
        boolean estReservee;
        String nomClient;
        
        public TableRestaurant(int numeroTable, int nombrePlaces, boolean estReservee, String nomClient) {
            this.numeroTable = numeroTable;
            this.nombrePlaces = nombrePlaces;
            this.estReservee = estReservee;
            this.nomClient = nomClient;
        }
    }
    
    public static void main(String[] args) {
        TableRestaurant table1 = new TableRestaurant(1, 2, false, "");
        TableRestaurant table2 = new TableRestaurant(2, 4, true, "Dupont");
        TableRestaurant table3 = new TableRestaurant(3, 6, false, "");
        TableRestaurant table4 = new TableRestaurant(4, 2, true, "Martin");
        TableRestaurant table5 = new TableRestaurant(5, 8, false, "");
        
        TableRestaurant[] tables = {table1, table2, table3, table4, table5};
        
        System.out.println("Tables disponibles :");
        int totalPlaces = 0;
        
        for (TableRestaurant t : tables) {
            if (!t.estReservee) {
                System.out.println("Table " + t.numeroTable + " - " + t.nombrePlaces + " places");
                totalPlaces += t.nombrePlaces;
            }
        }
        
        System.out.println("\nNombre total de places disponibles : " + totalPlaces);
    }
}

