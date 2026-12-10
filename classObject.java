// import java.io.*;
// import java.util.*;

// class food{

// 	private int price;
// 	private String name;

// public void getDetails(){

// 	System.out.println("Enter the details of your Food Order : ");
// 	Scanner s = new Scanner(System.in);
// 	price = s.nextInt();
// 	name = s.next();

// 	}

// public void displayDetails(){

// 	System.out.println(" price : " + price + " name of food: "+ name );

// }

// }

// class classObject{

// 	public static void main(String [] args){

// 		food food1= new food();
// 		food food2 = new food();

// 		  	food1.getDetails();
//     			food2.getDetails();

//     			food1.displayDetails();
//     			food2.displayDetails();

// 	}

// }

import java.io.*;
import java.util.*;

class movie {

	private int duration;
	private String title;

	public void getDetails() {

		System.out.println("Enter the details of your Movie : ");
		Scanner s = new Scanner(System.in);
		duration = s.nextInt();
		title = s.next();

	}

	public void displayDetails() {

		System.out.println(" duration : " + duration + " title of movie: " + title);

	}

}

class classObject {

	public static void main(String[] args) {

		movie movie1 = new movie();
		movie movie2 = new movie();

		movie1.getDetails();
		movie2.getDetails();

		movie1.displayDetails();
		movie2.displayDetails();

	}

}
