package Data_Structures;

import java.util.*;

public class sum_of_all_subarrays {
	public static void main(String[] args) {
		int[] arr = {1,4,5,3,2};
		int n = arr.length;
		
//		int sum = 0;
//		for(int i=0;i<n;i++) {
//
//			for(int j=i;j<n;j++) {
//
//				for(int k=i;k<=j;k++) {
//					sum += arr[k];
//				}
//				
//			}
//		}
//		System.out.println(sum);
//		
		
		
		
		//Efficient method
		int res = 0;
		for(int i=0;i<n;i++) {
			res += arr[i]*(i+1)*(n-i);
		}
		
		System.out.println(res);
		
	}
}
