package com.nisarg.boeing.entity;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class Deck {

  private final List<Card> cards;
  private int index = 0; // pointer to next card

  public Deck() {
    cards = new ArrayList<>();
    for (Suit suit : Suit.values()) {
      for (Rank rank : Rank.values()) {
        cards.add(new Card(suit, rank));
      }
    }
    shuffle();
  }

  public void shuffle() {
    Collections.shuffle(cards);
    index = 0;
  }

  public Card dealCard() {
    if (index >= cards.size()) {
      throw new IllegalStateException("No cards left in the deck");
    }
    return cards.get(index++);
  }

  public int remainingCards() {
    return cards.size() - index;
  }
}
