package DS_Algorithms;

import java.util.*;

public class Permutation_of_string {
	public static void main(String[] args) {
		String s = "ABC";
		int n = s.length();
		ArrayList<String> ans = new ArrayList<>();
		
		for(int i=0;i<n;i++) {
			String val1 = swap(s,0,i);
			ans.add(val1);
			String val2 = swap(val1,1,2);
			ans.add(val2);
		}
		System.out.println(ans);	
	}
	
	static String swap(String s,int i,int j) {
		
		 StringBuilder sb = new StringBuilder(s);
		 
		 char c1 = s.charAt(i);
		 char c2 = s.charAt(j);
		 sb.setCharAt(i, c2);
		 sb.setCharAt(j, c1);
		
		 return sb.toString();
		
	}
}
