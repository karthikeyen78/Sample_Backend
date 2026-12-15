import java.io.*;


interface iBank1
{

  void deposit();
  void withdraw();
  void upi();

}



class hdfc implements iBank1, iBank2
{

   public void deposit()
   {
     System.out.println(" code for deposit");
   } 

   public void withdraw()
   {
     System.out.println(" code for withdraw");
   }

   public void upi()
   {
     System.out.println(" code for UPI transaction ");
   }  



}

class canara implements iBank1{

	public void deposit(){
		System.out.println("Code for deposit Hdfc")

	}
	public void withdraw(){
		System.out.println("Code for Withdraw Canara")

	}



}


class interface2
{

  public static void main(String []args)
  {
     hdfc h1=new hdfc();
     canara c1=new canara();

     h1.deposit();
     h1.withdraw();
     h1.upi();

	c1.deposit();
	c1.withdraw();

  }

}