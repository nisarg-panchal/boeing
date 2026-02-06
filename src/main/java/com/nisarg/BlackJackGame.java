package com.nisarg;

import com.nisarg.boeing.entity.Card;
import com.nisarg.boeing.entity.Deck;
import com.nisarg.boeing.entity.Hand;
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class BlackJackGame {

  public static void main(String[] args) {

    Scanner scanner = new Scanner(System.in);

    System.out.println("=== Boeing 21 (Blackjack) ===");
    System.out.print("Enter number of players: ");
    int numPlayers = Integer.parseInt(scanner.nextLine());

    while (true) {

      Deck deck = new Deck();
      List<Hand> players = new ArrayList<>();
      Hand dealer = new Hand();

      for (int i = 0; i < numPlayers; i++) {
        players.add(new Hand());
      }

      // --- Initial Deal ---
      for (int i = 0; i < numPlayers; i++) {
        players.get(i).addCard(deck.dealCard());
      }
      dealer.addCard(deck.dealCard());

      for (int i = 0; i < numPlayers; i++) {
        players.get(i).addCard(deck.dealCard());
      }
      Card dealerHoleCard = deck.dealCard(); // face down

      // --- Show initial hands ---
      System.out.println("\nDealer shows: " + dealer.getCards().get(0));

      for (int i = 0; i < numPlayers; i++) {
        System.out.println("Player " + (i + 1) + ": " + players.get(i));
      }

      // --- Opening Blackjack checks ---
      boolean dealerHas21 = (dealer.getValue() + valueOf(dealerHoleCard)) == 21;

      for (int i = 0; i < numPlayers; i++) {
        boolean playerHas21 = players.get(i).getValue() == 21;

        if (playerHas21 && !dealerHas21) {
          System.out.println("Player " + (i + 1) + " has 21! Player wins.");
        } else if (playerHas21 && dealerHas21) {
          System.out.println("Player " + (i + 1) + " and dealer both have 21. Push.");
        } else if (!playerHas21 && dealerHas21) {
          System.out.println("Dealer has 21. Player " + (i + 1) + " loses.");
        }
      }

      // If dealer has 21, skip player turns
      if (!dealerHas21) {

        // --- Player turns ---
        for (int i = 0; i < numPlayers; i++) {
          Hand hand = players.get(i);

          while (true) {
            System.out.println("\nPlayer " + (i + 1) + ": " + hand);
            System.out.print("Hit or Stand (h/s): ");
            String choice = scanner.nextLine().trim().toLowerCase();

            if (choice.equals("h")) {
              hand.addCard(deck.dealCard());
              System.out.println("Player " + (i + 1) + " now: " + hand);

              if (hand.getValue() > 21) {
                System.out.println("Player " + (i + 1) + " busts!");
                break;
              }

            } else if (choice.equals("s")) {
              break;
            } else {
              System.out.println("Invalid input.");
            }
          }
        }
      }

      // --- Dealer turn ---
      System.out.println("\nDealer reveals hole card: " + dealerHoleCard);
      dealer.addCard(dealerHoleCard);
      System.out.println("Dealer: " + dealer);

      while (true) {
        int value = dealer.getValue();

        // Dealer must stand on 17 or more
        if (value >= 17) {
          break;
        }

        // Dealer must hit on 16 or less
        dealer.addCard(deck.dealCard());
        System.out.println("Dealer hits: " + dealer);

        if (dealer.getValue() > 21) {
          System.out.println("Dealer busts!");
          break;
        }
      }

      // --- Compare results ---
      System.out.println("\n=== Results ===");
      int dealerValue = dealer.getValue();
      System.out.println("Dealer final: " + dealer);

      for (int i = 0; i < numPlayers; i++) {
        Hand hand = players.get(i);
        int playerValue = hand.getValue();

        System.out.print("Player " + (i + 1) + ": " + hand + " → ");

        if (playerValue > 21) {
          System.out.println("Lose");
        } else if (dealerValue > 21) {
          System.out.println("Win");
        } else if (playerValue > dealerValue) {
          System.out.println("Win");
        } else if (playerValue < dealerValue) {
          System.out.println("Lose");
        } else {
          System.out.println("Push");
        }
      }

      // --- Play again? ---
      System.out.print("\nPlay another round? (y/n): ");
      String again = scanner.nextLine().trim().toLowerCase();
      if (!again.equals("y")) {
        System.out.println("Thanks for playing!");
        break;
      }
    }
  }

  private static int valueOf(Card card) {
    switch (card.getRank()) {
      case TWO:
        return 2;
      case THREE:
        return 3;
      case FOUR:
        return 4;
      case FIVE:
        return 5;
      case SIX:
        return 6;
      case SEVEN:
        return 7;
      case EIGHT:
        return 8;
      case NINE:
        return 9;
      case TEN:
      case JACK:
      case QUEEN:
      case KING:
        return 10;
      case ACE:
        return 11;
    }
    return 0;
  }
}
