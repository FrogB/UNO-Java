import java.util.Scanner;

public class UNOMain {
  public static void main(String[] args) {
    Displayer displayer = new Displayer();
    Scanner input = new Scanner(System.in);
    displayer.DisplayGameHeader();
    System.out.print("How many players are in the game? (minimum of 2 players): ");
    int amtPlayers = 0;
    while (true) {
      if(input.hasNextInt()) {
        amtPlayers = input.nextInt();
        if (amtPlayers >= 2) {
          break;
        }
        else {
          displayer.DisplayErrorMessage("Please Enter Valid Amount Of Players (Min 2):");
        }
      } else {
        displayer.DisplayErrorMessage("Invalid Input. Please Enter A Proper Number:");
        input.next();
      }
      }
    input.nextLine();
    
    Player[] players = new Player[amtPlayers];
    
    // Initialize players
    for (int i = 0; i < amtPlayers; i++) {
      System.out.print("Enter player " + (i + 1) + "'s Name: ");
      String name = input.nextLine();
      players[i] = new Player(name, 999);
    }
    
    // Initialize UNO game
    UNO unoGame = new UNO(players);
    unoGame.StartGame();
    
    // Main game loop
    boolean gameWon = false;
    while (!gameWon) {
      // Play turns for each player
      for (int i = 0; i < amtPlayers; i++) {
        unoGame.PlayTurn();
        
        // Check if the player has won
        if (players[i].GetHandSize() == 0) {
          System.out.println("Player " + players[i].GetName() + " wins the game!");
          gameWon = true;
          break; // Exit the loop
        }
      }
    }
  }
}
