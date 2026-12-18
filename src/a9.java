import java.util.ArrayList;
import java.util.Scanner;

class Employee {
    String name;
    int salary;

    Employee(String name, int salary) {
        this.name = name;
        this.salary = salary;
    }
}

public class a9 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        int n = scanner.nextInt();
        ArrayList<Employee> employees = new ArrayList<>();

        long sum = 0;
        for (int i = 0; i < n; i++) {
            String name = scanner.next();
            int salary = scanner.nextInt();
            employees.add(new Employee(name, salary));
            sum += salary;
        }

        if (n == 0) {
            scanner.close();
            return;
        }

        double average = (double) sum / n;

        for (Employee emp : employees) {
            if (emp.salary > average) {
                System.out.println(emp.name);
            }
        }

        scanner.close();
    }
}