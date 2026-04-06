public class ReverseCard extends ActionCard {
    /**
     * Initializes a Reverse card with a specific color.
     * 
     * @param color the color of the Reverse card
     */
    public ReverseCard(String color) {
        super(color, "Reverse");
    }

    /**
     * Applies the effect of the Reverse card, reversing the direction of play.
     * 
     * @param currentPlayer the current player
     * @param nextPlayer the next player (unused for this card)
     * @param deck the deck of cards (unused for this card)
     * @param chosenColor the chosen color for the action card (unused for this card)
     * @param game the UNO game instance
     */
    public void ApplyEffect(Player currentPlayer, Player nextPlayer, Deck deck, String chosenColor, UNO game) {
        game.ReverseDirection();
    }
}