package Data_Structures;

import java.util.*;

public class Generate_substrings_for_str {
	public static void main(String[] args) {
		String s = "abc";
		int n = s.length();
		ArrayList<String> res = new ArrayList<>();
		for(int i=0;i<n;i++) {
			for(int j=i;j<n;j++) {
				res.add(s.substring(i,j+1));
			}
		}
		System.out.println(res);
	}
}
