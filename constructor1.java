import java.io.*;

class myclass
{

  private int a, b, c;

  public myclass()
  {
      a=100;
      b=50;
  }

  public void addition()
  {
    c=a+b;
    System.out.println(" result is " + c);
  }


}

class constructor1
{

  public static void main(String []args)
  {

    myclass m1=new myclass();//m1=[]={a=100,b=50,c=150, myclass(), add() }
   
    m1.addition();

  }

}