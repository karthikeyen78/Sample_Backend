import java.io.*;

class myclass1
{
  public int a, b, c;         

  public void initialize()
   {
       a=100;
       b=50;
   }

  public void addition()
  {
     c=a+b;
     System.out.println("Addition ans: " + c);
  }

}


class myclass2 extends myclass1
{

  public void subtraction()
   {
      c=a-b;
      System.out.println(" Subtraction ans: " +c);
   }

}

class myclass3 extends myclass2{

	
	c= a*b;
	System.out.println("Multiplication ans: "+c);



}

class multilevel
{


  public static void main(String []args)
   {
        	myclass3 m3=new myclass3(); //m2={ subtraction() }
       	m3.initialize();
       	m3.addition();
        	m3.subtraction();
		m3.multiplication();
   
   }


}