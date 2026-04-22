package DS_Algorithms;

import java.util.*;

public class Find_palindromes_using_recursion {
	
	static boolean check_pal(String s,String curr_str,int i, ArrayList<String> result){
		if(i < 0) {
			if(curr_str.equals(s)) {
//				result.add(curr_str);
				return true;
				
			}
			
			return false;
		}
		System.out.println("curr_str 1: "+curr_str);
		check_pal(s,curr_str,i-1,result);
		
		System.out.println("curr_str 2: "+curr_str);
		check_pal(s,curr_str+s.charAt(i),i-1,result);
		return false;
	}
	
	public static void main(String[] args) {
		String s = "aba";
		int n = s.length();
		ArrayList<String> result = new ArrayList<>();
		boolean ans = check_pal(s,"",n-1,result);
		System.out.println(ans);
	
	}
}
