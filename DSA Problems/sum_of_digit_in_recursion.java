package DS_Algorithms;

import java.util.*;

public class sum_of_digit_in_recursion {
	public static void main(String[] args) {
		int n = 1342;
		System.out.println(sod(n));
	}
	
	static int sod(int n) {
		if(n == 0) {
			return 0;
		}
		
		return n%10 + sod(n/10);
	}
}
