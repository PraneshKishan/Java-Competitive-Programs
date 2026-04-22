package Data_Structures;
import java.util.*;

public class Anagram_without_deletion {
	public static void main(String[] args) {
		String s1 = "aba";
		String s2 = "baa";
		
		int[] freq = new int[26];
		for(char ch:s1.toCharArray()) {
			freq[ch-'a']++;
		}
		for(char ch:s2.toCharArray()) {
			freq[ch-'a']--;
		}
		int val = 0;
		for(int i=0;i<26;i++) {
			val += Math.abs(freq[i]);
			
		}
		System.out.println(val/2);
	}
}
