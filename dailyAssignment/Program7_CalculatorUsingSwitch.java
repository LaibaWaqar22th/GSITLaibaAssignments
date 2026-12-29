//package dailyassignment;

import java.util.Scanner;

public class Program7_CalculatorUsingSwitch {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		Scanner sc= new Scanner(System.in);

//		int num1=20;
//		int num2=6;
//		char op='%';
		
		System.out.print("Enter first number: ");
		int num1=sc.nextInt();
		
		System.out.print("Enter second number: ");
		int num2=sc.nextInt();

		System.out.print("Enter operator: ");
		char op=sc.next().charAt(0);
		
		switch(op)
		{
		case '+': System.out.println("Result: "+(num1+num2)); break;
		case '-': System.out.println("Result: "+(num1-num2)); break;
		case '/': System.out.println("Result: "+(num1/num2)); break;
		case '%': System.out.println("Result: "+(num1%num2)); break;
		default: System.out.println("Invalid Operator!!!");
		}

		sc.close();
	}

}
