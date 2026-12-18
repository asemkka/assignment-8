import java.util.Locale;
import java.util.Scanner;

class ExamStudent {
    String name;
    int mathScore;
    int physicsScore;
    int chemistryScore;

    ExamStudent(String name, int mathScore, int physicsScore, int chemistryScore) {
        this.name = name;
        this.mathScore = mathScore;
        this.physicsScore = physicsScore;
        this.chemistryScore = chemistryScore;
    }

    double average() {
        return (mathScore + physicsScore + chemistryScore) / 3.0;
    }

    boolean hasPassed() {
        return mathScore >= 50 && physicsScore >= 50 && chemistryScore >= 50;
    }
}

public class a7 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        scanner.useLocale(Locale.US);

        int n = scanner.nextInt();

        for (int i = 0; i < n; i++) {
            String name = scanner.next();
            int math = scanner.nextInt();
            int physics = scanner.nextInt();
            int chemistry = scanner.nextInt();

            ExamStudent s = new ExamStudent(name, math, physics, chemistry);
            if (s.hasPassed()) {
                System.out.printf(Locale.US, "%s %.1f%n", s.name, s.average());
            }
        }

        scanner.close();
    }
}