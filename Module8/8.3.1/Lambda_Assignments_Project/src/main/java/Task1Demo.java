import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;

public class Task1Demo {
    public static void main(String[] args) {
        List<Person> people = new ArrayList<>();
        people.add(new Person("Alice", 25, "New York"));
        people.add(new Person("Bob", 30, "London"));
        people.add(new Person("Charlie", 22, "New York"));
        people.add(new Person("Diana", 35, "Paris"));

        people.sort(Comparator.comparingInt(Person::getAge));
        System.out.println("Sorted by age:");
        people.forEach(System.out::println);

        people.removeIf(p -> !p.getCity().equals("New York"));
        System.out.println("\nFiltered (only New York):");
        people.forEach(System.out::println);
    }
}
