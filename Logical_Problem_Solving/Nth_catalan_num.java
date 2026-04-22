package problem_solving;

import java.math.BigInteger;
import java.util.*;

public class Nth_catalan_num {
	public static void main(String[] args) {
		Scanner scan = new Scanner(System.in);
		int n = scan.nextInt();
		
		BigInteger two_n_fact = factorial(2*n);
		BigInteger n_plus_1_fact = factorial(n+1);
		BigInteger n_fact = factorial(n);
		
		BigInteger denom = n_plus_1_fact.multiply(n_fact);
		
		BigInteger catalan_n = two_n_fact.divide(denom);
		System.out.println(catalan_n);
	}
	public static BigInteger factorial(int n) {
		BigInteger val = BigInteger.ONE;
		for(int i=1;i<=n;i++) {
			val = val.multiply(BigInteger.valueOf(i));
		}
		return val;
	}

}
