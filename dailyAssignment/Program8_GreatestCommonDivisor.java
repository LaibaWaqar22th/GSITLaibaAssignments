//package dailyassignment;

public class Program8_GreatestCommonDivisor {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		
		int num1=24;
		int num2=36;
		
		int div=1;
		int gcd=1;
		
		while(div<= num1 && div<=num2 ) {
			if(num1%div==0 && num2%div==0)
				gcd= div;
			div++;
		}
		System.out.println("GCD = "+gcd);
		
	}

}
