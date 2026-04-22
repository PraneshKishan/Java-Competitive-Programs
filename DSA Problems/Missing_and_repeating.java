package Data_Structures;

import java.util.*;

public class Missing_and_repeating {
	public static void main(String[]args) {
		int[] arr = {3,1,3};
		int n = arr.length;
		ArrayList<Integer> temp = new ArrayList<>();
		int sum_n = (n*(n+1))/2;
		int sum_arr = 0;
		int repeated = 0;
		
		for(int i=0;i<n;i++) {
			if(temp.contains(arr[i])) {
				repeated = arr[i];
			}
			else {
				sum_arr += arr[i];
				temp.add(arr[i]);
				
			}
		}
		int ans = sum_n - sum_arr;
		System.out.println(repeated+" , "+ans);
	}
}
