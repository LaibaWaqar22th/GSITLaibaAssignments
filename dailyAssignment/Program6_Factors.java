//package dailyassignment;

public class Program6_Factors {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		int num=12;
		int div=1;
		String factors="";
		
		System.out.println("Factors of "+num+" :");
		
		while(div<=num)
		{
			if(num%div==0)
				if(div!=1)
				factors=factors+", "+div;
				else
					factors=factors+div;
			div++;
		}
		System.out.println(factors);
	}

}
