import java.io.*;

class myclass{

private int a,b,c;


public myclass(){

		a=100;
		b=50;



	}

public myclass (int x, int y){

a=x;
b=y;


}

public void addition(){

c=a+b;
System.out.println(c);

}


}

class constructor2{

	 public static void main(String []args){

		myclass m1= new myclass();
		myclass m2= new myclass(2029,3113);
		
		m1.addition();
		m2.addition();




	}


}