package DS_Algorithms;

import java.util.*;

public class Reverse_a_number_using_recursion {
	public static void main(String[] args) {
		int n = 9259672;
		int l = findlen(n);
		System.out.println(revnum(n,l-1));
	}
	
	static int revnum(int n, int i) {
		if(n%10 == n) {
			return n;
		}
		int mul = 1;
		for(int j=i;j>0;j--) {
			mul *= 10;
		}
		
		return (n%10 * mul) + revnum(n/10,i-1);
	}
	
	static int findlen(int num) {
		if(num == 0) {
			return 0;
		}
		
		int count = 0;
		while(num != 0) {
			num /= 10;
			count++;
		}
		return count;
	}
}
