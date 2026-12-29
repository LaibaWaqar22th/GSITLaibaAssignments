package dailyassignment2;

public class Program11_FindFirstFactorUsingForLoop {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		int num=36;
		
		for(int i=1;i<=num;i++)
		{
			if(num%i==0 && i>5)
			{
				System.out.println(i);
				break;
			}
		}
	}

}
