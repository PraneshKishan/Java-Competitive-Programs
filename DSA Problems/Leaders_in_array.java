package Data_Structures;

import java.util.*;

public class Leaders_in_array {
	public static void main(String[] args) {
		int[] arr = {16,17,4,3,5,2};
		int n = arr.length;
		
		ArrayList<Integer> leaders = new ArrayList<>();
		
		//First Method
		
//		for(int i=0;i<n-1;i++) {
//			System.out.println("i: "+i);
//			boolean sign = false;
//			for(int j=i+1;j<=n-1;j++) {
//				System.out.println("j: "+j);
//				if(arr[i] > arr[j]) {
//					sign = true;
//				}
//				else {
//					sign = false;
//					break;
//				}
//			}
//			System.out.println("Sign: "+sign);
//			if(sign) {
//				leaders.add(arr[i]);
//			}
//		}
//		leaders.add(arr[n-1]);
//		System.out.println(leaders);
		
		
		//Efficient method
		int max = arr[n-1];
		leaders.add(max);
		for(int i=n-2;i>=0;i--) {
			if(arr[i] > max) {
				max = arr[i];
				leaders.add(max);
			}
			
		}
		System.out.println(leaders);
		
		
		
		
	}

}
