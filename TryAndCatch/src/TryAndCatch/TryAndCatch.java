package TryAndCatch;
import java.util.Scanner;
public class TryAndCatch {

	public static void main(String[] args) {
		int nums [] = new int [10];
		try {
			nums [15] = 20;
			System.out.println("You can't do that!");
		}
		catch (ArrayIndexOutOfBoundsException exc)
		{
			System.out.println("Oops, index is out of bounds!");
		}
		
		
	}

}
