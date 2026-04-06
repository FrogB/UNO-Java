public class DiscardPile {
  private Card[] pile;
  private int top;
  
  /**
   * Initializes the discard pile.
   */
  public DiscardPile() {
    pile = new Card[108];
    top = 0;
  }
  
  /**
   * Discards a card to the discard pile.
   * 
   * @param card the card to be discarded
   */
  public void DiscardCard(Card card) {
    if (top < pile.length) {
      pile[top++] = card;
    } else {
      System.out.println("Discard pile is full!");
    }
  }
  
  /**
   * Gets the top card of the discard pile.
   * 
   * @return the top card of the discard pile, or null if the pile is empty
   */
  public Card GetTopCard() {
    if (top == 0) {
      return null;
    }
    return pile[top - 1];
  }
}
