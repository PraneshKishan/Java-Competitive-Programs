package DS_Algorithms;

import java.util.*;

public class Palindrome_check {
	public static void main(String[] args) {
		String s = "malayalam";
		int n = s.length();
		int i = n - 1;
		String rev_str = rev(s,i);
		if(rev_str.equals(s)) {
			System.out.println("true");
		}
		else {
			System.out.println("false");
		}
	}
	
	static String rev(String s, int i) {
		if(i == 0) {
			return String.valueOf(s.charAt(i));
		}
		return s.charAt(i) + rev(s,i-1);
	}
}
