package problem_solving;

import java.util.*;

public class rought_work {
	
	public static void main(String[] args) {
		String s = "1234";
		String StoInt = "";
		for(int i=s.length()-2;i<=s.length()-1;i++) {
			StoInt += s.charAt(i);
		}
		
		int n = Integer.parseInt(StoInt);
		System.out.println(n);
		
	}
}
