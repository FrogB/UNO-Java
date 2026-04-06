public class Deck {
  private Card[] cards;
  private int currentIndex;
  
  private void addCardToDeck(Card card) {
    cards[currentIndex++] = card;
  }
  
  private void initialize() {
    String[] colors = {"Blue", "Green", "Red", "Yellow"};
    String[] values = {"0", "1", "2", "3", "4", "5", "6", "7", "8", "9"};
    
    for (int i = 0; i < colors.length; i++) {
      String color = colors[i];
      for (int j = 0; j < values.length; j++) {
        String value = values[j];
        addCardToDeck(new Card(color, value));
        if (!value.equals("0")) {
          addCardToDeck(new Card(color, value));
        }
      }
      addCardToDeck(new DrawTwoCard(color));
      addCardToDeck(new DrawTwoCard(color));
      addCardToDeck(new ReverseCard(color));
      addCardToDeck(new ReverseCard(color));
      addCardToDeck(new SkipCard(color));
      addCardToDeck(new SkipCard(color));
    }
    
    for (int i = 0; i < 4; i++) {
      addCardToDeck(new WildCard());
      addCardToDeck(new WildFourCard());
    }
  }
  
  /**
   * Initializes the deck of UNO cards and shuffles them.
   */
  public Deck() {
    cards = new Card[108];
    currentIndex = 0;
    initialize();
    Shuffle();
  }
  
  /**
   * Shuffles the deck of cards.
   */
  public void Shuffle() {
    for (int i = cards.length - 1; i > 0; i--) {
      int j = (int) (Math.random() * (i + 1));
      Card temp = cards[i];
      cards[i] = cards[j];
      cards[j] = temp;
    }
  }
  
  /**
   * Draws a card from the deck.
   * 
   * @return the drawn card, or null if the deck is empty
   */
  public Card DrawCard() {
    if (currentIndex > 0) {
      return cards[--currentIndex];
    } else {
      return null;
    }
  }
  
  /**
   * Gets the number of cards remaining in the deck.
   * 
   * @return the number of cards remaining in the deck
   */
  public int CardsRemaining() {
    return currentIndex;
  }
}
