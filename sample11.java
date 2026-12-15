import java.io.*;

class myclass
//final class myclass1
{

  public final int a=100;
  // public final int a=100;

  public void method1()
  //public final void method1()
  {
     a=200; //final variable cannot be modified
  }


}

class myclass2 extends myclass1 //final class cannot be extended
{

 public void method1() //final method cannot be override
  {
     System.out.println(" overriding method1 of myclass1 ");
  }



}

class sample11
{

  public static void main(String []args)
  {
       
  }

}