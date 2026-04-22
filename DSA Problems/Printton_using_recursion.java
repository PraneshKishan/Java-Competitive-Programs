package DS_Algorithms;

import java.util.*;

public class Printton_using_recursion {
	public static void main(String[] args) {
		int n = 5;
		printton(n);
		
	}
	public static void printton(int n) {
		if(n == 0) {
			return;
		}
		
		printton(n-1);
		System.out.print(n+" ");
	}
}
