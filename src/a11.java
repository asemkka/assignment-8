import java.time.LocalDate;
import java.time.format.TextStyle;
import java.time.temporal.ChronoUnit;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Locale;

class Date implements Comparable<Date> {
    int day;
    int month;
    int year;

    Date() {
        this.day = 1;
        this.month = 1;
        this.year = 2000;
    }

    Date(int day, int month, int year) {
        this.day = day;
        this.month = month;
        this.year = year;
    }

    private boolean isLeapYear(int y) {
        return (y % 4 == 0 && y % 100 != 0) || (y % 400 == 0);
    }

    boolean isValidDate() {
        if (year < 1 || month < 1 || month > 12 || day < 1) {
            return false;
        }

        int maxDays;
        if (month == 2) {
            maxDays = isLeapYear(year) ? 29 : 28;
        } else if (month == 4 || month == 6 || month == 9 || month == 11) {
            maxDays = 30;
        } else {
            maxDays = 31;
        }

        return day <= maxDays;
    }

    void updateDate(int d, int m, int y) {
        Date temp = new Date(d, m, y);
        if (temp.isValidDate()) {
            this.day = d;
            this.month = m;
            this.year = y;
            System.out.print("Updated date: ");
            printDate();
        } else {
            System.out.println("Error: invalid date " + d + "/" + m + "/" + y + ". Date was not updated.");
        }
    }

    String getDayOfWeek() {
        if (!isValidDate()) {
            return "Invalid date";
        }
        LocalDate localDate = LocalDate.of(year, month, day);
        return localDate.getDayOfWeek().getDisplayName(TextStyle.FULL, Locale.ENGLISH);
    }

    long calculateDifference(Date otherDate) {
        if (!this.isValidDate() || !otherDate.isValidDate()) {
            System.out.println("Error: cannot calculate difference for an invalid date.");
            return -1;
        }
        LocalDate d1 = LocalDate.of(this.year, this.month, this.day);
        LocalDate d2 = LocalDate.of(otherDate.year, otherDate.month, otherDate.day);
        return Math.abs(ChronoUnit.DAYS.between(d1, d2));
    }

    void printDate() {
        String[] months = {
                "January", "February", "March", "April", "May", "June",
                "July", "August", "September", "October", "November", "December"
        };
        if (!isValidDate()) {
            System.out.println("Error: invalid date (" + day + "/" + month + "/" + year + ")");
            return;
        }
        System.out.println(months[month - 1] + " " + day + ", " + year);
    }

    @Override
    public int compareTo(Date other) {
        if (this.year != other.year) {
            return Integer.compare(this.year, other.year);
        }
        if (this.month != other.month) {
            return Integer.compare(this.month, other.month);
        }
        return Integer.compare(this.day, other.day);
    }
}

public class a11 {
    public static void main(String[] args) {
        // 1. Создаем валидные и невалидные даты
        Date d1 = new Date(29, 2, 2024); // валидная (високосный год)
        Date d2 = new Date(1, 1, 2023);  // валидная
        Date d3 = new Date(15, 5, 2023); // валидная
        Date invalid1 = new Date(29, 2, 2023); // невалидная (не високосный)
        Date invalid2 = new Date(32, 13, 2024); // невалидная

        System.out.println("d1 valid: " + d1.isValidDate());
        d1.printDate();
        System.out.println("invalid1 valid: " + invalid1.isValidDate());
        invalid1.printDate();
        System.out.println("invalid2 valid: " + invalid2.isValidDate());
        invalid2.printDate();

        // 2. День недели
        System.out.println("Day of week for d1: " + d1.getDayOfWeek());
        System.out.println("Day of week for invalid1: " + invalid1.getDayOfWeek());

        // 3. Разница между датами
        long diff = d1.calculateDifference(d2);
        if (diff >= 0) {
            System.out.println("Difference in days: " + diff);
        }
        d1.calculateDifference(invalid2); // проверка сообщения об ошибке

        // 4. Обновление даты
        d2.updateDate(31, 2, 2023); // ошибка
        d2.updateDate(10, 3, 2022); // успех

        // 5. Сортировка списка дат
        List<Date> dates = new ArrayList<>();
        dates.add(d1);
        dates.add(d2);
        dates.add(d3);
        dates.add(new Date(1, 1, 2023));
        dates.add(new Date(1, 12, 2022));

        Collections.sort(dates);

        System.out.println("Sorted dates:");
        for (Date d : dates) {
            d.printDate();
        }
    }
}