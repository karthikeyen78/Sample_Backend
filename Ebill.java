
import java.io.*;
import java.util.*;

class Ebill {

        public static void main(String args[]) {

                System.out.println("Enter your EB Units");

                Scanner s = new Scanner(System.in);

                int unit = s.nextInt();

                if (unit <= 100) {

                        System.out.println("Your Bill is Zero");

                } else if (unit >= 101 && unit <= 200) {

                        unit = unit * 2;
                        System.out.println(unit);

                } else if (unit >= 201 && unit <= 300) {

                        unit = unit * 3;
                        System.out.println(unit);

                } else if (unit >= 301 && unit <= 400) {

                        unit = unit * 4;
                        System.out.println(unit);

                } else {

                        System.out.println("Units above 400");
			unit =unit*5;
			 System.out.println(unit);
			

                }

                s.close();
        }
}
