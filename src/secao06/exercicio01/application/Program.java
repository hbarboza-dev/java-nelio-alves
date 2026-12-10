package secao06.exercicio01.application;

import secao06.exercicio01.entities.Account;

import java.util.Locale;
import java.util.Scanner;

public class Program {

    public static void main(String[] args) {
        Locale.setDefault(Locale.US);
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter account number: ");
        int number = sc.nextInt();
        System.out.print("Enter account holder: ");
        String holder = sc.nextLine();
        holder = sc.nextLine();



        System.out.print("Is there na initial deposit (y/n)? ");
        char x = sc.next().charAt(0);
        double balance;
        if (x == 'y') {
            System.out.print("Enter initial deposit value: ");
            balance = sc.nextDouble();
        }

        System.out.println();
        System.out.println("Account data:");



        sc.close();
    }
}
