package Data_Structures;
import java.util.*;

public class Palindromic_ss_queries {
	public static void main(String[] args) {
//		String s = "abaaabaaaba";
		String s = "abdcaaa";
		int n = s.length();
		int[][] quer = {{0,1},{2,2},{4,6}};
		int l = quer.length;
		int[] res = new int[l];
		for(int i=0;i<l;i++) {
			int x = quer[i][0];
			int y = quer[i][1];
			
			boolean isPal = checkPal(s,x,y);
			if(isPal) {
				res[i] = 1;
			}
			else {
				res[i] = 0;
			}
		}
		for(int val:res) {
			System.out.println(val+" ");
		}
	}
	
	public static boolean checkPal(String s, int x,int y) {
		String ss = "";
		String rev_ss = "";
		for(int i=x;i<=y;i++) {
			ss += s.charAt(i);
		}
		for(int i=ss.length()-1;i>=0;i--) {
			rev_ss += ss.charAt(i);
		}
		if(rev_ss.equals(ss)) {
			return true;
		}
		return false;
	}
}
