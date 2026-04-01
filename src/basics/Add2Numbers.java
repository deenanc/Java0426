package basics;

import java.util.Scanner;

public class Add2Numbers {
	
	public static int sumOfTwoNumbers(int num1, int num2) {
		int sum=num1+num2;
		return sum;
	}

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		Scanner sc=new Scanner(System.in);
		
		int num1=sc.nextInt();
		int num2=sc.nextInt();
		
		System.out.println(sumOfTwoNumbers(num1, num2));
		
		sc.close();

	}

}
