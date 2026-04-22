package Data_Structures;

import java.util.*;

public class Split_arr_into_3_equal_sum_segments {
	public static void main(String[] args) {
		int[] arr = {2, 3, 4};
		int n = arr.length;
		int i_ind = -1;
		int j_ind = -1;
		int sum = 0;
		int subarray = 0;
		
		int sumval = 0;
		for(int i=0;i<n;i++){
			sumval += arr[i];
		}
		
		
		if(sumval % 3 != 0) {
			System.out.println(i_ind+" ,"+j_ind);
		}
		else {
			sumval = sumval/3;
			for(int i=0;i<n;i++) {
				sum+=arr[i];
//				System.out.println("sum: "+sum);
				if(sum == sumval) {
					subarray++;
//					System.out.println("subarray: "+subarray);
					if(subarray == 1) {
						i_ind = i;
					}
					else if(subarray == 2) {
						j_ind = i;
					}
					sum = 0;
				}
			}
//			System.out.println(i_ind+","+j_ind);
			if(subarray >= 3 && j_ind < n-1) {
				System.out.println(i_ind+","+j_ind);
			}
			else {
				i_ind = -1;
				j_ind = -1;
				System.out.println(i_ind+","+j_ind);
				
			}
			
		}
		
		
		
	}
}
