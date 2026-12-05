import java.util.Arrays;

public class simpleSort {
    public static void main(String[] args) {
        int[] numbers = {20, 34, 32, 21, 75, 98, 21, 98};

        for (int i = 0; i < numbers.length; i++) {
            for (int j = i + 1; j < numbers.length; j++) {
             
                if (numbers[i] > numbers[j]) {
                    int temp = numbers[i];
                    numbers[i] = numbers[j];
                    numbers[j] = temp;
                }
            }
        }

        System.out.println(Arrays.toString(numbers));
    }
}