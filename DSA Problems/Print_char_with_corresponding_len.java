package Data_Structures;

import java.util.*;

public class Print_char_with_corresponding_len {
	public static void main(String[] args) {
		String str = "A1B12C3";
		int n = str.length();
		
		ArrayList<Character> letter = new ArrayList<>();
		ArrayList<Integer> freq = new ArrayList<>();
		
		String num_str = "";
		for(int i=0;i<n;i++) {
//			System.out.println("i: "+i);
//			System.out.println("str.charAt(i): "+str.charAt(i));
			if(isAlpha(str.charAt(i))) {
				letter.add(str.charAt(i));
				if(!isEmptynumstr(num_str)) {
					int num = Integer.parseInt(num_str);
					freq.add(num);
					num_str = "";
				}
				
			}
			else if(isNum(str.charAt(i))) {
				num_str += str.charAt(i);
			}
			if(i == n-1) {
				int num = Integer.parseInt(num_str);
				freq.add(num);
			}
		}
		System.out.println("Letter: "+letter);
		System.out.println("Freq: "+freq);
		
		for(int i=0;i<letter.size();i++) {
			int pl = freq.get(i);
			for(int j=0;j<pl;j++) {
				System.out.print
				(letter.get(i));
			}
		}
		
	}
	
	static boolean isAlpha(char ch) {
		int ch_asci = ch;
		boolean isAlpha_ans = false;
		if(ch_asci >= 97 && ch_asci <= 122) {
			isAlpha_ans = true;
		}
		else if(ch_asci >= 65 && ch_asci <=77) {
			isAlpha_ans = true;
		}
		return isAlpha_ans;
	}
	
	static boolean isEmptynumstr(String s) {
		if(s == "") {
			return true;
		}
		return false;
	}
	
	static boolean isNum(char ch) {
		int ch_num = ch - '0';
		if(ch_num >=0 && ch_num <=9) {
			return true;
		}
		return false;
	}
}
