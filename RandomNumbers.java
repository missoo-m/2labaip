import java.util.Random;
import java.util.Arrays;

public class RandomNumbers {
    public static void main(String[] args) {
        Random rand = new Random();
        int[] numbers = new int[5];
        for (int i = 0; i < 5; i++) {
            numbers[i] = rand.nextInt(100) + 1;
        }

        System.out.println("Случайные числа:");
        System.out.println(Arrays.toString(numbers));

        Arrays.sort(numbers);
        System.out.println("Отсортированные числа:");
        System.out.println(Arrays.toString(numbers));
    }
}




