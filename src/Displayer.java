public class Displayer {
  /**
     * Displays the game header.
     */
    public void DisplayGameHeader() {
        System.out.println("-----------------------------------");
        System.out.println("|               UNO               |");
        System.out.println("-----------------------------------");
        System.out.println("    ~ WELCOME TO OUR UNO GAME ~    ");
        System.out.println("       MADE BY JUN LI & SEAN       ");
    }

    /**
     * Displays the player's hand.
     * 
     * @param player the player whose hand is to be displayed
     */
    public void DisplayHand(Player player) {
        System.out.println("Player: " + player.GetName());
        System.out.println("Cards in hand: ");
        for (int i = 0; i < player.GetHandSize(); i++) {
            Card card = player.GetHand()[i];
            System.out.println((i + 1) + ". " + card.GetColor() + " - " + card.GetValue());
        }
        System.out.println();
    }

    /**
     * Displays an error message.
     * 
     * @param message the error message to be displayed
     */
    public void DisplayErrorMessage(String message) {
        System.out.println("ERROR: " + message);
    }
}
