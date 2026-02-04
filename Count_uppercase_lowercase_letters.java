package strings_pratice;
import java.util.*;

public class Count_uppercase_lowercase_letters {
	public static void main(String[]args) {
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter a String:");
		
		String str = sc.nextLine();
		
		int uppercase = 0;
		int lowercase = 0;
		
		for(int i=0;i<str.length();i++) {
			char ch = str.charAt(i);
			
			if(ch>='A'&& ch<='Z') {
				uppercase++;
			}else if(ch>='a'&&ch<='z') {
				lowercase++;
				
			}
				
			
		}
		System.out.println("UpperCase"+uppercase);
		System.out.println("LowerCase"+lowercase);
	}

}
