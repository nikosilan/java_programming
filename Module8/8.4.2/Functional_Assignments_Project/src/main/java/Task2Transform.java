import java.util.Arrays;
import java.util.List;
import java.util.function.IntUnaryOperator;
import java.util.function.Predicate;

public class Task2Transform {
    public static void main(String[] args) {
        List<Integer> numbers = Arrays.asList(1, 2, 3, 4, 5, 6, 7, 8, 9, 10);

        Predicate<Integer> isOdd = n -> n % 2 != 0;
        IntUnaryOperator doubleValue = n -> n * 2;

        int sum = numbers.stream()
                .filter(isOdd)
                .mapToInt(Integer::intValue)
                .map(doubleValue)
                .sum();

        System.out.println("Original list: " + numbers);
        System.out.println("Sum of doubled odd numbers: " + sum);
    }
}
