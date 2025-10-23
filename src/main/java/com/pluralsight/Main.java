package com.pluralsight;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.println("Player 1: ");
        String player1 = scanner.nextLine();

        System.out.println("Player 2: ");
        String player2 = scanner.nextLine();

        Deck deck = new Deck();

        Hand player1Hand = new Hand();

        Hand player2Hand = new Hand();

        deck.shuffle();

        for (int i = 0; i < 2; i++) {
            player1Hand.deal(deck.deal());
            player2Hand.deal(deck.deal());

        }
        int player1Value = player1Hand.getValue();
        int player2value = player2Hand.getValue();
        System.out.print(player1 + " ");
        player1Hand.print();
        System.out.print(player1 + " ");
        player2Hand.print();

        if(player1Value > 21 && player2value > 21){
            System.out.println("no player wins");
            return;
        }
        if (player1Value > 21) {
            System.out.println(player2 + " wins");
            return;
        }
        if(player2value > 21) {
            System.out.println(player1 + " wins");
            return;
        }

        if(player1Value == player2value) {
            System.out.println("TIE!");
        } else if (player1Value > player2value) {
            System.out.println(player1 + " wins");

        }else {
            System.out.println(player2 + " wins");
        }

    }
}
