package Data_Structures;
import java.util.*;

public class Edit_distance_of_a_Str {
	public static void main(String[] args) {
		String s1 = "abcd";
		String s2 = "bcfe";
		int m = s1.length()-1;
		int n = s2.length()-1;
		int res = editD(s1,s2,m,n);
		System.out.println(res);
	}
	public static int editD(String s1,String s2,int m,int n) {
		if(m == 0) {
			return n;
		}
		if(n == 0) {
			return m;
		}
		
		if(s1.charAt(m) == s2.charAt(n)) {
			return editD(s1,s2,m-1,n-1);
		}
		return 1 + Math.min(Math.min(editD(s1,s2,m,n-1),editD(s1,s2,m-1,n)),editD(s1,s2,m-1,n-1));
	}
}
