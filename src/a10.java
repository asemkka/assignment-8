import java.util.ArrayList;
import java.util.Scanner;

class Book {
    String title;
    String author;
    int year;

    Book(String title, String author, int year) {
        this.title = title;
        this.author = author;
        this.year = year;
    }
}

public class a10 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        int n = scanner.nextInt();
        scanner.nextLine(); // съедаем перевод строки после числа n

        ArrayList<Book> books = new ArrayList<>();

        for (int i = 0; i < n; i++) {
            String line = scanner.nextLine().trim();
            if (line.isEmpty()) {
                i--;
                continue;
            }

            String[] parts = line.split("\\s+");
            int year = Integer.parseInt(parts[parts.length - 1]);
            String author = parts[parts.length - 2];

            StringBuilder titleBuilder = new StringBuilder();
            for (int j = 0; j < parts.length - 2; j++) {
                if (j > 0) {
                    titleBuilder.append(" ");
                }
                titleBuilder.append(parts[j]);
            }

            books.add(new Book(titleBuilder.toString(), author, year));
        }

        for (Book b : books) {
            if (b.year > 2000) {
                System.out.println(b.title + " " + b.author + " " + b.year);
            }
        }

        scanner.close();
    }
}