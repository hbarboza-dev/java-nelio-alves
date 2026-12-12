package secao06.exercicio02.application;

import secao06.exercicio02.entities.Card;

import java.util.Locale;
import java.util.Scanner;


public class Program {

    public static void main(String[] args) {

        Locale.setDefault(Locale.US);
        Scanner sc = new Scanner(System.in);
        Card card;

        System.out.print("Enter card number: ");
        int cardNumber = sc.nextInt();
        System.out.print("Enter student name: ");
        sc.nextLine();
        String nameStudent = sc.nextLine();
        System.out.print("Is there an initial recharge (y/n) ?");
        char response = sc.next().charAt(0);
        if (response == 'y') {
            System.out.print("Enter initial recharge value: ");
            double initialDeposit = sc.nextDouble();
            card = new Card(cardNumber, nameStudent, initialDeposit);
        } else {
            card = new Card(cardNumber, nameStudent);
        }

        System.out.println();
        System.out.println("Card data:");
        System.out.println(card);

        System.out.println();
        System.out.print("Enter a recharge value: ");
        double deposit = sc.nextDouble();
        card.deposit(deposit);
        System.out.println("Updated card data:");
        System.out.println(card);

        System.out.println();
        System.out.print("Enter a purchase value: ");
        double buy = sc.nextDouble();
        card.buy(buy);
        System.out.println("Updated card data:");
        System.out.println(card);

        sc.close();
    }
}
