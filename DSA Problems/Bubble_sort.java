package DS_Algorithms;

import java.util.*;

public interface Bubble_sort {
	public static void main(String[] args) {
		int[] arr = {5,6,1,3};
		int n = arr.length;
		
		bubble_sort(arr,n);
		for(int val:arr) {
			System.out.print(val+" ");
		}
	}
	
	public static void bubble_sort(int[] arr,int n) {
		for(int i=0;i<n;i++) {
			for(int j=0;j<n-i-1;j++) {
				if(arr[j] > arr[j+1]) {
					int temp = arr[j];
					arr[j] = arr[j+1];
					arr[j+1] = temp;
				}
			}
		}
	}
}
