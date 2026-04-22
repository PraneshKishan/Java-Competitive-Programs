package DS_Algorithms;

import java.util.*;

public class No_of_steps_to_reduce_it_to_zero {
	public static void main(String[] args) {
		int n = 8;
		System.out.println(noofsteps(n,0));
	}
	static int noofsteps(int n, int c) {
		if(n == 0) {
			return c;
		}
		if(n%2 == 0) {
			return noofsteps(n/2,c+1);
		}
		return noofsteps(n-1,c+1);
	}
}
