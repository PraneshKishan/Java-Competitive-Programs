package Data_Structures;

import java.util.*;

public class Earliest_repeating_char {
	public static void main(String[] args) {
		String s = "hello geeks";
		int n  =s.length();
		char ch = ' ';
		int ind = Integer.MAX_VALUE;
		
		for(int i=0;i<n;i++) {
			char curr_ch = s.charAt(i);
			int count = 0;
			for(int j=0;j<n;j++) {
				if(curr_ch == s.charAt(j)) {
					count++;
				}
				if(count == 2) {
					if(j<ind) {
						ind = j;
						ch = curr_ch;
					}
				}
			}
		}
		
		System.out.println(ch);
		
	}
}
