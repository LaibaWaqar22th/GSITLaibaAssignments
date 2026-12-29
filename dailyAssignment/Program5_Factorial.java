//package dailyassignment;

public class Program5_Factorial {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
				
		int num=7;
		
		int factorial=1;
		
		while(num>=1)
		{
			factorial=factorial*(num);
			if(num>1)
			System.out.print(num+"*");
			else
				System.out.print(num);
			num--;
		}
		
		System.out.println(" = "+factorial);

	}

}
