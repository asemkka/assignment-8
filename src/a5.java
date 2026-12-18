import java.util.Scanner;

class BankAccount {
    String accountNumber;
    int balance;

    BankAccount(String accountNumber, int balance) {
        this.accountNumber = accountNumber;
        this.balance = balance;
    }

    BankAccount(int balance) {
        this.accountNumber = "default";
        this.balance = balance;
    }

    void deposit(int amount) {
        balance += amount;
    }

    void withdraw(int amount) {
        balance -= amount;
    }
}

public class a5 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        if (!scanner.hasNextInt()) {
            scanner.close();
            return;
        }

        int initialBalance = scanner.nextInt();
        BankAccount account = new BankAccount(initialBalance);

        while (scanner.hasNext()) {
            String command = scanner.next();
            if (!scanner.hasNextInt()) {
                break;
            }
            int amount = scanner.nextInt();

            if (command.equalsIgnoreCase("deposit")) {
                account.deposit(amount);
            } else if (command.equalsIgnoreCase("withdraw")) {
                account.withdraw(amount);
            }
        }

        System.out.println(account.balance);
        scanner.close();
    }
}
