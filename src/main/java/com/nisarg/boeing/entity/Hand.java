package com.nisarg.boeing.entity;

import java.util.ArrayList;
import java.util.List;

public class Hand {

  private final List<Card> cards = new ArrayList<>();

  public void addCard(Card card) {
    cards.add(card);
  }

  public List<Card> getCards() {
    return cards;
  }

  public int getValue() {
    int value = 0;
    int aces = 0;

    for (Card card : cards) {
      switch (card.getRank()) {
        case TWO:   value += 2; break;
        case THREE: value += 3; break;
        case FOUR:  value += 4; break;
        case FIVE:  value += 5; break;
        case SIX:   value += 6; break;
        case SEVEN: value += 7; break;
        case EIGHT: value += 8; break;
        case NINE:  value += 9; break;
        case TEN:
        case JACK:
        case QUEEN:
        case KING:
          value += 10;
          break;
        case ACE:
          aces++;
          value += 11; // count as 11 for now
          break;
      }
    }

    // Adjust Aces from 11 → 1 if needed
    while (value > 21 && aces > 0) {
      value -= 10; // convert one Ace from 11 to 1
      aces--;
    }

    return value;
  }

  @Override
  public String toString() {
    return cards.toString() + " (value=" + getValue() + ")";
  }
}
