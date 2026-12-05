package jonjons;
import java.util.Scanner;
public class GuessGame {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String again = "y";
        while(again.equalsIgnoreCase("y")){
            int secret = (int) (Math.random() * 100) + 1;
            int tries = 0;
            int guess = 0;

            System.out.println("I'm thinking of a number from 1 to 100.");

            while(guess != secret){
                System.out.print("Your guess: ");
                guess = sc.nextInt();
                tries++;

                if(guess < secret){
                    System.out.println("Too low!");
                } else if(guess > secret){
                    System.out.println("Too high!");
                } else{
                    System.out.println("Correct! You got it in" + tries + "tries.");
                }
            }
            System.out.print("Play again? (y/n):");
            again = sc.next();
        }
        System.out.println("Thanks for playing!");
        sc.close();
    }
}
