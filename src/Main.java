import sun.lwawt.macosx.CSystemTray;

import java.util.Random;
import java.util.Scanner;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        Random rnd = new Random();
        String playAgain = "";
        boolean keepPlaying = false;
        int crapRoll;
        int rollA;
        int rollB;
        int rollC;
        int rollD;
        int crapRoll2;
        boolean didIt = false;

        System.out.println("Welcome to Craps!");

        do {

            rollA = rnd.nextInt(6) + 1;
            System.out.println("\nYour first roll was a " + rollA);

            rollB = rnd.nextInt(6) + 1;
            System.out.println("Your second roll was a " + rollB);

            crapRoll = rollA + rollB;
            System.out.println("\nYour total roll was " + crapRoll);

            if (crapRoll == 2 || crapRoll == 3 || crapRoll == 12) {
                System.out.println("\nCraps! You lose.");
            } else if (crapRoll == 7 || crapRoll == 11) {
                System.out.println("\nNatural! You win.");
            } else {
                System.out.println("\nTrying for a point. Roll until you hit your point again to win! Careful though, if you roll a 7 you lose!");

                do {
                    rollC = rnd.nextInt(6) + 1;
                    System.out.println("\nYour first roll is a " + rollC);
                    rollD = rnd.nextInt(6) + 1;
                    System.out.println("Your second roll is a " + rollD);
                    crapRoll2 = rollC + rollD;

                    if (crapRoll == crapRoll2)
                    {
                        System.out.println("You win! Congratulations, you rolled a " + crapRoll2 + " again before you rolled a 7.");
                        didIt = true;
                    }
                    else if (crapRoll2 == 7)
                    {
                        System.out.println("You rolled a 7 before you could match your point. You lose.");
                        didIt = true;
                    }
                    else
                    {
                        System.out.println("You rolled a " + crapRoll2 + " . Keep trying!");
                        didIt = false;
                    }
                }while(!didIt);

            }

            System.out.print("\nThat was fun! Do you want to play again? [Y/N]: ");
            playAgain = in.nextLine().toUpperCase();

            if (playAgain.equals("Y"))
            {
                keepPlaying = false;
            }
            else
            {
                System.out.println("\nThanks for playing!");
                keepPlaying = true;
            }

        }while (!keepPlaying);

    }
}