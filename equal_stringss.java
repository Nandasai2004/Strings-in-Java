package strings_pratice;
import java.util.*;
public class equal_stringss {
	public static void main(String[]args) {
		Scanner sc = new Scanner (System.in);
		System.out.print("Enter the first string:");
		String name = sc.nextLine();
		
		System.out.print("Enter the secons String:");
		String name1 = sc.nextLine();
		
		if(name.equals(name1)) {
			System.out.println("Both strings are equal");
		}
		else {
			System.out.println("Both strings are not equal");
		}
	}

}
