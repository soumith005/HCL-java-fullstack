
import java.time.*;
import java.util.Optional;

public class Main {

    public static void main(String[] args) {

        // Optional Example
        String username = null;
        String name = "Eswar";

        Optional<String> user1 = Optional.of(name);
        System.out.println(user1.get());

        Optional<String> user2 = Optional.ofNullable(username);
        System.out.println(user2.orElse("Username is not available"));

        Optional<String> user3 = Optional.empty();
        System.out.println(user3.orElse("There is no data"));

        // LocalDate Example
        LocalDate driveDate = LocalDate.of(2026, 11, 19);

        System.out.println("Drive date: " + driveDate);
        System.out.println("Day of week: " + driveDate.getDayOfWeek());
        System.out.println("Day of Month: " + driveDate.getDayOfMonth());
    }
}
