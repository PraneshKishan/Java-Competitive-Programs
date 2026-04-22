package DS_Algorithms;

import java.util.*;

public class Reverse_a_string {
	public static void main(String[] args) {
		String s = "GeeksforGeeks";
		int n = s.length();
		System.out.println(rev(s, n-1));
//		System.out.println();
	}
	
	public static String rev(String s, int i) {
//		if(i < 1) {
//			return "";
//			
//		}
		if(i == 0) {
			return String.valueOf(s.charAt(0));
		}
		
		return s.charAt(i)+rev(s,i-1);
		
		
		
	}
}
