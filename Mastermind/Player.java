/*
Name: Shakir V., Aun Ali
Date: May 14, 2025
Purpose: Generate a code that allows for the program to update and print the players score and username
*/

//*************************************************************************************************************************\\

import java.io.*;
public class Player{

  //*************************************************************************************************************************\\
  
  //Attributes
  private int score;
  private String user;

  //*************************************************************************************************************************\\

  //Setters
  public void setUser (String user){
    if (user != null){
      this.user = user;
    }

    else{
      throw new IllegalArgumentException ("Invalid Username. Please use characters.");
    }
  }

  //*************************************************************************************************************************\\

  //Getters
  public int getScore (){
    return score;
  }

  //*************************************************************************************************************************\\

  //Overriding Constructor
  public Player (){
    this.score = 100;
    this.user = "Guest";
  }

  //Overloading Constructor
  public Player (String user){
    this.score = 100;
    if (user != null){
      this.user = user;
    }

    else{
      this.user = "Guest";
    }
  }

  //*************************************************************************************************************************\\
  
  //updates the score (-10 every attempt)
  public void updateScore (){
    if (this.score >= 10){
      this.score -= 10;
    }

    else{
      this.score = 0;
    }
  }

  //Method to print score
  public void printScore (){
    try{
      FileWriter fw = new FileWriter (user + ".txt", true);
      PrintWriter pw = new PrintWriter (fw);
      
      pw.println("Score: " + score);
      
      pw.close();
      fw.close();
    }

    catch (IOException e){
      System.out.println("Invalid. Error writing file.");
    }
  }
}