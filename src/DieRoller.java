import java.util.Random;
import java.util.Scanner;

public class DieRoller
{
    public static void main(String[] args)
    {
        Scanner input = new Scanner(System.in);
        Random rand = new Random();

        boolean keepPlaying = true;

        while (keepPlaying)
        {
            System.out.println("\nRoll\tDie1\tDie2\tDie3\tSum");
            System.out.println("----------------------------------------------------------");

            int rollCount = 0;
            boolean tripleFound = false;

            while (!tripleFound)
            {
                rollCount++;

                int die1 = rand.nextInt(6) + 1;  // random 1–6
                int die2 = rand.nextInt(6) + 1;
                int die3 = rand.nextInt(6) + 1;

                int sum = die1 + die2 + die3;

                System.out.printf("%4d\t%4d\t%4d\t%4d\t%4d\n", rollCount, die1, die2, die3, sum);

                // Check if all three dice are the same
                if (die1 == die2 && die2 == die3)
                {
                    tripleFound = true;
                    System.out.println("\n Triple rolled! (" + die1 + ", " + die2 + ", " + die3 + ")");
                }
            }

            // Ask user if they want to play again
            System.out.print("\nWould you like to roll again? (y/n): ");
            String choice = input.nextLine().trim().toLowerCase();
            if (!choice.equals("y"))
            {
                keepPlaying = false;
                System.out.println("Thanks for playing!");
            }
        }

        input.close();
    }
}
