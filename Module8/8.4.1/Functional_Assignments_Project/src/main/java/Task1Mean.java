import java.util.Arrays;

public class Task1Mean {
    public static void main(String[] args) {
        int[] numbers = {10, 20, 30, 40, 50};

        double mean = Arrays.stream(numbers)
                .average()
                .orElse(0.0);

        System.out.println("Array: " + Arrays.toString(numbers));
        System.out.println("Mean: " + mean);
    }
}
