import java.io.*;

class class1{

	public int a,b,c;
	
	public void initialise() {
		
		a=1210;
		b=212;

		}
	public void addition() {
		c = a+b;
		System.out.println("Addition ans : "+c);

		}
}

class class2 extends class1{
	
	public void substraction() {
		c=a-b;
		System.out.println("Substraction ans : "+c);
		

		}


	}

class class3 extends class2{

	public void multiplication(){
		c=a*b;
		System.out.println("Multiplication ans : "+c);
		

	}


}
	
class multiLevel{

	public static void main(String [] args){

	class3 obj = new class3();
	obj.initialise();
	obj.addition();
	obj.substraction();
	obj.multiplication();


	}
	



}

