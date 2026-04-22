package DS_Algorithms;

import java.util.*;

public class Skip_a_char_using_recursion {
	public static void main(String[] args) {
		String s = "baccad";
		String ans = skipA(s,0,"");
		
		System.out.println(ans);
	}
	
	static String skipA(String s,int ind,String op) {
		char ch = s.charAt(ind);
		
		if(ch != 'a') {
			op += ch;
		}
		
		if(ind == s.length()-1) {
			return op;
		}
		
		return skipA(s,ind+1,op);
	}

}
