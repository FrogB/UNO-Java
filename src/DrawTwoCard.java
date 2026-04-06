public class DrawTwoCard extends ActionCard {
    /**
     * Initializes a Draw Two card with a specific color.
     * 
     * @param color the color of the Draw Two card
     */
    public DrawTwoCard(String color) {
        super(color, "+2");
    }

    /**
     * Applies the effect of the Draw Two card, making the next player draw two cards.
     * 
     * @param currentPlayer the current player
     * @param nextPlayer the next player
     * @param deck the deck of cards
     * @param chosenColor the chosen color for the action card (unused for this card)
     * @param game the UNO game instance
     */
    public void ApplyEffect(Player currentPlayer, Player nextPlayer, Deck deck, String chosenColor, UNO game) {
        for (int i = 0; i < 2; i++) {
            nextPlayer.DrawCard(deck.DrawCard());
        }
    }
}