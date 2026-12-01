import java.io.*;
import java.util.*;

class Sample1 {

	public static void main(String args[]) {

		System.out.println("Enter the tomato's Kgs available");
		Scanner s = new Scanner(System.in);

		int weight = s.nextInt();

		int target = 40000;

		int perKg = target / weight;

		int ans = weight * perKg;

		System.out.println(ans);

	}
}