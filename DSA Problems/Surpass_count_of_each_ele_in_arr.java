package Data_Structures;

import java.util.*;

public class Surpass_count_of_each_ele_in_arr {
	public static void main(String[] args) {
//		int[] arr = {2,7,5,3,8,1};
		int[] arr = {4,5,1};
		int n = arr.length;
		int[] op = new int[n];
		
		for(int i=0;i<n-1;i++) {
			int count=0;
			for(int j=i;j<n;j++) {
				if(arr[j] > arr[i]) {
					count++;
				}
			}
			op[i] = count;
		}
		
		for(int val:op) {
			System.out.print(val+" ");
		}
	}
}
