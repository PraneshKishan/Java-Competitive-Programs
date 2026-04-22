package Data_Structures;

import java.util.*;

public class Check_if_one_str_is_subsequence_of_order {
	public static void main(String[] args) {
		String s1 = "AXY";
		String s2 = "ADXCPY";
		StringBuilder s = new StringBuilder();
		int n1 = s1.length();
		int n2 = s2.length();
		
		int pointer = 0;
		while(pointer <= n1) {
			for(int i=0;i<n2;i++) {
				if(s2.charAt(i) == s1.charAt(pointer)) {
					System.out.println("i: "+i+"  pointer: "+pointer);
					s.append(s2.charAt(i));
					if(pointer < n1-1) {
						pointer++;
					}
					
				}
			}
			break;
		}
		System.out.println("s1: "+s1);
		System.out.println("s: "+s);
//		if(s1.equals(s)) {
//			System.out.println("true");
//		}
//		else {
//			System.out.println("false");
//		}
		boolean isSubseq = true;
		if(n1 == s.length()) {
			for(int i=0;i<s.length();i++) {
				if(s1.charAt(i) != s.charAt(i)) {
					isSubseq = false;
					break;
				}
			}
			
		}
		else {
			isSubseq = false;
		}
		System.out.println("isSubseq: "+isSubseq);
		
		
//		for(int i=0;i<n2;i++) {
//			for(int j=0;j<n1;j++) {
//				if(s2.charAt(i) == s1.charAt(j)) {
//					System.out.println("i: "+i+"  j: "+j);
//					System.out.println("s2.charAt(i): "+s2.charAt(i)+" s1.charAt(j): "+s1.charAt(j));
//					s.append(s1.charAt(j));
//					
//				}
//			}
//		}
//		
//		System.out.println("s: "+s);
//		boolean isSubseq = true;
//		for(int i=0;i<n1;i++) {
//			if(s1.charAt(i) != s.charAt(i)) {
//				isSubseq = false;
//				break;
//			}
//		}
//		
//		System.out.println(isSubseq);
	}
}
