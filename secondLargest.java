
import java.io.*;
import java.util.*;


class secondLargest {
    public static void main(String[] args) {

        int[] numbers = {20, 34, 32, 21, 75, 98, 21, 98};

        int largest = Integer.MIN_VALUE;
        int second = Integer.MIN_VALUE;

        for (int i = 0; i < numbers.length; i++) {

            if (numbers[i] > largest) {

                second = largest;
                largest = numbers[i];

            } else if (numbers[i] > second && numbers[i] < largest) {

                second = numbers[i];

            }
        }

      System.out.println(second);
}

}

         
