public class Player {
  private String name;
  private Card[] hand;
  private int handSize;
  private String followingColor; // Adding this to handle wild card color changes
  
  /**
   * Initializes a player with a specific name and maximum hand size.
   * 
   * @param name the name of the player
   * @param maxHandSize the maximum hand size of the player
   */
  public Player(String name, int maxHandSize) {
    this.name = name;
    this.hand = new Card[maxHandSize];
    this.handSize = 0;
    this.followingColor = null;
  }
  
  /**
   * Gets the name of the player.
   * 
   * @return the name of the player
   */
  public String GetName() {
    return name;
  }
  
  /**
   * Gets the hand of the player.
   * 
   * @return the hand of the player
   */
  public Card[] GetHand() {
    return hand;
  }
  
  /**
   * Gets the hand size of the player.
   * 
   * @return the hand size of the player
   */
  public int GetHandSize() {
    return handSize;
  }
  
  /**
   * Draws a card for the player.
   * 
   * @param card the card to be drawn
   */
  public void DrawCard(Card card) {
    if (handSize < hand.length) {
      hand[handSize++] = card;
    } else {
      System.out.println("Cannot draw card, hand is full!");
    }
  }
  
  /**
   * Plays a card from the player's hand.
   * 
   * @param index the index of the card to be played
   */
  public void PlayCard(int index) {
    if (index >= 0 && index < handSize) {
      for (int i = index; i < handSize - 1; i++) {
        hand[i] = hand[i + 1];
      }
      handSize--;
      hand[handSize] = null;
    } else {
      System.out.println("Invalid card index!");
    }
  }
  
  /**
   * Gets the following color set by a Wild or Wild Draw Four card.
   * 
   * @return the following color
   */
  public String GetFollowingColor() {
    return followingColor;
  }
  
  /**
   * Sets the following color after a Wild or Wild Draw Four card is played.
   * 
   * @param followingColor the following color
   */
  public void SetFollowingColor(String followingColor) {
    this.followingColor = followingColor;
  }
}
