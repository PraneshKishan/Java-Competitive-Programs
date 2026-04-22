package problem_solving;

import java.util.*;

public class PowerSet {
	public static void main(String[] args) {
		Scanner scan = new Scanner(System.in);
		String s = scan.nextLine();
		int len = s.length();
		int size = (int) Math.pow(2,len);
		ArrayList<String> subsets = new ArrayList<>();
		
		for(int i=0;i<size;i++) {
			String val = findsubsetchar(i, len, s);
			subsets.add(val);
		}
		System.out.println(subsets);
	}
	
	public static String findsubsetchar(int num, int len, String s) {
		String res = "";
		String binaryval = findbinary(num,len);
		
		for(int i=0;i<len;i++) {
			for(int j=len-1;j>=0;j--) {
				if(i + j == len-1) {
					if(binaryval.charAt(j) == '1') {
						res += s.charAt(i);
					}
				}
			}
		}
		
		return res;
		
	}
	
	public static String findbinary(int num,int len) {
		String bin = Integer.toBinaryString(num);
		
		while(bin.length() < len) {
			bin = "0" + bin;
		}
		
		return bin;
	}

}
