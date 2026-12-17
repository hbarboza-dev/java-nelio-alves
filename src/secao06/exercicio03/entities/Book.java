package secao06.exercicio03.entities;

public class Book {
        private int code;
        private String title;
        private int totalCopies;
        private int availableCopies;

        public Book(int code, String title, int totalCopies) {
            this.code = code;
            this.title = title;
            this.totalCopies = totalCopies;
            this.availableCopies = totalCopies;
        }

        public Book(int code, String title) {
            this(code, title, 1);
        }

        public int getCode() {
            return code;
        }

        public String getTitle() {
            return title;
        }

        public void setTitle(String title) {
            this.title = title;
        }

        public int getTotalCopies() {
            return totalCopies;
        }

        public int getAvailableCopies() {
            return availableCopies;
        }

        public void loan(int amount) {
            if (amount > availableCopies) {
                System.out.println("Not enough copies available!");
            } else {
                availableCopies -= amount;
            }
        }

        public void giveBack(int amount) {
            if (availableCopies + amount > totalCopies) {
                System.out.println("Invalid return!");
            } else {
                availableCopies += amount;
            }
        }

        public String toString() {
            return "Book " + code + ", Title: " + title + ", Available: " + availableCopies + "/" + totalCopies;
        }
    }
