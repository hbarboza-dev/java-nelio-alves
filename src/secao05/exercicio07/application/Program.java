package secao05.exercicio07.application;

import secao05.exercicio07.util.CurrencyConverter;

import java.util.Locale;
import java.util.Scanner;

public class Program {

    public static void main(String[] args) {
        Locale.setDefault(Locale.US);
        Scanner sc = new Scanner(System.in);

        System.out.print("What is the dollar price? ");
        double dollarPrice = sc.nextDouble();
        System.out.print("How many dollars will be bought? ");
        double value = sc.nextDouble();

        double valueFinal = CurrencyConverter.dollarToReal(value,dollarPrice);
        System.out.printf("Amount to be paid in reais = %.2f", valueFinal);

        sc.close();
    }
}
