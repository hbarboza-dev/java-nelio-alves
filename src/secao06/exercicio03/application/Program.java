package secao06.exercicio03.application;

import secao06.exercicio03.entities.Book;

import java.util.Locale;
import java.util.Scanner;

public class Program {

    public static void main(String[] args) {

        Locale.setDefault(Locale.US);
        Scanner sc = new Scanner(System.in);
        Book book1;
        Book book2;

        System.out.print("Enter book code: ");
        int code = sc.nextInt();
        sc.nextLine();
        System.out.print("Enter title: ");
        String title = sc.nextLine();
        System.out.print("Is there more than one copy (y/n)? ");
        char response = sc.next().charAt(0);
        if (response == 'y') {
            System.out.print("Enter number of copies: ");
            int copies = sc.nextInt();
            book1 = new Book(code, title, copies);
        } else {
            book1 = new Book(code, title);
        }
        System.out.println();
        System.out.println("Book data:");
        System.out.println(book1);

        System.out.println();
        System.out.print("Enter book code: ");
        code = sc.nextInt();
        sc.nextLine();
        System.out.print("Enter title: ");
        title = sc.nextLine();
        System.out.print("Is there more than one copy (y/n)? ");
        response = sc.next().charAt(0);
        if (response == 'y') {
            System.out.print("Enter number of copies: ");
            int copies = sc.nextInt();
            book2 = new Book(code, title, copies);
        } else {
            book2 = new Book(code, title);
        }
        System.out.println();
        System.out.println("Book data:");
        System.out.println(book2);

        System.out.println();
        System.out.print("Enter number of copies to lend (book 1): ");
        book1.loan(sc.nextInt());
        System.out.println("Updated book data:");
        System.out.println(book1);

        System.out.println();
        System.out.print("Enter number of copies to lend (book 2): ");
        book2.loan(sc.nextInt());
        System.out.println("Updated book data:");
        System.out.println(book2);

        System.out.println();
        System.out.print("Enter number of copies to return (book 1): ");
        book1.giveBack(sc.nextInt());
        System.out.println("Updated book data:");
        System.out.println(book1);

        sc.close();
    }
}