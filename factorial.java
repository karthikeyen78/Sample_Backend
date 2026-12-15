import java.io.*;


class factorial{

	public static int factorial(int n){
	
	if (n==1){
		return 1;

		}
	return n*factorial (n-1);



	}

	public static void main(String [] args){
	
	int result = factorial(9);
	System.out.println(result);


	}


}