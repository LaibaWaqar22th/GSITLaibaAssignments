//package dailyassignment;

import java.util.Scanner;

public class Program8_GreatestCommonDivisor {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		Scanner sc= new Scanner(System.in);
		
//		int num1=24;
//		int num2=36;
		
		System.out.print("Enter first number: ");
		int num1=sc.nextInt();
		
		System.out.print("Enter second number: ");
		int num2=sc.nextInt();
		
		int div=1;
		int gcd=1;
		
		while(div<= num1 && div<=num2 ) {
			if(num1%div==0 && num2%div==0)
				gcd= div;
			div++;
		}
		System.out.println("GCD = "+gcd);
		
		sc.close();

	}

}
