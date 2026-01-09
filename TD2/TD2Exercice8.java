package TD2;
import java.util.Scanner;

public class TD2Exercice8 {
    public static void main(String[] args) {
        int[] notes = {12, 15, 8, 18, 10, 14, 16};
        Scanner scanner = new Scanner(System.in);
        
        System.out.print("Entrez une note a rechercher : ");
        int noteRecherchee = scanner.nextInt();
        
        boolean trouve = false;
        int position = -1;
        
        for (int i = 0; i < notes.length; i++) {
            if (notes[i] == noteRecherchee) {
                trouve = true;
                position = i;
                break;
            }
        }
        
        if (trouve) {
            System.out.println("Note trouvee a la position : " + position);
        } else {
            System.out.println("Note non trouvee");
        }
        
        scanner.close();
    }
}

