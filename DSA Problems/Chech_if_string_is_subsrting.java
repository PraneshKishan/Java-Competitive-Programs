package Data_Structures;

import java.util.*;

public class Chech_if_string_is_subsrting {
	public static void main(String[] args) {
		String txt = "geeksforgeeks";
		int n = txt.length();
		String pat = "xyz";
		int ind = -1;
		
		for(int i=0;i<n;i++) {
			boolean isSS = false;
			for(int j=i;j<n;j++) {
				String ss = txt.substring(i,j+1);
				if(pat.equals(ss)) {
					ind = i;
					isSS = true;
					break;
				}
			}
			if(isSS) {
				break;
			}
		}
		System.out.println(ind);
	}
	
}
