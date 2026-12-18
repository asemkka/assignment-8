import java.util.Locale;
import java.util.Scanner;

class Circle {
    double radius;

    Circle(double radius) {
        this.radius = radius;
    }

    double area() {
        return Math.PI * radius * radius;
    }

    double circumference() {
        return 2 * Math.PI * radius;
    }
}

public class a6 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        scanner.useLocale(Locale.US);

        int n = scanner.nextInt();

        for (int i = 0; i < n; i++) {
            double r = scanner.nextDouble();
            Circle c = new Circle(r);
            System.out.printf(Locale.US, "%.2f %.2f%n", c.area(), c.circumference());
        }

        scanner.close();
    }
}
