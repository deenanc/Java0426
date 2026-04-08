package basics;

import java.util.Scanner;

public class EvenOrOdd {
	
	public static void oddOREven(int input) {
		
			if(input%2==0) {
				System.out.println("Even");
			}else {
				System.out.println("Odd");
			}
	}

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		Scanner sc=new Scanner(System.in);
		
		System.out.println("Enter input");
		int input=sc.nextInt();
		
		oddOREven(input);
		
		sc.close();

	}

}
