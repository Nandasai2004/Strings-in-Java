package strings_pratice;
import java.util.*;

public class palindrome {
	public static void main(String[]args) {
		Scanner sc = new Scanner(System.in);
		System.out.print("Enter a string:");
		String name = sc.nextLine();
		
		String reversed = "";
		
		for(int i=name.length()-1;i>=0;i--) {
			reversed += name.charAt(i);
			
		}
		if(name.contains(reversed)) {
			System.out.println("The string is palnindrome");
		}else {
			System.out.println("The string is not a palindrome");
		}
	}

}
