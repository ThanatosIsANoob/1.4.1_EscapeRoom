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
  /* TO-DO: Process game commands from user input:
      right, left, up, down: move player size of move, m, if player try to go off grid or bump into wall, score decreases
      jump over 1 space: player cannot jump over walls
      pick up prize: score increases, if there is no prize, penalty
      help: display all possible commands
      end: reach the far right wall, score increase, game ends, if game ends without reaching far right wall, penalty
      replay: shows number of player steps and resets the board, player or another player can play the same board
        
      if player land on a trap, spring a trap to increase score: the program must first check if there is a trap, if none exists, penalty
      Note that you must adjust the score with any method that returns a score
      Optional: create a custom image for player - use the file player.png on disk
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
    
    int score = 0;

    Scanner in = new Scanner(System.in);
    String[] validCommands = { "right", "left", "up", "down", "r", "l", "u", "d",
    "jump", "jr", "jumpleft", "jl", "jumpup", "ju", "jumpdown", "jd",
    "pickup", "p", "checktrapleft", "ctl", "checktrapright", "ctr", "checktrapup",
    "ctu", "checktrapdown", "ctd", "quit", "q", "replay", "help", "?"};
  
    // set up game
    boolean play = true;
    int moveIncr = 60;
    int jumpIncr = 120;
    while (play)
    {
      int x = game.playerLoc.x;
      int y = game.playerLoc.y;
      // System.out.println(game.playerLoc);
      // get user command and validate
      System.out.print("Enter command:");
      String input = UserInput.getValidInput(validCommands);

	    /* process user commands*/
      if (input.equals("left")||input.equals("l")) {
        game.movePlayer(-moveIncr,0);
      }
      if (input.equals("right")||input.equals("r")) {
        game.movePlayer(moveIncr,0);
      }
      if (input.equals("up")||input.equals("u")) {
        game.movePlayer(0,-moveIncr);
      }
      if (input.equals("down")||input.equals("d")) {
        game.movePlayer(0,moveIncr);
      }
      if (input.equals("left")||input.equals("l")) {
        game.movePlayer(-moveIncr,0);
      }
      if (input.equals("jump")||input.equals("jr")) {
        game.movePlayer(jumpIncr,0);
      }
      if (input.equals("jumpup")||input.equals("ju")) {
        game.movePlayer(0,-jumpIncr);
      }
      if (input.equals("jumpdown")||input.equals("jd")) {
        game.movePlayer(0,jumpIncr);
      }
      if (input.equals("jumpleft")||input.equals("jl")) {
        game.movePlayer(-jumpIncr,0);
      }
      if (input.equals("pickup")||input.equals("p")) {
        score += game.pickupPrize();
      }
      if (input.equals("checktrapleft")||input.equals("ctl")) {
        game.isTrap(x-moveIncr, y, 1);
      }
      if (input.equals("checktrapright")||input.equals("ctr")) {
        game.isTrap(x+moveIncr, y, 1);
      }
      if (input.equals("checktrapup")||input.equals("ctu")) {
        game.isTrap(x, y-moveIncr, 1);
      }
      if (input.equals("checktrapdown")||input.equals("ctd")) {
        game.isTrap(x, y+moveIncr, 1);
      }
      if (game.isTrap(x, y, 2)) {
        score -= game.springTrap(x, y);
      }
      if (input.equals("quit")||input.equals("q")) {
        play = false;
      }
      if (input.equals("r")) {
        game.replay();
      }
      
      System.out.println("score=" + score);

      System.out.println(game.playerLoc);
      
    }

    score += game.endGame();

    System.out.println("score=" + score);
    System.out.println("steps=" + game.getSteps());
  }
}
