
import java.util.*;

public class Day_9 {

    public static void main(String[] args) {

        // 1. Predefined course list using List.of()
        List<String> courses = List.of(
            "Java Programming",
            "Python",
            "Data Structures",
            "Database Management",
            "Machine Learning"
        );

        // 2. Store student details using Map.of()
        Map<Integer, String> students = Map.of(
            101, "Soumith",
            102, "Rahul",
            103, "   ",
            104, "Priya"
        );

        // 3. Display all available courses
        System.out.println("AVAILABLE COURSES:");
        for (String course : courses) {
            System.out.println(course);
        }

        System.out.println("\n------------------------");

        // 4. Retrieve student using ID
        int searchId = 101;

        System.out.println("SEARCHING STUDENT:");

        if (students.containsKey(searchId)) {
            System.out.println("Student Name: " + students.get(searchId));
        } else {
            System.out.println("Student not found!");
        }

        System.out.println("\n------------------------");

        // 5. Check blank names using isBlank()
        System.out.println("CHECKING BLANK NAMES:");

        for (String name : students.values()) {
            if (name.isBlank()) {
                System.out.println("Found a blank student name!");
            }
        }

        System.out.println("\n------------------------");

        // 6. Remove unnecessary spaces using strip()
        String studentName = "   Soumith   ";

        System.out.println("Original Name: [" + studentName + "]");
        System.out.println("After strip(): [" + studentName.strip() + "]");

        System.out.println("\n------------------------");

        // 7. Welcome message using repeat()
        System.out.println("WELCOME MESSAGE:");
        System.out.println("=".repeat(35));
        System.out.println("Welcome to College Registration System!");
        System.out.println("=".repeat(35));

        System.out.println("\n------------------------");

        // 8. Display courses using lines()
        String courseDetails =
                "Java Programming\n" +
                "Python\n" +
                "Data Structures\n" +
                "Database Management\n" +
                "Machine Learning";

        System.out.println("COURSES USING lines():");

        courseDetails.lines().forEach(System.out::println);

        System.out.println("\n------------------------");

        // BONUS 1: Try adding a course
        try {
            courses.add("Cloud Computing");
        } catch (UnsupportedOperationException e) {
            System.out.println("Course addition failed: " + e);
        }

        // BONUS 2: Try updating student name
        try {
            students.put(101, "Dheeraj");
        } catch (UnsupportedOperationException e) {
            System.out.println("Student update failed: " + e);
        }
    }
}
