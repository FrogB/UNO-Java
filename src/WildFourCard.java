public class WildFourCard extends ActionCard {
    /**
     * Initializes a Wild Draw Four card.
     */
    public WildFourCard() {
        super("Wild", "+4");
    }

    /**
     * Applies the effect of the Wild Draw Four card, allowing the player to choose a color and making the next player draw four cards.
     * 
     * @param currentPlayer the current player
     * @param nextPlayer the next player
     * @param deck the deck of cards
     * @param chosenColor the chosen color for the action card
     * @param game the UNO game instance
     */
    public void ApplyEffect(Player currentPlayer, Player nextPlayer, Deck deck, String chosenColor, UNO game) {
        for (int i = 0; i < 4; i++) {
            nextPlayer.DrawCard(deck.DrawCard());
        }
        nextPlayer.SetFollowingColor(chosenColor);
    }
}