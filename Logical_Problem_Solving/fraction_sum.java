package problem_solving;

import java.util.*;

public class fraction_sum {
	
	static int lcm(int a, int b) {
		int max = Math.max(a, b);
		int min = Math.min(a, b);
		
		for(int i = max; i <= a*b; i += max) {
			if(i % min == 0) {
				return i;
			}
		}
		return a*b;
	}
	
	
	public static void main(String[] args) {
		int[] a = {1, 2};
		int[] b = {3, 2};
		
		int numeA = a[0];
		int denomA = a[1];
		int numeB = b[0];
		int denomB = b[1];
		
		if(denomA == denomB) {
			int val = numeA + numeB;
			System.out.println("["+val+","+denomA+"]");
		}
		else if(denomA != denomB) {
			int LCMans = lcm(denomA, denomB);
			int LCMval1 = LCMans / denomA;
			numeA *= LCMval1;
			int LCMval2 = LCMans / denomB;
			numeB *= LCMval2;
			
			int val = numeA + numeB;
			System.out.println("["+val+","+LCMans+"]");
			
		}
		
	}

}
