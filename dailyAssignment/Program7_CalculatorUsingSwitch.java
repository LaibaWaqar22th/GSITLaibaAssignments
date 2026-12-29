//package dailyassignment;

public class Program7_CalculatorUsingSwitch {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		

		int num1=20;
		int num2=6;
		char op='%';
		
		switch(op)
		{
		case '+': System.out.println("Result: "+(num1+num2)); break;
		case '-': System.out.println("Result: "+(num1-num2)); break;
		case '*': System.out.println("Result: "+(num1*num2)); break;
		case '/': System.out.println("Result: "+(num1/num2)); break;
		case '%': System.out.println("Result: "+(num1%num2)); break;
		default: System.out.println("Invalid Operator!!!");
		}

	}

}
