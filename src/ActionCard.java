public abstract class ActionCard extends Card {
  /**
   * Initializes an ActionCard with a specific color and value.
   * 
   * @param color the color of the action card
   * @param value the value of the action card
   */
  public ActionCard(String color, String value) {
    super(color, value);
  }
  
  /**
   * Applies the effect of the action card.
   * 
   * @param currentPlayer the current player
   * @param nextPlayer the next player
   * @param deck the deck of cards
   * @param chosenColor the chosen color for the action card
   * @param game the UNO game instance
   */
  public abstract void ApplyEffect(Player currentPlayer, Player nextPlayer, Deck deck, String chosenColor, UNO game);
}
