package problem_solving;

import java.util.*;

public class ncr {
	public static void main(String[] args) {
		Scanner scan = new Scanner(System.in);
		int n = scan.nextInt();
		int r = scan.nextInt();
		int n_r = n-r;
		
		int fact_n = factorial(n);
		int fact_n_r = factorial(n_r);
		int fact_r = factorial(r);
		int denom = fact_r * fact_n_r;
		
		int ans = fact_n/denom;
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
