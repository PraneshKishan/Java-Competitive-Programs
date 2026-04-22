package Data_Structures;

import java.util.*;

public class Reorder_arr_with_indexarr {
	public static void main(String[] args) {
		int[] arr = {10,11,12};
		int[] index = {1,0,2};
		int n = arr.length;
		
		//Naive approach
//		int[] temp = new int[n];
//		for(int i=0;i<n;i++) {
//			int ind = index[i];
//			temp[i] = arr[ind];
//		}
//		for(int i=0;i<n;i++) {
//			arr[i] = temp[i];
//		}
//		for(int val:arr) {
//			System.out.print(val+" ");
//		}
		
		//Optimized approach
		int i=0;
		while(i < n) {
			if(index[i] == i) {
				i++;

			}
			else {
				int temp1 = arr[i];
				arr[i] = arr[index[i]];
				arr[index[i]] = temp1;
				
				int temp2 = index[i];
				index[i] = index[temp2];
				index[temp2] = temp2;
	

			}
			
		}
		for(int val:arr) {
			System.out.print(val+" ");
		}
		

	}
}
