package problem_solving;

import java.util.*;

public class Ratandpoisonedbottle {
	public static void main(String[] args) {
		Scanner scan = new Scanner(System.in);
		int n = 1874;
		
//		double log2n = Math.log(n) / Math.log(2);
//		
//		int res = (int)Math.ceil(log2n);
//		
//		System.out.println(res);
		
		int val = 2;
		int c = 1;
		while(val < n) {
			val *= 2;
			c += 1;
		}
		
		System.out.println(c);
	}
}
