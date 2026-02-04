package strings_pratice;
import java.util.*;
public class count_special_character {
	public static void main(String[]args) {
		Scanner sc = new Scanner (System.in);
		System.out.print("Enter the word:");
		String word = sc.nextLine();
		
		int count =0;
		for(int i=0;i<word.length();i++) {
			char ch = word.charAt(i);
			
			
			if(!(ch>='A'&& ch<='Z')&&
					!(ch>='a'&& ch<='z')&&
					!(ch>='0'&& ch <='9')&&
					ch !=' ') {
				count++;
			}
				
		}
		System.out.println("Special Characters count:"+count);
	}

}
