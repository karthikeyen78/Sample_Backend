class Armstrong {

    public boolean isArmstrong(int num) {
        int length = String.valueOf(num).length();
        int sum = 0;
        int temp = num;

        while (temp > 0) {
            int digit = temp % 10;
            int x = 1;
            for (int i = 0; i < length; i++) {
                x *= digit;
            }
            sum += x;
            temp = temp / 10;
        }

        return sum == num;
    }
}

class armstrongno {
    public static void main(String[] args) {
        Armstrong obj = new Armstrong();
        System.out.println(obj.isArmstrong(407));
    }
}