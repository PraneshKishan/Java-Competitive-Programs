package Data_Structures;

import java.util.*;

public class check_anagrams_for_two_str {
	public static void main(String[] args) {
//		String s1 = "geeks";
//		String s2 = "kseeg";
		
//		String s1 = "allergy";
//		String s2 = "allergyy";
		
		String s1 = "listen";
		String s2 = "lists";
		int n1 = s1.length();
		int n2 = s2.length();
		
		if(n1 != n2) {
			System.out.println("false");
		}
		
		else {
			ArrayList<Character> s1_arr = new ArrayList<>();
			ArrayList<Integer> s1_freq = new ArrayList<>();
			
			ArrayList<Character> s2_arr = new ArrayList<>();
			ArrayList<Integer> s2_freq = new ArrayList<>();
			
			for(int i=0;i<n1;i++) {
				s1_arr.add(s1.charAt(i));
				int count = 0;
				for(int j=0;j<n1;j++) {
					if(s1.charAt(i) == s1.charAt(j)) {
						count++;
					}
				}
				s1_freq.add(count);
			}
			
			for(int i=0;i<n1;i++) {
				s2_arr.add(s2.charAt(i));
				int count = 0;
				for(int j=0;j<n1;j++) {
					if(s2.charAt(i) == s2.charAt(j)) {
						count++;
					}
				}
				s2_freq.add(count);
			}
			
			ArrayList<Integer> s_check = new ArrayList<>();
			
			for(int i=0;i<n1;i++) {
				char val1 = s1_arr.get(i);
				int freq1 = s1_freq.get(i);
				
				for(int j=0;j<n1;j++) {
					char val2 = s2_arr.get(j);
					int freq2 = s2_freq.get(j);
					
					if(val1 == val2 && freq1 == freq2) {
						s_check.add(1);
					}
				}
			}
			
			boolean ans = true;
			for(int i=0;i<n1;i++) {
				if(s_check.get(i) != 1) {
					ans = false;
					break;
				}
			}
			System.out.println(ans);
			
			
		}
	}
}
