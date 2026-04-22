package problem_solving;

import java.util.*;

public class NextPermutation {
	public static void main(String[] args) {
		int[] arr = {3,2,1};
		int pivot = -1;
		int n = arr.length;
		for(int i=n-2;i>=0;i--) {
			if(arr[i] < arr[i+1]) {
				pivot = i;
				break;
			}
		}
		
		if(pivot == -1){
			int left = 0;
			int right = n - 1;
			
			while(left < right) {
				int temp = arr[left];
				arr[left] = arr[right];
				arr[right] = temp;
				
				left++;
				right--;
			}
			for(int val:arr) {
				System.out.print(val+" ");
			}
			return;
		}
	
		
		int successor = -1;
		for(int i=n-1;i>pivot;i--) {
			if(arr[i] > arr[pivot]) {
				successor = i;
				break;
			}
		}
		
		int tempval = arr[pivot];
		arr[pivot] = arr[successor];
		arr[successor] = tempval;
		
		
		for(int i=0;i<n;i++) {
			if(i > pivot) {
				for(int j=n-1;j>pivot;j--) {
					System.out.print(arr[j]+" ");
				}
				break;
			}
			else {
				System.out.print(arr[i]+" ");
			}
		}

//		for(int val:arr) {
//			System.out.print(val+" ");
//		}
		
		
	}
}
