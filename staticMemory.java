import java.io.*;
import java.util.*;

class student{

		public static int count;
		
		public student(){
		count=0;

		}

		public void increment(){
			count ++;

		}

		public void display(){
			System.out.println(" count is " +count);

		}


}


class staticMemory
{

  public static void main(String []args)
   {
      student s1=new student();//s1={count=1, student(), increment(), display()}
      student s2=new student();//s2={count=1, student(), increment(), display()}
      student s3=new student();//s3={count=1, student(), increment(), display()}

     s1.increment();
     s2.increment();
     s3.increment();

     s1.display(); // count = 1
     s2.display(); // count = 1
     s3.display(); // count = 1

  



   }


}