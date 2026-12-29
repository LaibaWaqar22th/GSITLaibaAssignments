//package dailyassignment;

import java.util.Scanner;

public class Program5_Factorial {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		Scanner sc= new Scanner(System.in);
		
		System.out.print("Enter a number:");
		
		int num=sc.nextInt();
//		int num=7;
		
		int factorial=1;
		String factorialStr="";
		
		while(num>=1)
		{
			factorial=factorial*(num);
			factorialStr="*"+num+factorialStr;
			num--;
		}

		System.out.println(factorialStr.substring(1)+" = "+factorial);
		sc.close();
	}

}
