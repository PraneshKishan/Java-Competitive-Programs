package Data_Structures;

import java.util.*;

public class Clac_freq_of_chars_in_str {
	public static void main(String[] args) {
		String str = "AAABCCEE";
		int n = str.length();
		
		for(int i=0;i<n;i++) {
			int count = 1;
			while(i+1 < n && str.charAt(i) == str.charAt(i+1)) {
				i++;
				count++;
			}
			System.out.print(str.charAt(i)+""+count+" ");
		}
	}
}
