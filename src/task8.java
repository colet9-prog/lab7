import java.util.Scanner;
import java.util.Random;


public class task8 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        Random rand = new Random();
        String playAgain;

        do {
            int die1 = 0;
            int die2 = 0;
            int die3 = 0;
            int rollCounter = 0;

            System.out.printf("%-15s %-15s %-15s %-15s %-15s\n", "Roll", "Die1", "Die2", "Die3", "Sum");
            System.out.println("---------------------------------------------------------------------------");

            do {
                rollCounter++;

                die1 = rand.nextInt(6) + 1;
                die2 = rand.nextInt(6) + 1;
                die3 = rand.nextInt(6) + 1;

                int sum = die1 + die2 + die3;

                System.out.printf("%-15d %-15d %-15d %-15d %-15d\n", rollCounter, die1, die2, die3, sum);

            } while (!(die1 == die2 && die2 == die3));

            System.out.println("\nYou got a triple! It took " + rollCounter + " rolls.");

            System.out.print("\nDo you want to play again? (Y/N): ");
            playAgain = scanner.nextLine();

        } while (playAgain.equalsIgnoreCase("Y"));

        System.out.println("\nThank you for playing!");
        scanner.close();

    }
}
