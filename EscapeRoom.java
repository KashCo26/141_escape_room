/*
* Problem 1: Escape Room
* 
* V1.0
* 10/10/2019
* Copyright(c) 2019 PLTW to present. All rights reserved
*/
import java.util.Scanner;

/**
 * Create an escape room game where the player must navigate
 * to the other side of the screen in the fewest steps, while
 * avoiding obstacles and collecting prizes.
 */
public class EscapeRoom
{

      // describe the game with brief welcome message
      // determine the size (length and width) a player must move to stay within the grid markings
      // Allow game commands:
      //    right, left, up, down: if you try to go off grid or bump into wall, score decreases
      //    jump over 1 space: you cannot jump over walls
      //    if you land on a trap, spring a trap to increase score: you must first check if there is a trap, if none exists, penalty
      //    pick up prize: score increases, if there is no prize, penalty
      //    help: display all possible commands
      //    end: reach the far right wall, score increase, game ends, if game ended without reaching far right wall, penalty
      //    replay: shows number of player steps and resets the board, you or another player can play the same board
      // Note that you must adjust the score with any method that returns a score
      // Optional: create a custom image for your player use the file player.png on disk
    
      /**** provided code:
      // set up the game
      boolean play = true;
      while (play)
      {
        // get user input and call game methods to play 
        play = false;
      }
      */

  public static void main(String[] args) 
  {      
    // welcome message
    System.out.println("Welcome to EscapeRoom!");
    System.out.println("Get to the other side of the room, avoiding walls and invisible traps,");
    System.out.println("pick up all the prizes.\n");
    
    GameGUI game = new GameGUI();
    game.createBoard();

    // size of move
    int m = 60; 
    // individual player moves
    int px = 0;
    int py = 0; 
    
    int score = 0;

    Scanner in = new Scanner(System.in);
    String[] validCommands = { "right", "left", "up", "down", "r", "l", "u", "d",
    "jump", "jr", "jumpleft", "jl", "jumpup", "ju", "jumpdown", "jd",
    "pickup", "p", "quit", "q", "replay", "help", "?", "springtrap", "st"};
  
    // set up game
    boolean play = true;
    while (play)
    {
      /* TODO: get all the commands working */
	    /* Your code here */
      System.out.print("Enter a command: ");
      String input = UserInput.getLine().toLowerCase();

      // The conditional statements allow the player to move a certain amount, pick up prizes, quit the game, ask for help, or replay depending on whether they provide a valid command.
      // The conditional statements also check if the player is on a trap and adjust the score accordingly. If the player provides an invalid command, the score is decremented by 1.
      if (input.equals("right") || input.equals("r"))
      {
        game.isTrap(m, 0);
        game.movePlayer(m, 0);
      }
      else if (input.equals("left") || input.equals("l"))
      {
        game.isTrap(-m, 0);
        game.movePlayer(-m, 0);
      }
      else if (input.equals("up") || input.equals("u"))
      {
        game.isTrap(0, -m);
        game.movePlayer(0, -m);
      }
      else if (input.equals("down") || input.equals("d"))
      {
        game.isTrap(0, m);
        game.movePlayer(0, m);
      }
      else if (input.equals("jump") || input.equals("jr"))
      {
        game.isTrap(2*m, 0);
        game.movePlayer(2*m, 0);
      }
      else if (input.equals("jumpleft") || input.equals("jl"))
      {
        game.isTrap(-2*m, 0);
        game.movePlayer(-2*m, 0);
      }
      else if (input.equals("jumpup") || input.equals("ju"))
      {
        game.isTrap(0, 2*m);
        game.movePlayer(0, 2*m);
      }
      else if (input.equals("jumpdown") || input.equals("jd"))
      {
        game.isTrap(0, -2*m);
        game.movePlayer(0, -2*m);
        
      }
      else if (input.equals("pickup") || input.equals("p"))
      {
        score += game.pickupPrize();
      }
      else if (input.equals("quit") || input.equals("q"))
      {
        game.endGame();
        play = false;
      }
      else if (input.equals("springtrap") || input.equals("st"))
      { // spring trap method is called and the score is updated based on whether or not the player is on a trap. If the player is not on a trap, the score is decremented by 5. Else, the score is incremented by 5.
        score += game.springTrap(0, 0);
      }

      else if (input.equals("replay"))
      {
        game.replay();
        px = 0;
        py = 0;
        score = 0;
      }
      else if (input.equals("help") || input.equals("?"))
      {
        System.out.println("Valid commands: right, left, up, down, jump, pickup, quit, replay, help, springtrap");
      }
      // If the user's input is invalid, the score is decremented by 1.
      else {
        score --;
        System.out.println("Invalid input. Please try again.");
      }

    
      //The score after every move is printed along with the user's steps
      System.out.println("score=" + score);
      System.out.println("steps=" + game.getSteps());
  }
}

}     