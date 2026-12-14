
import java.util.*;

public class Main {

    public static void main(String[] args) {

        List<Employee> employees = Arrays.asList(
            new Employee(1, "Ram", "IT", 50000),
            new Employee(2, "lakshman", "HR", 30000),
            new Employee(3, "abhi", "IT", 70000),
            new Employee(4, "jayakrishna", "Finance", 45000),
            new Employee(5, "roy", "HR", 60000),
            new Employee(6, "sheruBhai", "IT", 55000)
        );

        // 1. FILTER
        System.out.println("\nFILTER:");
        employees.stream()
            .filter(e -> e.salary > 50000)
            .forEach(System.out::println);

        // 2. MAP
        System.out.println("\nMAP:");
        employees.stream()
            .map(e -> e.name)
            .forEach(System.out::println);

        // 3. SORTED
        System.out.println("\nSORTED:");
        employees.stream()
            .sorted(Comparator.comparingDouble(e -> e.salary))
            .forEach(System.out::println);

        // 4. DISTINCT
        System.out.println("\nDISTINCT:");
        employees.stream()
            .map(e -> e.name)
            .distinct()
            .forEach(System.out::println);

        // 5. SKIP
        System.out.println("\nSKIP:");
        employees.stream()
            .skip(2)
            .forEach(System.out::println);

        // 6. LIMIT
        System.out.println("\nLIMIT:");
        employees.stream()
            .limit(3)
            .forEach(System.out::println);

        // 7. PEEK
        System.out.println("\nPEEK:");
        employees.stream()
            .peek(e -> System.out.println("Processing: " + e.name))
            .filter(e -> e.salary > 50000)
            .forEach(System.out::println);

        // 8. FLATMAP
        System.out.println("\nFLATMAP:");

        List<List<String>> departments = Arrays.asList(
            Arrays.asList("Ravi", "Kiran"),
            Arrays.asList("Raj", "Sai"),
            Arrays.asList("Arjun", "Ram")
        );

        departments.stream()
            .flatMap(list -> list.stream())
            .forEach(System.out::println);

        // 9. DROPWHILE
        System.out.println("\nDROPWHILE:");
        employees.stream()
            .dropWhile(e -> e.salary < 50000)
            .forEach(System.out::println);
    }
}
