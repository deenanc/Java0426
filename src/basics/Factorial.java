package basics;

import java.util.Scanner;

public class Factorial {
	
	public static void findFactorial(int input) {
		long factorial=1;
		
		for(int i=1;i<=input;i++) {
			factorial=factorial*i;
		}
		
		System.out.println(factorial);
	}

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		Scanner sc=new Scanner(System.in);
		
		System.out.println("Enter input");
		
		int input=sc.nextInt();
		
		findFactorial(input);
		
		sc.close();

	}

}
