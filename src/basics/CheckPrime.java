package basics;

import java.util.Scanner;

public class CheckPrime {
	
	public static boolean checkPrime(int input) {
		boolean isPrime=true;
		
		if(input<=1) {
			isPrime=false;
		}
			else {
				for(int i=2;i<=input/2;i++) {
					if(input%i==0) {
						isPrime=false;
						break;
					}
				}
			}
		return isPrime;
		}

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter Input");
		int input=sc.nextInt();
		
		if(checkPrime(input)==true) {
			System.out.println("Prime");
		}else {
			System.out.println("Not Prime");
		}
		
		sc.close();

	}

}
