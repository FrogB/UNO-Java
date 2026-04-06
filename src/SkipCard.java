public class SkipCard extends ActionCard {
    /**
     * Initializes a Skip card with a specific color.
     * 
     * @param color the color of the Skip card
     */
    public SkipCard(String color) {
        super(color, "Skip");
    }

    /**
     * Applies the effect of the Skip card, skipping the next player's turn.
     * 
     * @param currentPlayer the current player
     * @param nextPlayer the next player (unused for this card)
     * @param deck the deck of cards (unused for this card)
     * @param chosenColor the chosen color for the action card (unused for this card)
     * @param game the UNO game instance
     */
    public void ApplyEffect(Player currentPlayer, Player nextPlayer, Deck deck, String chosenColor, UNO game) {
        game.SkipNextPlayer();
    }
}
