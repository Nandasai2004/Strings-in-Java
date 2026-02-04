package strings_pratice;
import java.util.*;

public class string_contains_a_word {
	public static void main(String[]args) {
		Scanner sc = new Scanner(System.in);
		System.out.print("Enter a string:");
		String sentence = sc.nextLine();
		
		System.out.println("Enter a word:");
		String word = sc.nextLine();
		
		if(sentence.contains(word)) {
			System.out.println("The sentence contains a word\""+word+"\"");
		}else {
			System.out.println("The sentence doesnot contains a word\""+word+"\"");
		}
		
		
		
	}

}
