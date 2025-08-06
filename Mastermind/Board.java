/*
Name: Shakir V., Aun Ali
Date: May 14, 2025
Purpose: Generate a code that allows for the program to randomly generate colours for the user to guess and updates+prints the grid
*/
//*************************************************************************************************************************\\

public class Board{

//*************************************************************************************************************************\\
  
  //Attributes
  private final char [] colours = {'R', 'G', 'B', 'K', 'W', 'P', 'V', 'Y'};
  private char [] code  = new char [5];;
  private String [][] grid = new String [10][2];;
  private String mode;
  private int trial;
  private int dupes;
  private String contains = "RGBKWPYV";
  private String codeComb = "";
  private Player player;
  private boolean valid;
  private boolean usedCode [] = new boolean [5];
  private boolean usedGuess [] = new boolean [5];
  private boolean run;

//*************************************************************************************************************************\\
  
  //Overriding Constructor
  public Board (){

    //default values
    this.mode = "Easy";
    generateGrid();
    generateCode();
    player = new Player();
  }

  //Overloading Constructor
  public Board (String mode, String name){

    //if user selects valid option then use it
    if (mode.equalsIgnoreCase("easy") || mode.equalsIgnoreCase("hard")){
      this.mode = mode;
    }

    //if not default to easy
    else{
      this.mode = "Easy";
    }
    
    //generates the grid
    generateGrid();
    generateCode();

    //create new player object with name
    player = new Player(name);
  }
  
//*************************************************************************************************************************\\

  //Getters
  //returns the secret code as a string
  public String getCodeComb(){
    return this.codeComb;
  }

//*************************************************************************************************************************\\

  //Checks if user got the answer right, close, or wrong and updates the grid with that info
  public boolean grid(String guess){

    //ERROR CHECK
    System.out.println("\nThe code is: " + codeComb + ".\n");

    //only runs if the user is under 10 trials or has won the game
    if(!(trial >= 10 && this.grid [this.trial-1][1].equalsIgnoreCase("OOOOO"))){

      //formats the guess
      guess = guess.toUpperCase().trim();

      //fills the two arrays to false
      for (int x=0; x<5; x++){
        usedCode[x] = false;
        usedGuess[x] = false;
      }

      //creates a temp storing variable for easy access
      String key = "XXXXX";
      
      //for 5 times, see if the current position letter is equal to that position in the code
      for (int x=0; x<5;x++){

         if(guess.charAt(x) == this.code[x]){

            //replaces the current position in the feedback area with an O
            key = key.substring(0, x) + "O" + key.substring(x + 1);

            //keeps track of which letters got an O
            usedCode[x] = true;
            usedGuess[x] = true;
          }
      }

      //for 5 times and for every letter that didn't have an O
      for (int x=0; x<5;x++){
        if (!usedGuess[x]){

          
          run = true;
          for (int y=0;y<5;y++){

            //checks if we didnt use any letters of the code
            //checks if any letters of our guess is equal to those remaining letters
            //stops if the code is matched with a letter in the guess. then moves on to the next letter of the code
            //that wasnt flagged as an O
            if (!usedCode[y] && guess.charAt(x) == this.code[y] && run == true){

              //replaces the current position of the feedback with a -
              key = key.substring(0,x) + "-" + key.substring(x+1);

              //marks it as that we used the current letter of the code and guess so no repeats/logic error on this part
              usedCode[y] = true;
              usedGuess[x] = true;
              run = false;
            }
          }
        }
      }

      //sets the current feedback position with that whole thing we made with key
      this.grid[this.trial][1] = key;

      if (!this.grid[this.trial][1].equals("OOOOO")){
        //updated the player score
        player.updateScore();
      }
    
    //empties what used to be 5 X's and replaces it with the user input but with colour.
      this.grid[this.trial][0] = "";
      for (int i=0; i<5; i++){
        if (guess.charAt(i) == 'R'){
          grid[this.trial][0] += ("\u001B[31mR\u001B[0m");
        }
        if (guess.charAt(i) == 'G'){
          grid[this.trial][0] += ("\u001B[32mG\u001B[0m");
        }
        if (guess.charAt(i) == 'B'){
          grid[this.trial][0] += ("\u001B[34mB\u001B[0m");
        }
        if (guess.charAt(i) == 'K'){
          grid[this.trial][0] += ("\u001B[90mK\u001B[0m");
        }
        if (guess.charAt(i) == 'W'){
          grid[this.trial][0] += ("\u001B[37mW\u001B[0m");
        }
        if (guess.charAt(i) == 'P'){
          grid[this.trial][0] += ("\u001B[38;5;205mP\u001B[0m");
        }
        if (guess.charAt(i) == 'Y'){
          grid[this.trial][0] += ("\u001B[33mY\u001B[0m");
        }
        if (guess.charAt(i) == 'V'){
          grid[this.trial][0] += ("\u001B[35mV\u001B[0m");
        }
      }

      //prints out the attempt, score, grid, and instructions in order
      System.out.println("\nAttempt "+(this.trial+1));
      System.out.println("Score: "+ player.getScore() + "\n\n" + "\u001B[4mAttempt\u001B[0m\t\t\u001B[4mAnswer\u001B[0m");
      //displays the grid
      printGrid();

      System.out.println("\nO means that you got the colour right and in the right place.\n- means you got the colour right but in the wrong place.\nX means you got the colour wrong.");
      trial++;
    }

    //prints out a congrats message or a lose message if they reach 10 attempts or they guess the code and returns a boolean which decides if the code repeats or not
    if (trial >= 10 || this.grid [this.trial-1][1].equalsIgnoreCase("OOOOO")){
      if (this.grid [this.trial-1][1].equalsIgnoreCase("OOOOO")){
        System.out.println("\nCongratulations! You did it!");
      }
      else{
        System.out.println("\nGAME OVER. The code was \""+codeComb+"\".You lost :(. Try Again.");
      }
      player.printScore();
      return false;
    }
    return true;
    
  }

  //prints the grid
  public void printGrid(){

    //for all ten rows
    for (int y = 0; y<10; y++){

      //print the first column, space it out, and then print the second column
      System.out.print(grid[y][0] + "\t\t" + grid[y][1] + "\n");
    }
  }

  //generates the super secret password
  public char [] generateCode(){

    //if the selected mode was easy
    if (mode.equalsIgnoreCase("Easy")){

      //for 5 times which is the number of characters the code is supposed to have
      for (int x=0; x<5; x++){

        //the current letters' value in code is replaced by a character from colours which is randomly selected. it has 8 options 
        code[x] = colours [(int)(8*Math.random()+0)];

        //checker for any duplicate letters
        this.dupes = 0;

        //updates the number of times a duplicate letter is found in the code
        for (int y=0; y<code.length; y++){
          if (code[y] == code[x]){
            dupes++;
          }
        }
        if (dupes >= 2){
          x--;
        }
      }
    }

    //if user chooses hard mode
    else if (mode.equalsIgnoreCase("Hard")){

      //creates the code
      for (int x=0; x<5;x++){
        code[x] = colours [(int)(8*Math.random()+0)];
      }
    }
    
    //puts the code in a string for other use
    for (int x=0; x<5; x++){
      codeComb += code[x];
    }
    
    System.out.print("\nCode created...");
    //returns the code
    return code;
  }

  //generates a default grid
  public void generateGrid(){
    for (int y = 0; y<10 ;y++){
      grid[y][0] = "XXXXX";
      grid[y][1] = "XXXXX";
    }
  }

  //Instance method for code combined into string
  public void codeCombined(char code[]){
    for (int i=0; i<5; i++){
      codeComb += code[i];
    }
  }

  public boolean validCode (String guess){
    guess = guess.toUpperCase();
    valid = true;
    if (guess.length()!=5){
      valid = false;
    }
    for (int i=0; i<guess.length(); i++){
      if (contains.indexOf(guess.charAt(i)) == -1){
        valid = false;
      }
    }
    return valid;
  }
  
}