package Data_Structures;

import java.util.*;

public class Maximum_Consecutive_1s_with_K_Flips {
	public static void main(String[] args) {
		int[] arr = {1, 0, 0, 1, 0, 1, 0, 1};
		int n = arr.length;
		int k = 2;
		int res = 0;
		for(int i=0;i<n;i++) {
			int z_count = 0;
			for(int j=i;j<n;j++) {
				if(arr[j] == 0) {
					z_count ++;
				}
			}
			if(z_count > k) {
				continue;
			}
			else {
				if((n-i) > res) {
					res = n-i;
				}
			}
		}
		
		System.out.println(res);
	}
}
