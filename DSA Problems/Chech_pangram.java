package Data_Structures;

import java.util.*;

public class Chech_pangram {
	public static void main(String[] args) {
		String s = "The quick brown fox jumps over the lazy dog";
		String lc_s = s.toLowerCase();
		System.out.println(lc_s);
		int n = s.length();
		char[] alp = {'a','b','c','d','e','f','g','h','i','j','k','l','m','n','o','p','q','r','s','t','u','v','w','x','y','z'};
		int[] pangram = new int[26];
		Arrays.fill(pangram,0);
		
		for(int i=0;i<n;i++) {
			if(lc_s.charAt(i) == ' ') {
				continue;
			}
			char val = lc_s.charAt(i);
//			System.out.println("val: "+val);
			int asci_place = val;
//			System.out.println("asci_place: "+asci_place);
			int pos = asci_place - 97;
//			System.out.println("pos: "+pos);
			pangram[pos] = 1;
			
		}
		
		boolean isPangram = true;;
		for(int i=0;i<26;i++) {
			if(pangram[i] != 1) {
				isPangram = false;
				break;
			}
		}
		
		System.out.println(isPangram);
	}
}
