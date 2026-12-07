import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class Task2Demo {
    public static void main(String[] args) {
        List<Integer> numbers = new ArrayList<>(Arrays.asList(10, 5, 8, 20, 15, 3, 12));

        numbers.removeIf(n -> n % 2 == 0);
        System.out.println("After removing even numbers (odd only): " + numbers);

        numbers.replaceAll(n -> n * 2);
        System.out.println("After doubling odd numbers: " + numbers);

        int[] sumHolder = {0};
        numbers.forEach(n -> sumHolder[0] += n);
        System.out.println("Sum of numbers: " + sumHolder[0]);
    }
}
