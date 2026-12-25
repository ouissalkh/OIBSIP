import java.util.Scanner;
import java.util.Random;
import java.util.List;
import java.util.ArrayList;

public class NumberGuessingGame {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        Random rand = new Random();
        int attempts = 0;      // nombre d'essais déjà faits
        int maxAttempts = 7;   // limite maximale

        int secret = rand.nextInt(100) + 1; // nombre entre 1 et 100
        int guess = 0;

        System.out.println("Devine le nombre entre 1 et 100");

        while (guess != secret && attempts < maxAttempts){
            System.out.print("Ton Choix : ");
            guess = scanner.nextInt();
            attempts++;

            if(guess < secret){
                System.out.println("Trop petit.");
            }else if(guess > secret){
                System.out.println("Trop Grand.");
            }else{
                System.out.println("Bravo tu as trouvé!");
            }
        }if (guess != secret) {
            System.out.println("Perdu ! Le nombre était : " + secret);
        }
    }

}