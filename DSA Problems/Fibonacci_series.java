package DS_Algorithms;

import java.util.*;

public class Fibonacci_series {
	public static void main(String[] args) {
		int n = 11;
		
		for(int i=0;i<n;i++) {
			System.out.print(fib(i) + " ");
		}
	}
	
	public static int fib(int i) {
		if(i == 0) {
			return 0;
		}
		if(i == 1 || i == 2) {
			return 1;
		}
		else {
			return (fib(i-1) + fib(i-1));
		}
	}
}
