package problem_solving;

import java.util.*;

public class div_by13 {
	public static void main(String[] args) {
		Scanner scan = new Scanner(System.in);
		String s = scan.nextLine();
		int rem = 0;
		for(int i=0;i<s.length();i++) {
			char curr_char = s.charAt(i);
			int digval = curr_char - '0';
			rem = (rem * 10 + digval) % 13;
		}
		
		if(rem == 0) {
			System.out.println("true");
		}
		else {
			System.out.println(false);
		}
	}
}
