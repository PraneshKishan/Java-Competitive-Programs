package problem_solving;

import java.util.*;

public class nPr {
	public static void main(String[] args) {
		Scanner scan = new Scanner(System.in);
		int n = scan.nextInt();
		int r = scan.nextInt();
		int n_r = n-r;
		
		System.out.println("n: "+n);
		System.out.println("r: "+r);
		System.out.println("n-r: "+n_r);
		
		int fact_n = factorial(n);
		int fact_n_r = factorial(n_r);
		System.out.println("fact_n"+fact_n);
		System.out.println("fact_n_r"+fact_n_r);
		
		int ans = fact_n/fact_n_r;
		System.out.println(ans);
	}
	
	public static int factorial(int num) {
		int val = 1;
		for(int i=num;i>0;i--) {
//			System.out.println("i: "+i);
			val *= i;
		}
		return val;
	}
}
