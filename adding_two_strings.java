package strings_pratice;
import java.util.*;

public class adding_two_strings {
	public static void main(String[]args) {
		Scanner sc = new Scanner(System.in);
		System.out.print("Enter the first string:");
		String str1 = sc.nextLine();
		
		System.out.print("Enter the second string:");;
		String str2 = sc.nextLine();
		
		String results = str1.concat(str2);
		
		System.out.println("concatenated strings : "+results);
	}

}
