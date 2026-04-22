package DS_Algorithms;

import java.util.*;

public class Count_no_of_zeros_in_a_number {
	public static void main(String[] args) {
		int n = 100000;
		System.out.println(countzero(n,0));
	}
	
	static int countzero(int n,int c) {
		if(n == 0) {
			return c;
		}
		int rem = n%10;
		if(rem == 0) {
			return countzero(n/10,c+1);
		}
		
		return countzero(n/10,c);
	}
}
