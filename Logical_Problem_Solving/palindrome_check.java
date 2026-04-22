package problem_solving;

import java.util.*;

public class palindrome_check {
	public static void main(String[] args) {
		Scanner scan = new Scanner(System.in);
		int n = scan.nextInt();
		
		String n_str = Integer.toString(n);
		
		String rev = "";
		
		for(int i = n_str.length()-1; i >= 0; i--) {
			rev += n_str.charAt(i);
		}
		
		if(n_str.equals(rev)) {
			System.out.println("true");
		}
		else {
			System.out.println("False");
		}
	}
}
