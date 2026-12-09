class OddEven1 {

    void checkNumber() {

        int num = 10;

        if (num % 2 == 0) {
            System.out.println("Even Number");
        } else {
            System.out.println("Odd Number");
        }
    }

    public static void main(String[] args) {

        OddEven1 obj = new OddEven1();
        obj.checkNumber();
    }
}


class OddEven2 {

    void checkNumber(int num) {

        if (num % 2 == 0) {
            System.out.println("Even Number");
        } else {
            System.out.println("Odd Number");
        }
    }

    public static void main(String[] args) {

        OddEven2 obj = new OddEven2();
        obj.checkNumber(15);
    }
}



class OddEven3 {

    String checkNumber() {

        int num = 20;

        if (num % 2 == 0) {
            return "Even Number";
        } else {
            return "Odd Number";
        }
    }

    public static void main(String[] args) {

        OddEven3 obj = new OddEven3();

        String result = obj.checkNumber();

        System.out.println(result);
    }
}




class OddEven4 {

    String checkNumber(int num) {

        if (num % 2 == 0) {
            return "Even Number";
        } else {
            return "Odd Number";
        }
    }

    public static void main(String[] args) {

        OddEven4 obj = new OddEven4();

        String result = obj.checkNumber(25);

        System.out.println(result);
    }
}