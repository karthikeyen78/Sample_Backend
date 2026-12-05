public class armstrongno {
    public static void main(String[] args) {
        for (int num = 100; num <= 999; num++) {
            int temp = num;
            int sum = 0;

            while (temp > 0) {
                int remainder = temp % 10;
                sum += remainder * remainder * remainder;
                temp /= 10;
            }

            if (sum == num) {
                System.out.println(num);
            }
        }
    }
}
