package basics;

import java.util.Scanner;

public class GenerateFibonacci {
	
	public static void fibonacciGenerator(int input) {
		int firstTerm=0, secondTerm=1, nextTerm;
		
		for(int i=1;i<=input;i++) {
			System.out.println(firstTerm);
			
			nextTerm=firstTerm+secondTerm;
			firstTerm=secondTerm;
			secondTerm=nextTerm;
		}
		
	}

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		Scanner sc=new Scanner(System.in);
		
		System.out.println("Enter Input");
		
		int input=sc.nextInt();
		
		fibonacciGenerator(input);
		
		sc.close();

	}

}
