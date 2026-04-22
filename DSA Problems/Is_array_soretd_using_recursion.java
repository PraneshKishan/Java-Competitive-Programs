package DS_Algorithms;

import java.util.*;

public class Is_array_soretd_using_recursion {
	public static void main(String[] args) {
		int[] arr= {1,2,1,8,9,12};
		
		boolean ans = isSorted(arr,0,true);
		System.out.println(ans);
	}
	
	static boolean isSorted(int[] arr,int i, boolean sort_res) {
		if(i == arr.length-2) {
			return sort_res;
		}
		if(arr[i] > arr[i+1]) {
			sort_res = false;
			return sort_res;
		}
		
		return isSorted(arr,i+1,sort_res);
	}
}
