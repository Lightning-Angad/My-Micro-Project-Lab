import java.util.Random;
import java.util.Scanner;

public class NumberGuess {
    @SuppressWarnings("ConvertToTryWithResources")
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        Random random = new Random();

        System.out.print ("Enter the Minimum Range: ");
        int min = sc.nextInt();
        System.out.print ("Enter the Maximum Range: ");
        int max = sc.nextInt();

        int randomNo = random.nextInt(min, max+1);
        int guess;

        int i = 0;
        do {
            System.out.print ("\nEnter Your Guess: ");
            guess = sc.nextInt();

            if (randomNo == guess) {
                System.out.printf ("\n%d == %d - You Guess it Correctly !", randomNo, guess);
            }
            else if (randomNo > guess) {
                System.err.println ("Make Your Guess Higher !");
            }
            else if (randomNo < guess) {
                System.err.println ("Make Your Guess Lower !");
            }
            i++; 
            } while (guess != randomNo);
        
        sc.close();
    }
}