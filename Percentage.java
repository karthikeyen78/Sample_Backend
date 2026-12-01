import java.util.*;

class Percentage {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.println("Enter College Fees:");
        int fees = sc.nextInt();

        System.out.println("Enter marks:");
        int marks = sc.nextInt();

        int scholarship =0;

        if(marks>=95 && marks<=100){
            scholarship=100;
        }

        else if(marks>=90 && marks<=94){
            scholarship=75;
        }

         else if(marks>=80 && marks<=89){
            scholarship=50;
        }

         else if(marks>=70 && marks<=79){
            scholarship=25;
        }

         else {
            scholarship=0;
        }

        int scholarshipAmount=scholarship * fees/100;

        int totalFees= fees-scholarshipAmount;

        System.out.println(totalFees);





    
        
    }
}
