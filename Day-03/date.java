import java.time.DayOfWeek;
import java.time.LocalDate;
import java.util.*;

enum WeekDay {
    MONDAY,
    TUESDAY,
    WEDNESDAY,
    THURSDAY,
    FRIDAY,
    SATURDAY,
    SUNDAY
}

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter date (yyyy-mm-dd): ");
        String input = sc.nextLine();
        

        // Read date
        LocalDate date = LocalDate.parse(input);

        // Add 30 days
        LocalDate newDate = date.plusDays(30);

        // Get day of week
        WeekDay day = WeekDay.valueOf(newDate.getDayOfWeek().name());

        // If Saturday, move to Monday
        if (day == WeekDay.SATURDAY) {
            newDate = newDate.plusDays(2);
        }
        // If Sunday, move to Monday
        else if (day == WeekDay.SUNDAY) {
            newDate = newDate.plusDays(1);
        }

        System.out.println("Final Date: " + newDate);
        System.out.println("Day: " + newDate.getDayOfWeek());

        sc.close();
    }
}