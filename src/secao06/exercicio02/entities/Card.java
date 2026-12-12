package secao06.exercicio02.entities;

public class Card {
    private int cardNumber;
    private String nameStudent;
    private double balance;

    public Card(int cardNumber, String nameStudent) {
        this.cardNumber = cardNumber;
        this.nameStudent = nameStudent;
    }

    public Card (int cardNumber, String nameStudent, double initialValue) {
        this.cardNumber = cardNumber;
        this.nameStudent = nameStudent;
        deposit(initialValue);
    }

    public int getCardNumber() {
        return cardNumber;
    }

    public String getNameStudent() {
        return nameStudent;
    }

    public void setNameStudent(String nameStudent) {
        this.nameStudent = nameStudent;
    }

    public double getBalance() {
        return balance;
    }

    public void deposit(double amount) {
        balance += amount;
    }

    public void buy (double amount) {
        if (balance < amount + 1.50) {
            System.out.println("Insufficient balance!");
        } else {
            balance -= amount + 1.50;
        }
    }

    public String toString() {
        return "Card " + cardNumber + ", Student: " + nameStudent + ", Balance: $ " + String.format("%.2f", balance);
    }

}
