package Data_Structures;

import java.util.*;

public class Only_repeating {
	public static void main(String[] args) {
		int[] arr = {1, 5, 1, 2, 3, 4};
		int n = arr.length-1;
		int sum_arr = 0;
		int sum_n = (n*(n+1))/2;
		
		for(int i=0;i<=n;i++) {
			sum_arr += arr[i];
		}
		
		int ans = sum_arr - sum_n;
		System.out.println(ans);
	}
}
