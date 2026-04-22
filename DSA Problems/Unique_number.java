package Data_Structures;

import java.util.*;

public class Unique_number {
	public static void main(String[] args) {
		int[] arr = {2, 2, 5, 5, 20, 30, 30};
		int n = arr.length;
		//Normal Method
//		int ele = 0;
//		for(int i=0;i<n;i++) {
//			int count = 0;
//			for(int j=0;j<n;j++) {
//				if(arr[i] == arr[j]) {
//					count++;
//				}
//			}
//			if(count == 1) {
//				ele = arr[i];
//				break;
//			}
//		}
//		
//		System.out.println(ele);
		
		//Optimised Method
		int res = 0;
		for(int i=0;i<n;i++) {
			res ^= arr[i];
		}
		System.out.println(res);
		
		
	}
	

}
