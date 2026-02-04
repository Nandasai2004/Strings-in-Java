package strings_pratice;
import java.util.*;

public class upper_lower_cases {
	public static void main(String[]args) {
		Scanner sc = new Scanner(System.in);
		System.out.print("Enter the string1:");
		String name = sc.nextLine();
		
		System.out.println("UpperCase:"+name.toUpperCase());
		
		System.out.println("LowerCase:"+name.toLowerCase());
	}

}
