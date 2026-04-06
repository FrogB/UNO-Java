public class WildCard extends ActionCard {
    /**
     * Initializes a Wild card.
     */
    public WildCard() {
        super("Wild", "Wild");
    }

    /**
     * Applies the effect of the Wild card, allowing the player to choose a color.
     * 
     * @param currentPlayer the current player
     * @param nextPlayer the next player
     * @param deck the deck of cards
     * @param chosenColor the chosen color for the action card
     * @param game the UNO game instance
     */
    public void ApplyEffect(Player currentPlayer, Player nextPlayer, Deck deck, String chosenColor, UNO game) {
        nextPlayer.SetFollowingColor(chosenColor);
    }
}