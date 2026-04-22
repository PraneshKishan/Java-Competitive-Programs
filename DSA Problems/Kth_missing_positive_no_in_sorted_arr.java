package Data_Structures;

import java.util.*;

public class Kth_missing_positive_no_in_sorted_arr {
	public static void main(String[] args) {
		int[] arr = {1, 2, 3};
		int k = 2;
		int n = arr.length;
		int count = 0;
		int i=1;
		
		while(count<=k){
			boolean hasEle = isPresent(arr,i,n);
			if(!hasEle) {
				count++;
				if(count == k) {
					System.out.println(i);
					break;
				}
			}
			i++;
		}
	}
	
	static boolean isPresent(int[] arr,int i, int n) {
		boolean res = false;
		for(int j=0;j<n;j++) {
			if(i == arr[j]) {
				res = true;
				break;
			}
		}
		return res;
	}
}
