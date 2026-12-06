import java.util.Random;
import java.util.Scanner;

public class RanNumGuessing {
    public static void main(String[] args){

        Random random = new Random();
        Scanner scanner = new Scanner(System.in);

        int guess = 0;
        int attempts = 0;
        int min = 1;
        int max = 100;
        int randnum = random.nextInt(min, max + 1);

        System.out.println("Welcome to number guessin game!");
        System.out.printf("Guess a number between %d and %d.\n", min, max);

        do{

            System.out.print("Enter a guess:  ");
            guess = scanner.nextInt();

            if(guess > randnum){
                System.out.println("TOO HIGH!");
            }else if(guess < randnum){
                System.out.println("TOO LOW!");
            }

            attempts++;

        }while(guess != randnum);

        System.out.println("You guessed the right number!");
        System.out.println("It took you " + attempts + " attempt/s.");

        scanner.close();
    }
}
