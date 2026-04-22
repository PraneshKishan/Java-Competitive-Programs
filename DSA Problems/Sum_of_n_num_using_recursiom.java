package DS_Algorithms;

import java.util.*;

public class Sum_of_n_num_using_recursiom {
	public static void main(String[] args) {
		int[] arr = {1,3,6,9};
		int n = arr.length;;
		int i = n-1;
		
		System.out.println(sum(arr,i));
	}
	
	public static int sum(int[] arr,int i) {
		if(i == 0) {
			return arr[i];
		}
		return arr[i] + sum(arr,i-1);
	}
	
//	public static int sum(int n) {
//		if(n == 1) {
//			return 1;
//		}
//		
//		
//		return n+sum(n-1);
//	}
}
