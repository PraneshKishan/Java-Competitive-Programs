package DS_Algorithms;

import java.util.*;

public class Recursion_learnings {
	public static void main(String[] args) {
		printn(5);
	}
	static void printn(int n) {
		
		if(n == 0) {
			return;
		}
//		System.out.println(n);
		printn(n-1);
		System.out.println(n);
	}
}
