package Data_Structures;

import java.util.*;

public class Remove_char_from_str {
	public static void main(String[] args) {
		String s = "abcde";
		int pos = 1;
		StringBuilder ans = new StringBuilder();
		for(int i=0;i<s.length();i++) {
			if(i == pos) {
				continue;
			}
			ans.append(s.charAt(i));
		}
		System.out.println(ans);
		
	}
}
