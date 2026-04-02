package basics;

import java.util.Scanner;

public class Swapping2Numbers {
	
	public static void swapWithTemp(int num1, int num2) {
		System.out.println("Before swap num1 is "+num1+", num 2 is "+num2);
		int temp=num1;
		num1=num2;
		num2=temp;
		System.out.println("After swap num1 is "+num1+", num 2 is "+num2);
	}
	
	public static void swapWithoutTemp(int num1, int num2) {
		System.out.println("Before swap num1 is "+num1+", num 2 is "+num2);
		num1=num1+num2;
		num2=num1-num2;
		num1=num1-num2;
		System.out.println("After swap num1 is "+num1+", num 2 is "+num2);
	}

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		Scanner sc=new Scanner(System.in);
		
		System.out.println("Enter two numbers");
		int num1=sc.nextInt();
		int num2=sc.nextInt();
		
		swapWithoutTemp(num1, num2);
		
		swapWithTemp(num1, num2);
		
		sc.close();

	}

}
