public class TD1Exercice8 {
    public static void main(String[] args) {
        int minutes = 135;
        
        int heures = minutes / 60;
        int minutesRestantes = minutes % 60;
        
        System.out.println(minutes + " minutes = " + heures + " heures et " + minutesRestantes + " minutes");
    }
}

