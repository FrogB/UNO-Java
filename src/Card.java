public class Card {
  private String color; // The color of the card (e.g., Red, Green, Blue, Yellow, Wild)
  private String value; // The value of the card (e.g., 0-9, Skip, Reverse, Draw Two, Wild, Wild Draw Four)
  
  /**
   * Initializes a card with a specific color and value.
   * 
   * @param color the color of the card
   * @param value the value of the card
   */
  public Card(String color, String value) {
    this.color = color;
    this.value = value;
  }
  
  /**
   * Gets the color of the card.
   * 
   * @return the color of the card
   */
  public String GetColor() {
    return color;
  }
  
  /**
   * Sets the color of the card.
   * 
   * @param color the new color of the card
   */
  public void SetColor(String color) {
    this.color = color;
  }
  
  /**
   * Gets the value of the card.
   * 
   * @return the value of the card
   */
  public String GetValue() {
    return value;
  }
  
  /**
   * Sets the value of the card.
   * 
   * @param value the new value of the card
   */
  public void SetValue(String value) {
    this.value = value;
  }
  
  /**
   * Displays the card details.
   */
  public void DisplayCard() {
    System.out.println(color + " " + value);
  }
}
