package strings_pratice;
import java.util.*;
public class reverse_a_string {
	public static void main(String[]args) {
		Scanner sc = new Scanner(System.in);
		System.out.print("Enter a string:");
		String name = sc.nextLine();
		
		String reversed = "";
		for(int i=name.length()-1;i>=0;i--) {
			reversed+=name.charAt(i);
		}
		System.out.println("Reversed a String :"+reversed);
	}
	

}
