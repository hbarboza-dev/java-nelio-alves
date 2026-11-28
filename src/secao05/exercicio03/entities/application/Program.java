package secao05.exercicio03.entities.application;

import java.util.Locale;
import java.util.Scanner;

public class Program {

    public static void main(String[] args) {
        Locale.setDefault(Locale.US);
        Scanner sc = new Scanner(System.in);


        Rectangle rectangle = new Rectangle();
        System.out.println("Enter rectangle width and height:");
        rectangle.width = sc.nextDouble();
        rectangle.height = sc.nextDouble();

        rectangle.area();
        rectangle.perimeter();
        rectangle.diagonal();

        System.out.printf("AREA: %.2f%n ", rectangle.area());
        System.out.printf("PERIMETER: %.2f%n ", rectangle.perimeter());
        System.out.printf("DIAGONAL: %.2f%n ", rectangle.diagonal());


        sc.close();
    }
}
