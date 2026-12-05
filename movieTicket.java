import java.util.*;

class movieTicket {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.println("Enter Customer Age:");
        int age = sc.nextInt();

        int price = 200;
        int discount = 0;

        if(age < 5) {
            discount = 100;
        }

        else if(age >= 5 && age <= 12) {
            discount = 50;
        }

        else if(age >= 13 && age <= 17) {
            discount = 25;
        }

        else if(age >= 18 && age <= 59) {
            discount = 0;
        }

        else {
            discount = 40;
        }

        int discountAmount = discount * price / 100;

        int totalPrice = price - discountAmount;

        System.out.println("Ticket Price: Rs. " + totalPrice);

    }
}