package Data_Structures;

import java.util.*;

public class First_non_repeating_char {
	public static void main(String[] args) {
		String s = "geeksforgeeks";
		int n = s.length();
		int[] alp_ind = new int[26];
		Arrays.fill(alp_ind, 0);
		char ans = ' ';
		for(int i=0;i<n;i++) {
			char ch = s.charAt(i);
			int asci_ch = ch;
			int pos = asci_ch - 97;
			alp_ind[pos] += 1;
		}
		
		for(int i=0;i<n;i++) {
			char ch = s.charAt(i);
			int asci_ch = ch;
			int pos = asci_ch - 97;
			if(alp_ind[pos] == 1) {
				ans = ch;
				break;
			}
		}
		System.out.println(ans);
	}
}
