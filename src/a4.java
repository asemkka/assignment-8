import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

class Temperature {
    String city;
    int value;

    Temperature(String city, int value) {
        this.city = city;
        this.value = value;
    }

    int getTemperature() {
        return value;
    }

    @Override
    public String toString() {
        return city + " " + value;
    }
}

public class a4 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        int n = scanner.nextInt();
        List<Temperature> records = new ArrayList<>();

        for (int i = 0; i < n; i++) {
            String city = scanner.next();
            int value = scanner.nextInt();
            records.add(new Temperature(city, value));
        }

        if (records.isEmpty()) {
            scanner.close();
            return;
        }

        int maxTemp = records.get(0).getTemperature();
        for (Temperature t : records) {
            if (t.getTemperature() > maxTemp) {
                maxTemp = t.getTemperature();
            }
        }

        for (Temperature t : records) {
            if (t.getTemperature() == maxTemp) {
                System.out.println(t);
            }
        }

        scanner.close();
    }
}