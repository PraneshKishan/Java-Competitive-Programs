package problem_solving;

import java.util.*;

public class div_by_11 {
	public static void main(String[] args) {
		Scanner scan = new Scanner(System.in);
		String s = scan.nextLine();
		int oddsum = 0;
		int evensum = 0;
		for(int i=0;i<s.length();i++) {
			if(i%2 == 0) {
				char curr_char = s.charAt(i);
				int digval = curr_char - '0';
				oddsum += digval;
			}
			else {
				char curr_char = s.charAt(i);
				int digval = curr_char - '0';
				evensum += digval;
			}
		}
		int finalsum = oddsum - evensum;
		
		if(finalsum == 0) {
			System.out.println("true");
		}
		
		else if(finalsum % 11 == 0) {
			System.out.println("true");
		}
		else {
			System.out.println("false");
		}
	}

}
