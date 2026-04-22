package Data_Structures;

import java.util.*;

public class Count_substrings_that_start_and_end_with_1 {
	public static void main(String[] args) {
		String s = "111";
		int n = s.length();
		int count = 0;
		
		for(int i=0;i<n;i++) {
			
			for(int j=i;j<n;j++) {
				
				StringBuilder ss = new StringBuilder();
				ss.append(s.substring(i,j+1));
				int ss_n = ss.length();
				char st = ss.charAt(0);
//				System.out.println("st: "+st);
				char end = ss.charAt(ss.length() - 1);
//				System.out.println("end: "+end);
				if(st == '1' && end == '1' && ss_n > 1) {
					
					count++;
				}
			}
		}
		System.out.println(count);
	}
}
