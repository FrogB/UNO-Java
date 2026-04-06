import java.util.Scanner;

public class UNO {
  private Player[] players;
  private int currentPlayerIndex;
  private Deck deck;
  private DiscardPile discardPile;
  private boolean direction; // True for clockwise, false for counter-clockwise
  
  /**
   * Checks if a card can be played based on the top card on the discard pile and the current player's hand.
   * 
   * @param card the card to be played
   * @param topCard the top card on the discard pile
   * @param currentPlayer the player attempting to play the card
   * @return true if the card can be played, false otherwise
   */
  private boolean canPlayCard(Card card, Card topCard, Player currentPlayer) {
    if (card == null || topCard == null) {
      return false;
    }
    if (topCard.GetColor().equals("Wild")) {
      return card.GetColor().equals(currentPlayer.GetFollowingColor()) || card.GetColor().equals("Wild");
    }
    return card.GetColor().equals(topCard.GetColor()) || card.GetValue().equals(topCard.GetValue()) || card.GetColor().equals("Wild");
  }
  
  /**
   * Applies the effect of an action card.
   * 
   * @param card the action card to apply the effect of
   * @param currentPlayer the current player
   * @param nextPlayer the next player
   */
  private void applyCardEffect(Card card, Player currentPlayer, Player nextPlayer) {
    if (card instanceof ActionCard) {
      ActionCard actionCard = (ActionCard) card;
      if (card instanceof WildFourCard) {
        String chosenColor = chooseColor(currentPlayer);
        currentPlayer.SetFollowingColor(chosenColor);
        actionCard.ApplyEffect(currentPlayer, nextPlayer, deck, chosenColor, this);
      } else if (card instanceof WildCard) {
        String chosenColor = chooseColor(currentPlayer);
        currentPlayer.SetFollowingColor(chosenColor);
        actionCard.ApplyEffect(currentPlayer, nextPlayer, deck, chosenColor, this);
      } else if (card instanceof DrawTwoCard) {
        actionCard.ApplyEffect(currentPlayer, nextPlayer, deck, card.GetColor(), this);
      } else if (card instanceof SkipCard) {
        actionCard.ApplyEffect(currentPlayer, nextPlayer, deck, card.GetColor(), this);
        moveToNextPlayer(); // Skip the next player
      } else if (card instanceof ReverseCard) {
        actionCard.ApplyEffect(currentPlayer, nextPlayer, deck, card.GetColor(), this);
        ReverseDirection(); // Reverse the direction of play
      }
    }
  }
  
  /**
   * Allows the current player to choose a color.
   * 
   * @param currentPlayer the current player
   * @return the chosen color
   */
  private String chooseColor(Player currentPlayer) {
    Scanner scanner = new Scanner(System.in);
    System.out.print(currentPlayer.GetName() + ", choose a color (Red, Blue, Green, Yellow): ");
    String chosenColor = scanner.nextLine().trim().toLowerCase();
    while (!isValidColor(chosenColor)) { //If a player chooses any other color than the 4 colors they can originally choose from
      System.out.print("Invalid color. Choose a color (Red, Blue, Green, Yellow): ");
      chosenColor = scanner.nextLine().trim().toLowerCase();
    }
    return chosenColor.substring(0, 1).toUpperCase() + chosenColor.substring(1);
  }
  
  /**
   * Checks if the provided color is valid.
   * 
   * @param color the color to check
   * @return true if the color is valid, false otherwise
   */
  private boolean isValidColor(String color) {
    return color.equalsIgnoreCase("Red") || color.equalsIgnoreCase("Blue") ||
      color.equalsIgnoreCase("Green") || color.equalsIgnoreCase("Yellow");
  }
  
  /**
   * Moves to the next player based on the current direction of play.
   */
  private void moveToNextPlayer() {
    if (direction) {
      currentPlayerIndex = (currentPlayerIndex + 1) % players.length;
    } else {
      currentPlayerIndex = (currentPlayerIndex - 1 + players.length) % players.length;
    }
  }
  
  /**
   * Gets the next player based on the current direction of play.
   * 
   * @return the next player
   */
  private Player getNextPlayer() {
    if (direction) {
      return players[(currentPlayerIndex + 1) % players.length];
    } else {
      return players[(currentPlayerIndex - 1 + players.length) % players.length];
    }
  }
  
  /**
   * Constructs a new UNO game with the specified players.
   * 
   * @param players the players in the game
   */
  public UNO(Player[] players) {
    this.players = players;
    this.deck = new Deck();
    this.discardPile = new DiscardPile();
    this.direction = true; //Starts clockwise
    this.currentPlayerIndex = 0;
  }
  
  /**
   * Starts the UNO game by initializing players' hands (using 7 cards) and the discard pile.
   */
  public void StartGame() {
    for (int i = 0; i < players.length; i++) {
      for (int j = 0; j < 7; j++) {
        players[i].DrawCard(deck.DrawCard());
      }
    }
    
    // Add the first card to the discard pile
    Card firstCard = deck.DrawCard();
    discardPile.DiscardCard(firstCard);
    
    // Ensure the first card is not an action card that requires player input
    while (firstCard instanceof ActionCard) {
      firstCard = deck.DrawCard();
      discardPile.DiscardCard(firstCard);
    }
  }
  
  /**
   * Executes a turn for the current player.
   */
  public void PlayTurn() {
    Player currentPlayer = players[currentPlayerIndex];
    Scanner scanner = new Scanner(System.in);
    System.out.println("\nCurrent player: " + currentPlayer.GetName());
    
    // Display the current player's hand and the top card of the discard pile
    Displayer displayer = new Displayer();
    displayer.DisplayHand(currentPlayer);
    System.out.println("Top card on discard pile: " + discardPile.GetTopCard().GetColor() + " " + discardPile.GetTopCard().GetValue());
    
    boolean playedCard = false;
    
    while (!playedCard) {
      System.out.println("Choose a card to play by their position number or enter 0 to draw a card: ");
      
      // Read the input as an integer
      int choice = scanner.nextInt();
      scanner.nextLine(); // Consume newline
      
      if (choice == 0) {
        // Player chooses to draw a card
        if (deck.CardsRemaining() > 0 && currentPlayer.GetHandSize() < 999) {
          System.out.println(currentPlayer.GetName() + " draws a card");
          currentPlayer.DrawCard(deck.DrawCard());
        } else {
          System.out.println(currentPlayer.GetName() + " cannot draw a card, hand is full!");
        }
        playedCard = true; // End the turn after drawing a card
      } else if (choice > 0 && choice <= currentPlayer.GetHandSize()) {
        Card cardToPlay = currentPlayer.GetHand()[choice - 1];
        if (canPlayCard(cardToPlay, discardPile.GetTopCard(), currentPlayer)) {
          currentPlayer.PlayCard(choice - 1);
          discardPile.DiscardCard(cardToPlay);
          applyCardEffect(cardToPlay, currentPlayer, getNextPlayer());
          System.out.println(currentPlayer.GetName() + " played " + cardToPlay.GetColor() + " " + cardToPlay.GetValue());
          playedCard = true;
        } else {
          System.out.println("You cannot play that card. Please choose another card or draw a card.");
        }
      } else {
        System.out.println("Invalid card index. Please try again.");
      }
    }
    
    // Move to the next player
    moveToNextPlayer();
  }
  
  /**
   * Reverses the direction of play.
   */
  public void ReverseDirection() {
    direction = !direction;
  }
  
  /**
   * Skips the next player's turn.
   */
  public void SkipNextPlayer() {
    moveToNextPlayer(); // Move to the next player
    moveToNextPlayer(); // Skip the next player's turn
  }
}
