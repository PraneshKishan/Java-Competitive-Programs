package Data_Structures;

import java.util.*;

public class Palindrome_ss_queries {
	public static void main(String[] args) {
		String s = "abc";
		int n = s.length();
		ArrayList<String> sub_arr = new ArrayList<>();
		ArrayList<String> final_arr = new ArrayList<>();
		for(int i=0;i<n;i++) {
			for(int j=0;j<n;j++) {
				
				String ss = findss(s,i,j);
				sub_arr.add(ss);
			}
		}
		
		System.out.println(sub_arr);
		
		for(int i=0;i<sub_arr.size();i++) {
			String ele = sub_arr.get(i);
			boolean isPal = palindrome_check(ele,ele.length());
			if(isPal) {
				final_arr.add(ele);
			}
		}
		
		System.out.println(final_arr);
	}
	
	static String findss(String s, int st, int end) {
		String res = "";
		for(int i=st;i<=end;i++) {
			res += s.charAt(i);
		}
		
		return res;
	}
	
	static boolean palindrome_check(String str, int l) {
		String rev_str = "";
		for(int i=l-1;i>=0;i--) {
			rev_str += str.charAt(i);
		}
		if(str.equals(rev_str)) {
			return true;
		}
		else {
			return false;
		}
	}
}
