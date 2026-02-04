package strings_pratice;
import java.util.*;

public class count_words {
	public static void main(String[]args) {
		Scanner sc = new Scanner (System.in);
		System.out.print(" Enter words:");
		String words = sc.nextLine();
		
		String[]wordss = words.trim().split(words);
		System.out.println("The  length of the words"+wordss.length);
	}

}
