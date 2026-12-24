//package weeklyassignment.assignment1;

public class Question9_LetterCase {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		char letter='G';
		int asciivalue=letter;
		if(asciivalue>=65 && asciivalue<=90)
			System.out.println(letter+" is an uppercase letter.");
		else if(asciivalue>=97 && asciivalue<=122)
			System.out.println(letter+" is a lowercase letter.");
		else
			System.out.println(letter+" is not an English alphabet.");
		
	}

}
