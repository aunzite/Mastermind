/*
Name: Shakir V., Aun Ali
Date: May 14, 2025
Purpose: Generate a code that allows for the program to store and display user input as well as the game itself
*/

//imports 
import java.util.*;


public class Main {
    public static void main(String[] args) {

      Scanner input = new Scanner (System.in);

      //Variables
      int option, trial = 1;
      String mode, code, username, guess;

      //Asks user for name
      System.out.print("\nEnter your username: ");
      username = input.nextLine();
      

      //Loop program if the user doesn't choose option 3 
      do{

        //prints out menu
        System.out.print("\n||WELCOME TO MASTERMIND||\n\n1. Play\n2. How to\n3. Exit\n\nEnter an option: ");
        option = 0;
        
        //error check
        do{
          try{
            option = input.nextInt();
            if (option < 1 || option > 3){
              System.out.print("\nInvalid option. Try again: ");
            }
          }
          catch (InputMismatchException e){
            System.out.print("\nInvalid option. Please enter a number(1/2/3): ");
            input.next();
          }
        }while(option < 1 || option > 3);

        //If statements for each given option
        if (option == 1){

          //user chooses difficulty
          System.out.print("\nEnter difficulty (Easy/Hard): ");
          mode = input.next();

          //Error check difficulty
          while (!(mode.equalsIgnoreCase("Easy") || mode.equalsIgnoreCase("Hard"))){
            System.out.print("\nError. Please enter a valid difficulty (Easy/Hard): ");
            mode = input.next();
          }

          
          
          //Create a game object
          Board game = new Board (mode, username);

          //obtains the code as a string
          code = game.getCodeComb();

          //Error check the code and give them 10 trials
          do{
            System.out.print("\nPlease enter your guess for attempt #"+(trial)+":");
            guess = input.next();
            guess = guess.toUpperCase();
            trial++;

            while (!game.validCode(guess)){
              System.out.print("\nInvalid. Please enter 5 characters and enter a valid colour: ");
              guess = input.next();
            }
          }while(game.grid(guess));
          
        }

        //Print out the how to if they choose option 2
        else if (option == 2){
          System.out.println("\nRed: \u001B[31mR\u001B[0m | Green: \u001B[32mG\u001B[0m | Blue: \u001B[34mB\u001B[0m | Black: \u001B[30mK\u001B[0m | White: \u001B[37mW\u001B[0m | Pink: \u001B[38;5;201mP\u001B[0m | Yellow: \u001B[33mY\u001B[0m | Violet: \u001B[35mV\u001B[0m\n\nThe program generates a sequence of 5 colours. After each guess the sequence is added to the trial grid. Guess must be 5 characters long. You must guess the randomely generated colour sequence within 10 tries.\n\nO to indicate correct colour and wrong position\n\n- to indicate correct colour and wrong position\n\nX to indicate wrong colour.");
        }
        
      } while (option!=3); //exit if option 3 is chosen

      //Print out a goodbye message
      System.out.print("\nThanks for Playing!");
    }
}