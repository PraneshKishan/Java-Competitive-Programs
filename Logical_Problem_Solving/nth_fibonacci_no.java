package problem_solving;

import java.util.*;

public class nth_fibonacci_no {
	public static void main(String[] args) {
		Scanner scan = new Scanner(System.in);
		int n = scan.nextInt();
		int[] fib = new int[n+1];
		
		int a = 0;
		int b = 1;
		
		fib[0] = a;
		fib[1] = b;
		for(int i=2;i<=n;i++) {
			int c = a + b;
			fib[i] = c;
			
			a = b;
			b = c;
		}
		
		System.out.println(fib[n]);
		
	}
}
