//package dailyassignment;

public class Program3_CasesLoop {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		int num1=65;
		int num2=97;
		char char1=(char)num1;
		char char2=(char)num2;
		int count=0;
		
		while(count<5)
		{
			System.out.println(char1+""+char2);
			num1++;
			num2++;
			char1=(char)num1;
			char2=(char)num2;
			count++;
		}
		
		//OR
		
		char bigAlpha='A';
		char smallAlpha='a';
		
		while(bigAlpha<='E' && smallAlpha<='e')
		{
			System.out.println(bigAlpha+""+smallAlpha);
			bigAlpha++;
			smallAlpha++;
		}

	}

}
