import java.util.*;

class Shopping{
    public static void main(String [] args){
        int balance=5000;
        Scanner sc =new Scanner(System.in);

        while(balance>0){
            System.out.println("Enter the price of Product");
            int price= sc.nextInt();
            if (price > balance) {
                System.out.println("Insufficient balance!");
                continue;
            }
            
            balance-=price;
            if(balance==0){
                System.out.println("You have completed your budget");
            }
        }
        
    }
}