package DS_Algorithms;

import java.util.*;

public class Sum_of_digit_of_numbers {
	public static void main(String[] args) {
		int n = 12345;
		System.out.println(sumofdig(n));
	}
	static int sumofdig(int n) {
		if(n == 0) {
			return 0;
		}
		
		return n%10 + sumofdig(n/10);
	}
}
