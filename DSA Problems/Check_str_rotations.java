package Data_Structures;

import java.util.*;

public class Check_str_rotations {
	public static void main(String[] args) {
		String s1 = "abcd";
		String s2 = "acbd";
		int n = s1.length();

		boolean ans = false;
		
		for(int i=0;i<n;i++) {
			String r_str = "";
			int ind = i;
			for(int j=0;j<n;j++) {
				r_str += s1.charAt(ind%n);
				ind++;
			}
			if(r_str.equals(s2)) {
				ans = true;
				break;
			}
		}
		
		System.out.println(ans);
		
	}
}
