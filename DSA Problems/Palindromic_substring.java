package Data_Structures;
import java.util.*;

public class Palindromic_substring {
	public static void main(String[] args) {
		String s = "abaab";
		int n = s.length();
		ArrayList<String> all_ss = new ArrayList<>();
		for(int i=0;i<n;i++) {
//			StringBuilder sb = new StringBuilder();
			for(int j=i+1;j<n;j++) {
//				sb.append(s.substring(i,j));
//				s.substring(i,j);
//				System.out.println("i: "+i+"  j: "+j);
				all_ss.add(s.substring(i,j+1));
			}
			
		}
		System.out.println("all_ss: "+all_ss);
		int count = 0;
		for(String ss:all_ss) {
//			System.out.println("substr: "+ss);
			boolean res = checkPal(ss);
//			System.out.println("Pal res: "+res);
			if(res) {
				count++;
			}
		}
		System.out.println(count);
		
	}
	
	public static boolean checkPal(String ss) {
		String rev_ss = "";
		for(int i = ss.length()-1;i>=0;i--) {
			rev_ss += ss.charAt(i);
		}
		if(rev_ss.equals(ss)) {
			return true;
		}
		return false;
	}
}
