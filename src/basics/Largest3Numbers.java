package basics;

import java.util.Scanner;

public class Largest3Numbers {
	
	public static void findLargest(int num1, int num2, int num3) {
		if(num1>num2&&num1>num3) {
			System.out.println("Largest is "+num1);
		}else if(num2>num1&&num2>num3) {
			System.out.println("Largest is "+num2);
		}else{
			System.out.println("Largest is "+num3);
		}
	}

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		Scanner sc=new Scanner(System.in);
		
		System.out.println("Enter three numbers");
		int num1=sc.nextInt();
		int num2=sc.nextInt();
		int num3=sc.nextInt();
		
		findLargest(num1, num2, num3);
		
		sc.close();

	}

}
